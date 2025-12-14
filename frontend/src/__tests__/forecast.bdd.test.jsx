import React from 'react'
import { render, screen } from '@testing-library/react'
import userEvent from '@testing-library/user-event'
import { Provider } from 'react-redux'
import store from '../../store'
import App from '../../App'

beforeEach(() => {
  global.fetch = jest.fn().mockResolvedValue({
    ok: true,
    json: async () => ({ city: 'London', units: 'metric', days: [
      { date: '2025-10-18', highC: 41, lowC: 22, times: { highAt: '12:00', lowAt: '06:00' }, advisories:[
        { type:'sunscreen', message:'Use sunscreen lotion', windows:['12:00-12:00'] }
      ]}
    ] })
  })
})

test('Given a city, When user requests forecast, Then advisories are shown', async () => {
  render(<Provider store={store}><App/></Provider>)
  await userEvent.clear(screen.getByLabelText(/city/i))
  await userEvent.type(screen.getByLabelText(/city/i), 'London')
  await userEvent.click(screen.getByRole('button', { name: /get forecast/i }))
  expect(await screen.findByText(/Use sunscreen lotion/i)).toBeInTheDocument()
})
