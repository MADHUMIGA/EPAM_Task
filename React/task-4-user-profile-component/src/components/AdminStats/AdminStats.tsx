interface AdminStatsProps {
  totalViewers: number
  totalEditors: number
  totalArticles: number
  totalCategories: number
}

export function AdminStats({
  totalViewers,
  totalEditors,
  totalArticles,
  totalCategories,
}: AdminStatsProps) {
  return (
    <div className="admin-stats">
      <h3 className="admin-stats__title">Platform Statistics</h3>
      <div className="admin-stats__grid">
        <div className="admin-stats__item">
          <span className="admin-stats__value">{totalViewers}</span>
          <span className="admin-stats__label">Total Viewers</span>
        </div>
        <div className="admin-stats__item">
          <span className="admin-stats__value">{totalEditors}</span>
          <span className="admin-stats__label">Total Editors</span>
        </div>
        <div className="admin-stats__item">
          <span className="admin-stats__value">{totalArticles}</span>
          <span className="admin-stats__label">Total Articles</span>
        </div>
        <div className="admin-stats__item">
          <span className="admin-stats__value">{totalCategories}</span>
          <span className="admin-stats__label">Total Categories</span>
        </div>
      </div>
    </div>
  )
}
