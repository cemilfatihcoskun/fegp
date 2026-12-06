import { ResourcePage } from '../shared/ResourcePage'
import type { Operation } from '../shared/operation'

const example = { residenceId: 1, city: '', district: '', neighborhood: '', active: true }

const operations = [
  { action: 'list', method: 'GET', path: '', input: 'pagination' },
  { action: 'read', method: 'GET', path: '/{id}', input: 'identifier' },
  { action: 'create', method: 'POST', path: '', input: 'body', example },
  { action: 'update', method: 'PUT', path: '', input: 'body', example },
  { action: 'remove', method: 'DELETE', path: '/{id}', input: 'identifier' },
] as const satisfies readonly [Operation, ...Operation[]]

export function ResidencePage() {
  return <ResourcePage title="modules.residences" basePath="/api/residences" idLabel="request.residencesId" operations={operations} />
}
