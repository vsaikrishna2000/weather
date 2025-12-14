import React, { useState } from 'react'
import { useDispatch, useSelector } from 'react-redux'
import { fetchForecast } from './store/forecastSlice'

export default function App() {
  const [city, setCity] = useState('London')
  const [units, setUnits] = useState('metric')
  const [offline, setOffline] = useState(false)
  const dispatch = useDispatch()
  const { loading, error, data } = useSelector(s => s.forecast)

  const onSubmit = (e) => {
    e.preventDefault()
    if (!city.trim()) return
    dispatch(fetchForecast({ city: city.trim(), units, offline }))
  }

  return (
    <div style={{ fontFamily: 'system-ui', padding: 24 }}>
      <h1>Weather Prediction (Next 3 Days)</h1>
      <form onSubmit={onSubmit}>
        <div>
          <label>City</label><br/>
          <input value={city} onChange={e => setCity(e.target.value)} placeholder="e.g., London" />
        </div>
        <div>
          <label>Units</label><br/>
          <select value={units} onChange={e => setUnits(e.target.value)}>
            <option value="metric">metric (°C)</option>
            <option value="imperial">imperial (°F)</option>
          </select>
        </div>
        <label><input type="checkbox" checked={offline} onChange={e => setOffline(e.target.checked)} /> Offline</label>
        <div><button type="submit">Get Forecast</button></div>
      </form>

      {loading && <p>Loading...</p>}
      {error && <p style={{color:'red'}}>Error: {error}</p>}
      {data && (
        <div>
          <h2>{data.city} (units: {data.units})</h2>
          {(data.days||[]).map(d => (
            <div key={d.date} style={{border:'1px solid #ddd', borderRadius:8, padding:12, marginTop:12}}>
              <h3>{d.date}</h3>
              <div>High: {d.highC.toFixed(1)}°C {d.times?.highAt ? `(at ${d.times.highAt})` : ''}</div>
              <div>Low: {d.lowC.toFixed(1)}°C {d.times?.lowAt ? `(at ${d.times.lowAt})` : ''}</div>
              <div>
                {(d.advisories||[]).length ? d.advisories.map((a,i) => (
                  <div key={i} style={{display:'inline-block', background:'#eef', padding:'2px 6px', margin:4, borderRadius:4}}>
                    {a.message} — {a.windows?.join(', ') || 'all day'}
                  </div>
                )) : <em>No advisories</em>}
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  )
}
