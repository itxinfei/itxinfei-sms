/**
 * echarts 图表主题桥：颜色一律从 tokens.css 的图表令牌读取，
 * 保证图表与页面共用同一套真源（对应 DESIGN.md 待收敛项「图表配色统一」）。
 * TS 侧不复制色值，令牌缺失时回落到定档值。
 */
const readToken = (name: string, fallback: string): string => {
  if (typeof window === 'undefined') return fallback
  const value = getComputedStyle(document.documentElement).getPropertyValue(name).trim()
  return value || fallback
}

/** 分类色板：饼图 / 多系列分色顺序固定 */
export const chartPalette = (): string[] => [
  readToken('--chart-1', '#1f9f85'),
  readToken('--chart-2', '#5771de'),
  readToken('--chart-3', '#e6a23c'),
  readToken('--chart-4', '#f56c6c'),
  readToken('--chart-5', '#909399'),
  readToken('--chart-6', '#67c23a')
]

/** 坐标轴刻度文字色 */
export const chartAxisColor = (): string => readToken('--chart-axis', '#909399')

/** 总量柱等浅底色 */
export const chartMutedColor = (): string => readToken('--chart-muted', '#dae8ff')

/** 图表卡片底色（饼图描边等） */
export const chartSurfaceColor = (): string => readToken('--surface-card', '#ffffff')

/** 语义色：成功统一走品牌色、失败走危险色（与全站口径一致） */
export const chartSuccessColor = (): string => readToken('--brand', '#1f9f85')
export const chartDangerColor = (): string => readToken('--state-danger', '#f56c6c')
