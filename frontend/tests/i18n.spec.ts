import { expect, test } from '@playwright/test'

test('loads Turkish over HTTP and keeps the language after reload', async ({ page }) => {
  await page.goto('/residences')
  await page.getByRole('button', { name: 'GET Look up' }).click()
  await page.getByLabel('Residence ID').fill('901')

  const dictionary = page.waitForResponse((response) =>
    response.url().endsWith('/locales/tr.json') && response.ok()
  )
  await page.getByRole('combobox', { name: 'Interface language' }).selectOption('tr')
  await dictionary
  await expect(page.getByRole('heading', { name: 'İkamet kayıtları' })).toBeVisible()
  await expect(page.getByLabel('İkamet kayıt numarası')).toHaveValue('901')

  await page.reload()
  await expect(page.locator('html')).toHaveAttribute('lang', 'tr')
  await expect(page.getByRole('heading', { name: 'İkamet kayıtları' })).toBeVisible()
  await expect(page).toHaveURL('/residences')
})
