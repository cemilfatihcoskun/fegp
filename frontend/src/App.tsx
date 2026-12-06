import { BrowserRouter, Navigate, Route, Routes } from 'react-router-dom'
import { AdminPage } from './admin/AdminPage'
import { CitizenPage } from './citizen/CitizenPage'
import { ResidencePage } from './residence/ResidencePage'
import { Layout } from './shared/Layout'
import { adminLink, citizenLink, residenceLink } from './shared/navigation'

export function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route element={<Layout />}>
          <Route path={adminLink.path} element={<AdminPage />} />
          <Route path={citizenLink.path} element={<CitizenPage />} />
          <Route path={residenceLink.path} element={<ResidencePage />} />
          <Route path="*" element={<Navigate to={adminLink.path} replace />} />
        </Route>
      </Routes>
    </BrowserRouter>
  )
}
