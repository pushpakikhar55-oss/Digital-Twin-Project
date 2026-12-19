import axios from 'axios'

/**
 * Shared axios instance — every API call in the app should go through this,
 * not a fresh axios.get()/post() call, so the JWT is always attached
 * automatically (see docs/Build-Guide.md Step 6).
 */
const api = axios.create({
  baseURL: import.meta.env.VITE_API_URL || 'http://localhost:8080/api',
})

api.interceptors.request.use((config) => {
  const token = localStorage.getItem('setu_token')
  if (token) {
    config.headers.Authorization = `Bearer ${token}`
  }
  return config
})

// If a request comes back 401/403, the token is invalid or the role
// isn't permitted — bounce to login rather than showing a broken page.
api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response && (error.response.status === 401 || error.response.status === 403)) {
      localStorage.removeItem('setu_token')
      window.location.href = '/login'
    }
    return Promise.reject(error)
  }
)

export default api
