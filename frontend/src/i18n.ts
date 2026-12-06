import i18next from 'i18next'
import HttpBackend from 'i18next-http-backend'
import { initReactI18next } from 'react-i18next'

export const languages = ['tr', 'en'] as const
export const languageStorageKey = 'fegp.locale'

const savedLanguage = localStorage.getItem(languageStorageKey)
const browserLanguage = navigator.language.split('-')[0]
const language = languages.find((item) => item === savedLanguage)
  ?? languages.find((item) => item === browserLanguage)
  ?? 'tr'

export const i18nReady = i18next.use(HttpBackend).use(initReactI18next).init({
  lng: language,
  fallbackLng: 'en',
  supportedLngs: [...languages],
  backend: { loadPath: `${import.meta.env.BASE_URL}locales/{{lng}}.json` },
  interpolation: { escapeValue: false },
})
