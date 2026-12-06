import { ArrowRight } from 'lucide-react'
import { useTranslation } from 'react-i18next'
import { Link } from 'react-router-dom'
import { resourceLinks } from '../shared/navigation'

export function AdminPage() {
  const { t } = useTranslation()

  return (
    <div className="workspace">
      <div className="module-heading"><h1>{t('brand.subtitle')}</h1></div>
      <div className="admin-links">
        {resourceLinks.map(({ path, label, Icon }) => (
          <Link key={path} className="admin-link" to={path}>
            <span className="admin-link-icon"><Icon size={20} /></span>
            <span>{t(label)}</span>
            <ArrowRight size={17} />
          </Link>
        ))}
      </div>
    </div>
  )
}
