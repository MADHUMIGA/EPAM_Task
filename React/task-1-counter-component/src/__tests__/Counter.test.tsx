import { render, screen, fireEvent } from '@testing-library/react'
import '@testing-library/jest-dom'
import Counter from '../Counter'

describe('Counter Component', () => {
  test('renders initial count as 0', () => {
    render(<Counter />)
    expect(screen.getByTestId('count')).toHaveTextContent('Count: 0')
  })

  test('increments count', () => {
    render(<Counter />)
    fireEvent.click(screen.getByTestId('increment-btn'))
    expect(screen.getByTestId('count')).toHaveTextContent('Count: 1')
  })

  test('decrements count', () => {
    render(<Counter />)
    fireEvent.click(screen.getByTestId('decrement-btn'))
    expect(screen.getByTestId('count')).toHaveTextContent('Count: -1')
  })

  test('resets count to 0', () => {
    render(<Counter />)
    fireEvent.click(screen.getByTestId('increment-btn'))
    fireEvent.click(screen.getByTestId('reset-btn'))
    expect(screen.getByTestId('count')).toHaveTextContent('Count: 0')
  })
})
