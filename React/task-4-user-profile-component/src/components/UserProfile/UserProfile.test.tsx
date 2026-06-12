import { render, screen } from '@testing-library/react'
import { UserProfile } from './UserProfile'
import type { ViewerUser, EditorUser, AdminUser } from '../../types/user'

const baseContact = { phone: '+1 555-0000', location: 'Testville' }

const viewer: ViewerUser = {
  id: '1',
  role: 'viewer',
  name: 'Alice Viewer',
  email: 'alice@test.com',
  avatar: '',
  contact: baseContact,
}

const editor: EditorUser = {
  id: '2',
  role: 'editor',
  name: 'Bob Editor',
  email: 'bob@test.com',
  avatar: '',
  contact: baseContact,
  bio: 'Tech writer.',
  articlesCreated: 10,
  articleCategories: ['Tech'],
}

const admin: AdminUser = {
  id: '3',
  role: 'admin',
  name: 'Carol Admin',
  email: 'carol@test.com',
  avatar: '',
  contact: baseContact,
  totalViewers: 100,
  totalEditors: 5,
  totalArticles: 200,
  totalCategories: 8,
}

describe('UserProfile — Viewer', () => {
  it('renders name and email', () => {
    render(<UserProfile user={viewer} />)
    expect(screen.getByText('Alice Viewer')).toBeInTheDocument()
    expect(screen.getByText(/alice@test\.com/)).toBeInTheDocument()
  })

  it('renders viewer role badge', () => {
    render(<UserProfile user={viewer} />)
    expect(screen.getByText('viewer')).toBeInTheDocument()
  })

  it('does not render bio or admin stats', () => {
    render(<UserProfile user={viewer} />)
    expect(screen.queryByText(/Tech writer/)).not.toBeInTheDocument()
    expect(screen.queryByText('Platform Statistics')).not.toBeInTheDocument()
  })
})

describe('UserProfile — Editor', () => {
  it('renders name, email and bio', () => {
    render(<UserProfile user={editor} />)
    expect(screen.getByText('Bob Editor')).toBeInTheDocument()
    expect(screen.getByText('Tech writer.')).toBeInTheDocument()
  })

  it('renders article count and categories', () => {
    render(<UserProfile user={editor} />)
    expect(screen.getByText('10')).toBeInTheDocument()
    expect(screen.getByText('Tech')).toBeInTheDocument()
  })

  it('does not render admin stats', () => {
    render(<UserProfile user={editor} />)
    expect(screen.queryByText('Platform Statistics')).not.toBeInTheDocument()
  })
})

describe('UserProfile — Admin', () => {
  it('renders name and email', () => {
    render(<UserProfile user={admin} />)
    expect(screen.getByText('Carol Admin')).toBeInTheDocument()
    expect(screen.getByText(/carol@test\.com/)).toBeInTheDocument()
  })

  it('renders admin statistics', () => {
    render(<UserProfile user={admin} />)
    expect(screen.getByText('Platform Statistics')).toBeInTheDocument()
    expect(screen.getByText('100')).toBeInTheDocument()
    expect(screen.getByText('5')).toBeInTheDocument()
  })

  it('does not render bio section', () => {
    render(<UserProfile user={admin} />)
    expect(screen.queryByText('Tech writer.')).not.toBeInTheDocument()
  })
})
