import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom'
import { AuthProvider, useAuth } from './context/AuthContext.jsx'

// Auth
import Login from './pages/Auth/Login.jsx'

// Role dashboards — each teammate builds out their own folder
// import CEODashboard from './pages/CEO/Dashboard.jsx'
// import ManagerDashboard from './pages/Manager/Dashboard.jsx'
// import HRDashboard from './pages/HR/Dashboard.jsx'
// import QualityDashboard from './pages/Quality/Dashboard.jsx'
// import WorkerDashboard from './pages/Worker/Dashboard.jsx'

/**
 * ProtectedRoute — wraps any page that requires login.
 * Add role checks here too once specific role-only pages exist,
 * e.g. <ProtectedRoute allowedRoles={['CEO','HR']}>
 */
function ProtectedRoute({ children }) {
  const { token } = useAuth()
  if (!token) return <Navigate to="/login" replace />
  return children
}

export default function App() {
  return (
    <AuthProvider>
      <BrowserRouter>
        <Routes>
          <Route path="/login" element={<Login />} />

          {/* TODO: replace with real dashboards as each role is built (Build Guide Step 6+) */}
          <Route path="/" element={
            <ProtectedRoute><div>Dashboard placeholder — build role routing here</div></ProtectedRoute>
          } />
        </Routes>
      </BrowserRouter>
    </AuthProvider>
  )
}
