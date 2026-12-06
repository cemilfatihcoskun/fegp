import { expect, test } from '@playwright/test'

test('sends the citizen list request with the selected pagination', async ({ page }) => {
  await page.route('**/api/citizens?*', async (route) => {
    const url = new URL(route.request().url())
    expect(route.request().method()).toBe('GET')
    expect(url.searchParams.get('page')).toBe('2')
    expect(url.searchParams.get('limit')).toBe('5')
    await route.fulfill({ json: [{ citizenId: '10000000146', firstName: 'Ali' }] })
  })

  await page.goto('/citizens')
  await page.getByRole('spinbutton', { name: 'Page', exact: true }).fill('2')
  await page.getByRole('spinbutton', { name: 'Page size' }).fill('5')
  await page.getByRole('button', { name: 'Send request' }).click()
  await expect(page.getByText('HTTP 200', { exact: true })).toBeVisible()
  await expect(page.locator('pre')).toContainText('10000000146')
})

test('shows the status and body of a failed citizen lookup', async ({ page }) => {
  await page.route('**/api/citizens/100', (route) => route.fulfill({
    status: 404,
    json: { detail: 'Citizen was not found.' },
  }))

  await page.goto('/citizens')
  await page.getByRole('button', { name: 'GET Look up' }).click()
  await page.getByLabel('Citizen ID').fill('100')
  await page.getByRole('button', { name: 'Send request' }).click()
  await expect(page.getByText('HTTP 404', { exact: true })).toBeVisible()
  await expect(page.locator('pre')).toContainText('Citizen was not found.')
})
