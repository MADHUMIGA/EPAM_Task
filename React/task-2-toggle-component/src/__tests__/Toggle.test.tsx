import { render, screen, fireEvent } from '@testing-library/react'
import Toggle from '../Toggle'

describe('Toggle Component', () => {
  test('renders initial state as OFF', () => {
    render(<Toggle />)
    expect(screen.getByTestId('toggle-status')).toHaveTextContent('State: OFF')
  })

  test('toggles state to ON', () => {
    render(<Toggle />)
    fireEvent.click(screen.getByTestId('toggle-button'))
    expect(screen.getByTestId('toggle-status')).toHaveTextContent('State: ON')
  })

  test('toggles state back to OFF', () => {
    render(<Toggle />)
    const button = screen.getByTestId('toggle-button')

    fireEvent.click(button) // ON
    fireEvent.click(button) // OFF

    expect(screen.getByTestId('toggle-status')).toHaveTextContent('State: OFF')
  })
})
