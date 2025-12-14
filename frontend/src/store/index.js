import { configureStore } from '@reduxjs/toolkit'
import forecast from './forecastSlice'

export default configureStore({ reducer: { forecast } })
