import { Building2, LayoutDashboard, UsersRound } from 'lucide-react'

export const adminLink = { path: '/admin', label: 'brand.subtitle', Icon: LayoutDashboard }
export const citizenLink = { path: '/citizens', label: 'modules.citizens', Icon: UsersRound }
export const residenceLink = { path: '/residences', label: 'modules.residences', Icon: Building2 }
export const resourceLinks = [citizenLink, residenceLink]
