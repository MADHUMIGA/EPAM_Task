export type UserRole = 'viewer' | 'editor' | 'admin'

export interface ContactDetails {
  phone: string
  location: string
}

export interface BaseUser {
  id: string
  name: string
  email: string
  avatar: string
  contact: ContactDetails
}

export interface ViewerUser extends BaseUser {
  role: 'viewer'
}

export interface EditorUser extends BaseUser {
  role: 'editor'
  bio: string
  articlesCreated: number
  articleCategories: string[]
}

export interface AdminUser extends BaseUser {
  role: 'admin'
  totalViewers: number
  totalEditors: number
  totalArticles: number
  totalCategories: number
}

export type User = ViewerUser | EditorUser | AdminUser
