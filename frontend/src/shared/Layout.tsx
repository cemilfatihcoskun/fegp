import { ArrowRight, ChevronDown, Globe2, Layers3 } from 'lucide-react'
import { useEffect } from 'react'
import { useTranslation } from 'react-i18next'
import { NavLink, Outlet } from 'react-router-dom'
import { languages, languageStorageKey } from '../i18n'
import { adminLink, resourceLinks } from './navigation'

export function Layout() {
  const { t, i18n } = useTranslation()
  const language = i18n.resolvedLanguage ?? 'tr'

  useEffect(() => {
    document.documentElement.lang = language
    document.title = t('brand.title')
  }, [language, t])

  async function changeLanguage(locale: string) {
    await i18n.changeLanguage(locale)
    localStorage.setItem(languageStorageKey, locale)
  }

  return (
    <div className="shell">
      <aside className="sidebar">
        <div className="brand">
          <span className="brand-icon"><Layers3 size={20} /></span>
          <span>{t('brand.name')}<small>{t('brand.title')}</small></span>
        </div>
        <nav aria-label={t('modules.heading')}>
          <h2>{t('modules.heading')}</h2>
          {[adminLink, ...resourceLinks].map(({ path, label, Icon }) => (
            <NavLink key={path} to={path} className="module" end>
              {({ isActive }) => (
                <>
                  <Icon size={17} /> <span>{t(label)}</span>
                  {isActive && <ArrowRight size={15} className="module-arrow" />}
                </>
              )}
            </NavLink>
          ))}
        </nav>
      </aside>

      <main>
        <header className="topbar">
          <span className="topbar-title">{t('brand.title')}</span>
          <label className="language">
            <Globe2 size={16} />
            <select aria-label={t('language.label')} value={language}
              onChange={(event) => void changeLanguage(event.target.value)}>
              {languages.map((locale) => <option key={locale} value={locale}>{t(`language.${locale}`)}</option>)}
            </select>
            <ChevronDown size={13} />
          </label>
        </header>
        <Outlet />
      </main>
    </div>
  )
}
