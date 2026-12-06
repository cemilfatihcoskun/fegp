import type { Operation } from './operation'

export function MethodBadge({ method }: { method: Operation['method'] }) {
  return <span className="method" data-method={method}>{method}</span>
}
