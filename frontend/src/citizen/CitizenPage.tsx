import { ResourcePage } from '../shared/ResourcePage'
import type { Operation } from '../shared/operation'

const operations = [
  { action: 'list', method: 'GET', path: '', input: 'pagination' },
  { action: 'read', method: 'GET', path: '/{id}', input: 'identifier' },
  {
    action: 'create', method: 'POST', path: '', input: 'body',
    example: { citizenId: '', firstName: '', lastName: '', birthDate: '2000-01-01T00:00:00Z', status: 'ACTIVE' },
  },
  { action: 'activate', method: 'GET', path: '/activate/{id}', input: 'identifier' },
  { action: 'suspend', method: 'GET', path: '/suspend/{id}', input: 'identifier' },
  { action: 'remove', method: 'DELETE', path: '/{id}', input: 'identifier' },
] as const satisfies readonly [Operation, ...Operation[]]

export function CitizenPage() {
  return <ResourcePage title="modules.citizens" basePath="/api/citizens" idLabel="request.citizensId" operations={operations} />
}
