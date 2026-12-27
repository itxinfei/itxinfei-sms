/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-sms
 * 描述：mForm 组件的 Vue3 兼容重写（原 @hanyk/mcommon 仅支持 Vue2 + element-ui，无法直接迁移）
 */
import { defineComponent, h, ref, reactive, onMounted, resolveDynamicComponent } from 'vue'
import type { PropType } from 'vue'
import {
  ElForm,
  ElFormItem,
  ElRow,
  ElCol,
  ElInput,
  ElSelect,
  ElOption,
  ElDatePicker
} from 'element-plus'

// m-item 控件映射：el 字段 → element-plus 组件
const CONTROL_MAP: Record<string, any> = {
  input: ElInput,
  mSelect: ElSelect,
  MSelect: ElSelect,
  select: ElSelect,
  'date-picker': ElDatePicker
}

interface Column {
  prop: string
  el?: string
  label?: string
  span?: number
  offset?: number
  labelWidth?: string
  labelPosition?: string
  placeholder?: string
  rules?: any[]
  dataList?: any[]
  list?: any[]
  getList?: () => Promise<any[]>
  valueKey?: { label: string; value: string }
  render?: () => any
  [key: string]: any
}

// 按 prop 路径读写 row：支持 row.a.b 与 row['x'] 形式
const getByPath = (row: any, prop: string) => {
  return prop.split('.').reduce((o: any, k: string) => (o == null ? undefined : o[k]), row)
}
const setByPath = (row: any, prop: string, value: any) => {
  const keys = prop.split('.')
  const last = keys.pop() as string
  let target = row
  for (const k of keys) {
    if (target[k] == null || typeof target[k] !== 'object') target[k] = {}
    target = target[k]
  }
  target[last] = value
}

const MForm = defineComponent({
  name: 'MForm',
  props: {
    formData: { type: Object, default: () => ({}) },
    columns: { type: Array as PropType<Column[]>, default: () => [] },
    model: { type: Object, default: null },
    elRow: { type: Object, default: null },
    noWrap: { type: Boolean, default: false },
    size: { type: String, default: '' },
    labelWidth: { type: String, default: '100px' }
  },
  setup (props, { expose, slots: formSlots }) {
    const formRef = ref()
    const selectData = reactive<Record<string, any[]>>({})

    // mSelect 列：dataList/list 直接用，getList 异步拉取并缓存
    const loadOptions = async (column: Column) => {
      if (!column.getList) return
      if (selectData[column.prop]) return
      const list = await column.getList()
      selectData[column.prop] = Array.isArray(list) ? list : []
    }

    onMounted(() => {
      props.columns.forEach((c: Column) => {
        if (c.getList) loadOptions(c)
      })
    })

    expose({
      validate: () => formRef.value?.validate(),
      resetFields: () => formRef.value?.resetFields(),
      validateField: (...args: any[]) => formRef.value?.validateField(...args),
      clearValidate: (...args: any[]) => formRef.value?.clearValidate(...args)
    })

    const renderItem = (column: Column) => {
      // render 列：按钮区等自定义内容，直接渲染返回的 VNode
      if (column.render) {
        return column.render()
      }
      const row = props.model || props.formData
      // slot 列：未指定 el 且父组件提供了同名插槽（如 #addressBook / #wordText），
      // 按原 Vue2 mcommon 语义渲染插槽内容，避免整个表单项只剩一个空输入框
      if (!column.el && formSlots && typeof formSlots[column.prop] === 'function') {
        return (formSlots[column.prop] as any)({ row, column })
      }
      const value = getByPath(row, column.prop)
      const Control = CONTROL_MAP[column.el || 'input'] || resolveDynamicComponent(column.el || 'el-input')
      // element-plus 的 prefixIcon / suffixIcon 只接受组件；字符串（历史 iconfont class）走插槽包成 <i>，
      // 组件（Element Plus 图标）直接渲染，避免被 resolveDynamicComponent 当标签名解析而抛 InvalidCharacterError
      const { prefixIcon, suffixIcon, ...columnRest } = column
      const commonProps = {
        modelValue: value,
        placeholder: column.placeholder,
        clearable: column.clearable,
        disabled: column.disabled,
        showPassword: column.showPassword,
        type: column.type,
        maxlength: column.maxlength,
        ...columnRest
      }
      const onUpdate = (v: any) => setByPath(row, column.prop, v)
      const slots: Record<string, any> = {}
      if (prefixIcon) {
        slots.prefix = typeof prefixIcon === 'string'
          ? () => h('i', { class: prefixIcon })
          : () => h(prefixIcon as any)
      }
      if (suffixIcon) {
        slots.suffix = typeof suffixIcon === 'string'
          ? () => h('i', { class: suffixIcon })
          : () => h(suffixIcon as any)
      }
      return h(
        Control,
        {
          ...commonProps,
          'onUpdate:modelValue': onUpdate
        },
        Object.keys(slots).length ? slots : undefined
      )
    }

    const renderCol = (column: Column) => {
      const row = props.model || props.formData
      const control = renderItem(column)
      // el-select 追加选项子节点
      let extra: any = null
      if (CONTROL_MAP[column.el || ''] === ElSelect) {
        const options = column.dataList || column.list || selectData[column.prop] || []
        const labelKey = column.valueKey?.label || 'label'
        const valueKey = column.valueKey?.value || 'value'
        extra = options.map((item: any) =>
          h(ElOption, {
            key: item[valueKey],
            label: item[labelKey],
            value: item[valueKey]
          })
        )
      }
      const formItemProps: any = {
        label: column.label,
        prop: column.prop,
        labelWidth: (!column.label && !column.labelWidth ? '10px' : column.labelWidth || props.labelWidth),
        rules: column.rules,
        labelPosition: column.labelPosition
      }
      return h(
        ElCol,
        { span: 11, offset: column.offset, key: column.prop, ...column },
        [h(ElFormItem, formItemProps, { default: () => [control, extra].flat() })]
      )
    }

    return () => {
      const rules: Record<string, any[]> = {}
      props.columns.forEach((c: Column) => {
        if (c.rules && c.prop) rules[c.prop] = c.rules
      })
      return h(
        ElForm,
        {
          ref: formRef,
          model: props.formData || props.model,
          rules,
          size: props.size as any,
          ...props.elRow
        },
        () => [
          h(
            ElRow,
            { gutter: 0 },
            props.columns.map((c: Column) => renderCol(c))
          )
        ]
      )
    }
  }
})

export default MForm
