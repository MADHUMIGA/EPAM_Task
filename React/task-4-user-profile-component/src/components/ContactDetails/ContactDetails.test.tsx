import { render, screen } from '@testing-library/react'
import { ContactDetails } from './ContactDetails'

const contact = { phone: '+1 555-0101', location: 'New York, USA' }

describe('ContactDetails', () => {
  it('renders email', () => {
    render(<ContactDetails email="alice@example.com" contact={contact} />)
    expect(screen.getByText(/alice@example\.com/)).toBeInTheDocument()
  })

  it('renders phone', () => {
    render(<ContactDetails email="alice@example.com" contact={contact} />)
    expect(screen.getByText(/\+1 555-0101/)).toBeInTheDocument()
  })

  it('renders location', () => {
    render(<ContactDetails email="alice@example.com" contact={contact} />)
    expect(screen.getByText(/New York, USA/)).toBeInTheDocument()
  })
})
