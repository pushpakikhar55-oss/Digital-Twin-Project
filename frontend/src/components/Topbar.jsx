import { useTranslation } from 'react-i18next'
import { useAuth } from '../context/AuthContext.jsx'

export default function Topbar() {
  const { t, i18n } = useTranslation()
  const { user, logout } = useAuth()

  function changeLanguage(lang) {
    i18n.changeLanguage(lang)
    localStorage.setItem('setu_lang', lang)
  }

  return (
    <div className="h-15 bg-[#1C2126] border-b border-[#333B42] flex items-center justify-between px-5 py-3">
      <div className="font-bold text-lg">
        {t('appName')} <span className="text-amber">OS</span>
      </div>
      <div className="flex items-center gap-3 text-sm">
        <select onChange={(e) => changeLanguage(e.target.value)} className="bg-[#232A31] text-white rounded px-2 py-1">
          <option value="en">English</option>
          <option value="hi">हिंदी</option>
          <option value="mr">मराठी</option>
        </select>
        <span>{user?.name} · {user?.role}</span>
        <button onClick={logout} className="border border-gray-600 rounded px-3 py-1 hover:border-red-400">
          {t('signOut')}
        </button>
      </div>
    </div>
  )
}
