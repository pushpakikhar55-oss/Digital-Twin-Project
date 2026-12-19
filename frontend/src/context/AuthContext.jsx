import { createContext, useContext, useState } from 'react'
import api from '../services/api.js'

const AuthContext = createContext(null)

export function AuthProvider({ children }) {
  const [token, setToken] = useState(localStorage.getItem('setu_token'))
  const [user, setUser] = useState(null) // { id, name, role, factoryId }

  async function login(username, password) {
    // Backend Step 4 exposes POST /api/auth/login returning { token, user }
    const res = await api.post('/auth/login', { username, password })
    localStorage.setItem('setu_token', res.data.token)
    setToken(res.data.token)
    setUser(res.data.user)
    return res.data.user
  }

  function logout() {
    localStorage.removeItem('setu_token')
    setToken(null)
    setUser(null)
  }

  return (
    <AuthContext.Provider value={{ token, user, login, logout }}>
      {children}
    </AuthContext.Provider>
  )
}

export function useAuth() {
  return useContext(AuthContext)
}
