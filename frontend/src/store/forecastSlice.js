import { createAsyncThunk, createSlice } from '@reduxjs/toolkit'

export const fetchForecast = createAsyncThunk('forecast/fetch', async ({ city, units, offline }) => {
  const q = new URLSearchParams({ city, units, offline: String(offline) })
  const res = await fetch(`/api/v1/forecast?${q.toString()}`)
  if (!res.ok) throw new Error(await res.text())
  return await res.json()
})

const slice = createSlice({
  name: 'forecast',
  initialState: { loading: false, error: null, data: null },
  reducers: {},
  extraReducers: (b) => {
    b.addCase(fetchForecast.pending, (s) => { s.loading = true; s.error = null })
    b.addCase(fetchForecast.fulfilled, (s, a) => { s.loading = false; s.data = a.payload })
    b.addCase(fetchForecast.rejected, (s, a) => { s.loading = false; s.error = a.error.message || 'Error' })
  }
})

export default slice.reducer
