import type { User } from '../../types/user'
import { UserAvatar } from '../UserAvatar/UserAvatar'
import { ContactDetails } from '../ContactDetails/ContactDetails'
import { BioSection } from '../BioSection/BioSection'
import { AdminStats } from '../AdminStats/AdminStats'

interface UserProfileProps {
  user: User
}

export function UserProfile({ user }: UserProfileProps) {
  return (
    <div className={`user-profile user-profile--${user.role}`}>
      <div className="user-profile__header">
        <UserAvatar src={user.avatar} name={user.name} />
        <div className="user-profile__info">
          <h2 className="user-profile__name">{user.name}</h2>
          <span className="user-profile__role">{user.role}</span>
        </div>
      </div>

      <ContactDetails email={user.email} contact={user.contact} />

      {user.role === 'editor' && (
        <BioSection
          bio={user.bio}
          articlesCreated={user.articlesCreated}
          articleCategories={user.articleCategories}
        />
      )}

      {user.role === 'admin' && (
        <AdminStats
          totalViewers={user.totalViewers}
          totalEditors={user.totalEditors}
          totalArticles={user.totalArticles}
          totalCategories={user.totalCategories}
        />
      )}
    </div>
  )
}
