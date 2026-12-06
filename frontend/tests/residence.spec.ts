import { expect, test } from '@playwright/test'

const residence = {
  residenceId: 901,
  city: 'Ankara',
  district: 'Cankaya',
  neighborhood: 'Kizilay',
  active: true,
}

test('sends residence create, update, and delete requests', async ({ page }) => {
  const updated = { ...residence, city: 'Izmir' }
  await page.route('**/api/residences', async (route) => {
    const request = route.request()
    const expected = request.method() === 'PUT' ? updated : residence
    expect(request.postDataJSON()).toEqual(expected)
    await route.fulfill({ json: expected })
  })
  await page.route('**/api/residences/901', async (route) => {
    expect(route.request().method()).toBe('DELETE')
    await route.fulfill({ json: updated })
  })

  await page.goto('/residences')
  const send = page.getByRole('button', { name: 'Send request' })
  const jsonBody = page.getByLabel('JSON body')

  await page.getByRole('button', { name: 'POST Create' }).click()
  await jsonBody.fill(JSON.stringify(residence))
  const create = page.waitForRequest((request) => request.url().endsWith('/api/residences') && request.method() === 'POST')
  await send.click()
  await create
  await expect(page.locator('pre')).toContainText('Ankara')

  await page.getByRole('button', { name: 'PUT Update' }).click()
  await jsonBody.fill(JSON.stringify(updated))
  const update = page.waitForRequest((request) => request.url().endsWith('/api/residences') && request.method() === 'PUT')
  await send.click()
  await update
  await expect(page.locator('pre')).toContainText('Izmir')

  await page.getByRole('button', { name: 'DELETE Delete' }).click()
  await page.getByLabel('Residence ID').fill('901')
  await send.click()
  await expect(page.getByText('HTTP 200', { exact: true })).toBeVisible()
  await expect(page.locator('pre')).toContainText('Izmir')
})

test('rejects malformed JSON before sending a residence request', async ({ page }) => {
  let requests = 0
  await page.route('**/api/residences', async (route) => {
    requests += 1
    await route.fulfill({ json: residence })
  })

  await page.goto('/residences')
  await page.getByRole('button', { name: 'POST Create' }).click()
  await page.getByLabel('JSON body').fill('{invalid')
  await page.getByRole('button', { name: 'Send request' }).click()
  await expect(page.getByRole('alert')).toHaveText('The request body must be a valid JSON object.')
  expect(requests).toBe(0)
})
