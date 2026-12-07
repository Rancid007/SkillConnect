import axios from 'axios'
export const authApi = axios.create({ baseURL: 'http://localhost:8081/api/auth' })
export const courseApi = axios.create({ baseURL: 'http://localhost:8082/api/courses' })
export const enrollmentApi = axios.create({ baseURL: 'http://localhost:8083/api/enrollments' })
const addToken = config => {
  const token = localStorage.getItem('token')
  if (token) config.headers.Authorization = `Bearer ${token}`
  return config
}
;[courseApi, enrollmentApi, authApi].forEach(api => api.interceptors.request.use(addToken))
export const errorMessage = e => e.response?.data?.message || e.response?.data?.error || e.message || 'Something went wrong'
