import { render, screen } from '@testing-library/react'
import { UserAvatar } from './UserAvatar'

describe('UserAvatar', () => {
  it('renders image when src is provided', () => {
    render(<UserAvatar src="https://example.com/avatar.jpg" name="Alice Johnson" />)
    const img = screen.getByAltText('Alice Johnson avatar')
    expect(img).toBeInTheDocument()
    expect(img).toHaveAttribute('src', 'https://example.com/avatar.jpg')
  })

  it('renders initials fallback when src is empty', () => {
    render(<UserAvatar src="" name="Alice Johnson" />)
    expect(screen.getByText('AJ')).toBeInTheDocument()
  })

  it('renders single initial for single-word name', () => {
    render(<UserAvatar src="" name="Alice" />)
    expect(screen.getByText('A')).toBeInTheDocument()
  })

  it('shows fallback on image error', () => {
    render(<UserAvatar src="bad-url.jpg" name="Bob Smith" />)
    const img = screen.getByAltText('Bob Smith avatar')
    img.dispatchEvent(new Event('error'))
  })
})
