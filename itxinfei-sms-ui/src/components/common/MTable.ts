/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-sms
 * 描述：mTable 组件的 Vue3 兼容重写（原 @hanyk/mcommon 的 MTable 仅支持 Vue2，
 *       scopedSlots + $scopedSlots 写法，Vue3 改用 useSlots/setup slots 直接取插槽）
 */
import { defineComponent, h, computed } from 'vue'
import type { PropType } from 'vue'
import { ElTable, ElTableColumn, ElPagination } from 'element-plus'

interface TableColumn {
  prop: string
  label?: string
  width?: string | number
  fixed?: string | boolean
  align?: string
  formatter?: (row: any, column: any, cellValue: any) => string
  [key: string]: any
}

const MTable = defineComponent({
  name: 'MTable',
  props: {
    tableData: { type: Array, default: () => [] },
    columns: { type: Array as PropType<TableColumn[]>, default: () => [] },
    page: {
      type: Object as PropType<{ pageNum: number; pageSize: number; total: number }>,
      default: () => ({ pageNum: 1, pageSize: 15, total: 0 })
    },
    total: { type: Number, default: 0 },
    pageSizes: { type: Array, default: () => [15, 30, 45, 60] },
    layout: { type: String, default: 'total,sizes,prev, pager, next, jumper' },
    stripe: { type: Boolean, default: false },
    border: { type: Boolean, default: true },
    showPage: { type: Boolean, default: true },
    hideOnSinglePage: { type: Boolean, default: true },
    showNum: { type: Boolean, default: true },
    selection: { type: Boolean, default: false },
    selectable: { type: Function, default: undefined },
    buttonWidth: { type: [String, Number], default: undefined },
    buttonAlign: { type: String, default: 'center' },
    buttonFixed: { type: String, default: 'right' },
    buttonLabel: { type: String, default: '操作' },
    pageAlign: { type: String, default: 'right' },
    spanMethod: { type: Function, default: undefined },
    expand: { type: Boolean, default: false },
    sumText: { type: String, default: '合计' }
  },
  emits: ['pageChange', 'selection-change', 'sort-change'],
  setup (props, { slots, emit }) {
    const cTotal = computed(() => props.total || props.page.total || props.tableData.length)

    const handleSizeChange = (val: number) => {
      emit('pageChange', { ...props.page, pageSize: val })
    }
    const handleCurrentChange = (val: number) => {
      emit('pageChange', { ...props.page, pageNum: val })
    }

    // 单元格：优先冒泡列名插槽（#name="{ row }"），否则渲染单元格文本值
    // column.slot 可指定 ASCII 插槽名（中文 prop 不能直接做模板 slot 名）
    const renderColumn = (column: TableColumn): any => {
      const slotName = column.slot || column.prop
      const namedSlot = slotName ? slots[slotName] : null
      const cell = namedSlot
        ? (scope: any) => namedSlot({ row: scope.row, column, $index: scope.$index })
        : (scope: any) => String(scope.row[column.prop] ?? '')
      return h(ElTableColumn, {
        key: column.prop || column.label,
        label: column.label,
        prop: column.prop,
        width: column.width,
        fixed: column.fixed,
        align: column.align || 'center',
        formatter: column.formatter,
        ...column
      }, { default: cell })
    }

    return () => {
      const children: any[] = []
      if (props.expand && slots.expand) {
        children.push(h(ElTableColumn, {
          type: 'expand',
          key: 'expand'
        }, { default: slots.expand }))
      }
      if (props.selection && props.tableData.length) {
        children.push(h(ElTableColumn, {
          type: 'selection',
          selectable: props.selectable as any,
          key: 'selection'
        }))
      }
      if (props.showNum && props.tableData.length) {
        children.push(h(ElTableColumn, {
          label: '序号',
          width: 60,
          align: 'center',
          key: 'showNum'
        }, {
          default: (scope: any) => String(scope.$index + 1 + ((props.page.pageNum - 1) * props.page.pageSize))
        }))
      }
      // 操作列：#btn 插槽存在时渲染按钮列（columns 里已有 btn 列则不重复生成）
      const hasBtnColumn = props.columns.some((c: TableColumn) => c.prop === 'btn')
      if (slots.btn && !hasBtnColumn) {
        children.push(h(ElTableColumn, {
          width: props.buttonWidth,
          align: props.buttonAlign,
          fixed: props.buttonFixed,
          label: props.buttonLabel,
          key: 'button'
        }, { default: slots.btn }))
      }
      children.push(...(props.columns.map(renderColumn) as any[]))

      return h('div', null, [
        h(ElTable, {
          data: props.tableData,
          border: props.border,
          stripe: props.stripe,
          spanMethod: props.spanMethod as any,
          'onUpdate:selection': (sel: any) => emit('selection-change', sel)
        }, children),
        props.showPage
          ? h(ElPagination, {
            style: { textAlign: props.pageAlign },
            'current-page': props.page.pageNum,
            'page-size': props.page.pageSize,
            pageSizes: props.pageSizes as any,
            layout: props.layout,
            total: cTotal.value,
            hideOnSinglePage: props.hideOnSinglePage,
            'onUpdate:current-page': handleCurrentChange,
            'onUpdate:page-size': handleSizeChange
          })
          : null
      ])
    }
  }
})

export default MTable
