import { createRoot } from 'react-dom/client'
import { i18nReady } from './i18n'
import { App } from './App'
import './styles.css'

void i18nReady.then(() => {
  createRoot(document.getElementById('root')!).render(<App />)
})
