import { useState } from 'react'
import { useTranslation } from 'react-i18next'
import { MethodBadge } from './MethodBadge'
import { RequestPanel } from './RequestPanel'
import type { Operation } from './operation'

type ResourcePageProps = {
  title: string
  basePath: string
  idLabel: string
  operations: readonly [Operation, ...Operation[]]
}

export function ResourcePage({ title, basePath, idLabel, operations }: ResourcePageProps) {
  const { t } = useTranslation()
  const [operation, selectOperation] = useState(operations[0])

  return (
    <div className="workspace">
      <div className="module-heading">
        <h1>{t(title)}</h1>
        <code>{basePath}</code>
      </div>
      <section className="operations" aria-label={t('operations.heading')}>
        <h2>{t('operations.heading')}</h2>
        <div className="operation-list">
          {operations.map((item) => (
            <button key={item.action} type="button" className="operation" aria-pressed={item.action === operation.action}
              onClick={() => selectOperation(item)}>
              <MethodBadge method={item.method} /> {t(`actions.${item.action}`)}
            </button>
          ))}
        </div>
      </section>
      <RequestPanel key={operation.action} basePath={basePath} idLabel={idLabel} operation={operation} />
    </div>
  )
}
