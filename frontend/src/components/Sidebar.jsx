import { useTranslation } from 'react-i18next'

/**
 * Reference pattern for a shared component. Notice there is no separate
 * .css file — Tailwind's utility classes (bg-*, p-*, text-*) go straight
 * in className. Swap the `items` list per role once each dashboard exists.
 */
export default function Sidebar({ items = [], activeId, onSelect }) {
  const { t } = useTranslation()

  return (
    <div className="w-56 bg-[#1C2126] border-r border-[#333B42] h-screen p-3">
      {items.map((item) => (
        <div
          key={item.id}
          onClick={() => onSelect(item.id)}
          className={`flex items-center gap-2 px-3 py-3 rounded cursor-pointer mb-1 text-sm
            ${activeId === item.id
              ? 'bg-[#232A31] text-amber border-l-2 border-amber font-semibold'
              : 'text-gray-400 hover:bg-[#232A31] hover:text-white'}`}
        >
          <span>{item.icon}</span>
          {t(item.labelKey)}
        </div>
      ))}
    </div>
  )
}
