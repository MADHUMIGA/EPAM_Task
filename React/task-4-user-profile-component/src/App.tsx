import { useState } from 'react'
import { UserProfile } from './components/UserProfile/UserProfile'
import type { UserRole, ViewerUser, EditorUser, AdminUser } from './types/user'
import './App.css'

const viewers: ViewerUser[] = [
  {
    id: 'v1',
    role: 'viewer',
    name: 'Alice Johnson',
    email: 'alice@example.com',
    avatar: '',
    contact: { phone: '+1 555-0101', location: 'New York, USA' },
  },
  {
    id: 'v2',
    role: 'viewer',
    name: 'David Park',
    email: 'david.park@example.com',
    avatar: '',
    contact: { phone: '+1 555-0202', location: 'Seattle, USA' },
  },
  {
    id: 'v3',
    role: 'viewer',
    name: 'Emma Wilson',
    email: 'emma.wilson@example.com',
    avatar: '',
    contact: { phone: '+44 20 7946 0100', location: 'London, UK' },
  },
  {
    id: 'v4',
    role: 'viewer',
    name: 'Raj Patel',
    email: 'raj.patel@example.com',
    avatar: '',
    contact: { phone: '+91 98765 43210', location: 'Mumbai, India' },
  },
]

const editors: EditorUser[] = [
  {
    id: 'e1',
    role: 'editor',
    name: 'Bob Smith',
    email: 'bob.smith@example.com',
    avatar: '',
    contact: { phone: '+1 555-0303', location: 'San Francisco, USA' },
    bio: 'Passionate tech writer with 5 years of experience covering web development and open source.',
    articlesCreated: 42,
    articleCategories: ['Technology', 'Web Dev', 'Open Source'],
  },
  {
    id: 'e2',
    role: 'editor',
    name: 'Priya Mehra',
    email: 'priya.mehra@example.com',
    avatar: '',
    contact: { phone: '+91 99887 76655', location: 'Bangalore, India' },
    bio: 'UX-focused editor specialising in design systems, accessibility, and front-end architecture.',
    articlesCreated: 28,
    articleCategories: ['Design', 'Accessibility', 'CSS'],
  },
  {
    id: 'e3',
    role: 'editor',
    name: 'Liam Chen',
    email: 'liam.chen@example.com',
    avatar: '',
    contact: { phone: '+1 555-0404', location: 'Toronto, Canada' },
    bio: 'Full-stack developer turned writer, covering backend architecture, databases, and DevOps.',
    articlesCreated: 61,
    articleCategories: ['Backend', 'DevOps', 'Databases', 'Cloud'],
  },
]

const admins: AdminUser[] = [
  {
    id: 'a1',
    role: 'admin',
    name: 'Carol White',
    email: 'carol.white@example.com',
    avatar: '',
    contact: { phone: '+1 555-0505', location: 'Austin, USA' },
    totalViewers: 1200,
    totalEditors: 35,
    totalArticles: 870,
    totalCategories: 18,
  },
  {
    id: 'a2',
    role: 'admin',
    name: 'James Rivera',
    email: 'james.rivera@example.com',
    avatar: '',
    contact: { phone: '+1 555-0606', location: 'Chicago, USA' },
    totalViewers: 980,
    totalEditors: 22,
    totalArticles: 540,
    totalCategories: 12,
  },
  {
    id: 'a3',
    role: 'admin',
    name: 'Sophie Turner',
    email: 'sophie.turner@example.com',
    avatar: '',
    contact: { phone: '+44 20 7946 0200', location: 'Manchester, UK' },
    totalViewers: 2340,
    totalEditors: 58,
    totalArticles: 1420,
    totalCategories: 24,
  },
]

const TABS: { role: UserRole; label: string }[] = [
  { role: 'viewer', label: 'Viewer' },
  { role: 'editor', label: 'Editor' },
  { role: 'admin', label: 'Admin' },
]

const profilesByRole = { viewer: viewers, editor: editors, admin: admins }

function App() {
  const [activeTab, setActiveTab] = useState<UserRole>('viewer')
  const profiles = profilesByRole[activeTab]

  return (
    <div className="app">
      <header className="app__header">
        <h1 className="app__title">User Profiles</h1>
        <p className="app__subtitle">Browse profiles by role</p>
      </header>

      <nav className="tabs" aria-label="User role tabs">
        {TABS.map(({ role, label }) => (
          <button
            key={role}
            className={`tabs__btn${activeTab === role ? ' tabs__btn--active' : ''}`}
            onClick={() => setActiveTab(role)}
            aria-selected={activeTab === role}
          >
            {label}
            <span className="tabs__badge">{profilesByRole[role].length}</span>
          </button>
        ))}
      </nav>

      <div className="tab-panel">
        <div className="profiles-grid">
          {profiles.map((user) => (
            <UserProfile key={user.id} user={user} />
          ))}
        </div>
      </div>
    </div>
  )
}

export default App
