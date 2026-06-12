interface BioSectionProps {
  bio: string
  articlesCreated: number
  articleCategories: string[]
}

export function BioSection({ bio, articlesCreated, articleCategories }: BioSectionProps) {
  return (
    <div className="bio-section">
      <p className="bio-section__bio">{bio}</p>
      <p className="bio-section__articles">
        <span className="bio-section__label">Articles Created:</span>{' '}
        {articlesCreated}
      </p>
      <div className="bio-section__categories">
        <span className="bio-section__label">Categories:</span>
        <ul className="bio-section__category-list">
          {articleCategories.map((category) => (
            <li key={category} className="bio-section__category-item">
              {category}
            </li>
          ))}
        </ul>
      </div>
    </div>
  )
}
