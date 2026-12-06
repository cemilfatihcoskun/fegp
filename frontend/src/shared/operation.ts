export type Operation = {
  action: string
  method: 'GET' | 'POST' | 'PUT' | 'DELETE'
  path: string
  input: 'pagination' | 'identifier' | 'body'
  example?: Record<string, string | number | boolean>
}
