import { useState, useEffect } from 'react'
import { useTranslation } from 'react-i18next'
import { BarChart, Bar, XAxis, YAxis, ResponsiveContainer } from 'recharts'
import Sidebar from '../../components/Sidebar.jsx'
import Topbar from '../../components/Topbar.jsx'
import api from '../../services/api.js'

/**
 * Reference pattern for a COMPLETE page — this is what every dashboard
 * page in the app should look like structurally:
 *   1. Topbar + Sidebar (shared layout)
 *   2. useEffect() fetches real data from the backend via api.js
 *   3. Recharts renders it
 * Build Guide Step 7 (Attendance) is the backend counterpart to this page.
 */
export default function MyAttendance() {
  const { t } = useTranslation()
  const [activeId, setActiveId] = useState('attendance')
  const [weekData, setWeekData] = useState([])
  const [loading, setLoading] = useState(true)

  const navItems = [
    { id: 'profile', icon: '🪪', labelKey: 'appName' },
    { id: 'attendance', icon: '🕒', labelKey: 'attendance' },
    { id: 'leaves', icon: '🗓️', labelKey: 'leaves' },
  ]

  useEffect(() => {
    // TODO (Backend Step 7): GET /api/attendance/me/week must exist and
    // return [{ day: 'Mon', present: 1 }, ...] scoped to the logged-in user
    // via their JWT — never pass an employeeId from the frontend for "me".
    api.get('/attendance/me/week')
      .then((res) => setWeekData(res.data))
      .catch(() => setWeekData([])) // backend not built yet — fails gracefully
      .finally(() => setLoading(false))
  }, [])

  function handleCheckIn() {
    api.post('/attendance/check-in').then(() => alert('Checked in!'))
  }

  return (
    <div className="flex h-screen bg-[#14171A] text-white">
      <Sidebar items={navItems} activeId={activeId} onSelect={setActiveId} />
      <div className="flex-1 flex flex-col">
        <Topbar />
        <div className="p-6">
          <h2 className="text-2xl font-bold mb-4">{t('attendance')}</h2>

          <button
            onClick={handleCheckIn}
            className="bg-amber text-black font-semibold px-5 py-3 rounded mb-6"
          >
            ✅ {t('checkIn')}
          </button>

          <div className="bg-[#1C2126] rounded-lg p-4" style={{ height: 260 }}>
            {loading ? (
              <p className="text-gray-400">Loading…</p>
            ) : (
              <ResponsiveContainer width="100%" height="100%">
                <BarChart data={weekData}>
                  <XAxis dataKey="day" stroke="#8E96A0" />
                  <YAxis stroke="#8E96A0" />
                  <Bar dataKey="present" fill="#4FB6A9" />
                </BarChart>
              </ResponsiveContainer>
            )}
          </div>
        </div>
      </div>
    </div>
  )
}
