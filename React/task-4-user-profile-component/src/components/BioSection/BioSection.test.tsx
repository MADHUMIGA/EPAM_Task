import { render, screen } from '@testing-library/react'
import { BioSection } from './BioSection'

const props = {
  bio: 'Passionate tech writer.',
  articlesCreated: 42,
  articleCategories: ['Technology', 'Web Dev'],
}

describe('BioSection', () => {
  it('renders bio text', () => {
    render(<BioSection {...props} />)
    expect(screen.getByText('Passionate tech writer.')).toBeInTheDocument()
  })

  it('renders articles count', () => {
    render(<BioSection {...props} />)
    expect(screen.getByText('42')).toBeInTheDocument()
  })

  it('renders all categories', () => {
    render(<BioSection {...props} />)
    expect(screen.getByText('Technology')).toBeInTheDocument()
    expect(screen.getByText('Web Dev')).toBeInTheDocument()
  })
})
