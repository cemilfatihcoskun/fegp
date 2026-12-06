import { Braces, Send, Terminal } from 'lucide-react'
import { type FormEvent, useState } from 'react'
import { useTranslation } from 'react-i18next'
import { MethodBadge } from './MethodBadge'
import type { Operation } from './operation'

type RequestPanelProps = {
  basePath: string
  idLabel: string
  operation: Operation
}

type ApiResponse = { status: number; ok: boolean; body: string }
type RequestError = 'invalidJson' | 'network' | 'invalidId'

export function RequestPanel({ basePath, idLabel, operation }: RequestPanelProps) {
  const { t } = useTranslation()
  const [page, setPage] = useState('0')
  const [limit, setLimit] = useState('10')
  const [id, setId] = useState('')
  const [body, setBody] = useState(() => JSON.stringify(operation.example ?? {}, null, 2))
  const [response, setResponse] = useState<ApiResponse>()
  const [error, setError] = useState<RequestError>()
  const [pending, setPending] = useState(false)
  const identifier = id.trim()
  const path = identifier ? operation.path.replace('{id}', encodeURIComponent(identifier)) : operation.path
  const query = operation.input === 'pagination' ? '?' + new URLSearchParams({ page, limit }) : ''
  const url = `${basePath}${path}${query}`

  async function send(event: FormEvent<HTMLFormElement>) {
    event.preventDefault()
    if (pending) return
    setError(undefined)
    setResponse(undefined)

    if (operation.input === 'identifier' && !identifier) {
      setError('invalidId')
      return
    }

    const hasBody = operation.input === 'body'
    if (hasBody) {
      try {
        const payload: unknown = JSON.parse(body)
        if (!payload || typeof payload !== 'object' || Array.isArray(payload)) {
          setError('invalidJson')
          return
        }
      } catch {
        setError('invalidJson')
        return
      }
    }

    setPending(true)
    try {
      const result = await fetch(url, {
        method: operation.method,
        headers: hasBody ? { 'Content-Type': 'application/json' } : undefined,
        body: hasBody ? body : undefined,
      })
      setResponse({ status: result.status, ok: result.ok, body: await result.text() })
    } catch {
      setError('network')
    } finally {
      setPending(false)
    }
  }

  return (
    <div className="panels">
      <section className="panel">
        <div className="panel-heading"><Send size={17} /><h2>{t('request.heading')}</h2></div>
        <form className="request-form" onSubmit={send}>
          <div className="url"><MethodBadge method={operation.method} /><code>{url}</code></div>

          {operation.input === 'pagination' && (
            <div className="fields">
              <label>{t('request.page')}
                <input type="number" min="0" required value={page} onChange={(event) => setPage(event.target.value)} />
              </label>
              <label>{t('request.limit')}
                <input type="number" min="1" required value={limit} onChange={(event) => setLimit(event.target.value)} />
              </label>
            </div>
          )}
          {operation.input === 'identifier' && (
            <label>{t(idLabel)}
              <input required inputMode="numeric" value={id} onChange={(event) => setId(event.target.value)} />
            </label>
          )}
          {operation.input === 'body' && (
            <label>{t('request.body')}
              <textarea spellCheck={false} rows={8} required value={body} onChange={(event) => setBody(event.target.value)} />
            </label>
          )}

          <button type="submit" className="send" disabled={pending}>
            <Send size={16} /> {t(pending ? 'request.sending' : 'request.send')}
          </button>
        </form>
      </section>

      <section className="panel response" aria-live="polite" aria-busy={pending}>
        <div className="panel-heading">
          <Terminal size={18} /><h2>{t('response.heading')}</h2>
          {response && <span className="status" data-ok={response.ok}>HTTP {response.status}</span>}
        </div>
        {response
          ? <pre tabIndex={0}>{response.body || t('response.empty')}</pre>
          : <div className="response-placeholder" role={error ? 'alert' : undefined}>
              <span className="response-icon"><Braces size={23} /></span>
              <p>{t(error ? `errors.${error}` : pending ? 'response.pending' : 'response.waiting')}</p>
            </div>}
      </section>
    </div>
  )
}
