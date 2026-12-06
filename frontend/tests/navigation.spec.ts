import { expect, test } from '@playwright/test'

test('opens the admin and resource pages at separate URLs', async ({ page }) => {
  await page.goto('/')
  await expect(page).toHaveURL('/admin')
  await expect(page.getByRole('heading', { name: 'Admin panel' })).toBeVisible()
  await expect(page.getByRole('button', { name: 'Send request' })).toHaveCount(0)

  await page.getByRole('main').getByRole('link', { name: 'Citizens' }).click()
  await expect(page).toHaveURL('/citizens')
  await expect(page.getByRole('heading', { name: 'Citizens' })).toBeVisible()

  await page.getByRole('navigation').getByRole('link', { name: 'Residences' }).click()
  await expect(page).toHaveURL('/residences')
  await page.reload()
  await expect(page.getByRole('heading', { name: 'Residences' })).toBeVisible()

  await page.goBack()
  await expect(page.getByRole('heading', { name: 'Citizens' })).toBeVisible()
  await page.goBack()
  await expect(page.getByRole('heading', { name: 'Admin panel' })).toBeVisible()
})
