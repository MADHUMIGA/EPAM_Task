import { render, screen } from '@testing-library/react'
import { AdminStats } from './AdminStats'

const props = {
  totalViewers: 1200,
  totalEditors: 35,
  totalArticles: 870,
  totalCategories: 18,
}

describe('AdminStats', () => {
  it('renders total viewers', () => {
    render(<AdminStats {...props} />)
    expect(screen.getByText('1200')).toBeInTheDocument()
  })

  it('renders total editors', () => {
    render(<AdminStats {...props} />)
    expect(screen.getByText('35')).toBeInTheDocument()
  })

  it('renders total articles', () => {
    render(<AdminStats {...props} />)
    expect(screen.getByText('870')).toBeInTheDocument()
  })

  it('renders total categories', () => {
    render(<AdminStats {...props} />)
    expect(screen.getByText('18')).toBeInTheDocument()
  })

  it('renders Platform Statistics heading', () => {
    render(<AdminStats {...props} />)
    expect(screen.getByText('Platform Statistics')).toBeInTheDocument()
  })
})
