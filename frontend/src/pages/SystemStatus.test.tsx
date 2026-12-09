import { render, screen } from '@testing-library/react'
import { afterEach, describe, expect, it, vi } from 'vitest'
import { SystemStatus } from './SystemStatus'

describe('SystemStatus', () => {
  afterEach(() => vi.unstubAllGlobals())

  it('shows that the backend is up', async () => {
    vi.stubGlobal('fetch', vi.fn().mockResolvedValue(Response.json({ status: 'UP' })))
    render(<SystemStatus />)
    expect(await screen.findByText('Backend đang hoạt động')).toBeInTheDocument()
  })

  it('reports an unhealthy backend', async () => {
    vi.stubGlobal(
      'fetch',
      vi.fn().mockResolvedValue(Response.json({ status: 'DOWN' }, { status: 503 })),
    )
    render(<SystemStatus />)
    expect(await screen.findByText('Không kết nối được backend')).toBeInTheDocument()
  })

  it('reports a network failure', async () => {
    vi.stubGlobal('fetch', vi.fn().mockRejectedValue(new TypeError('Failed to fetch')))
    render(<SystemStatus />)
    expect(await screen.findByText('Không kết nối được backend')).toBeInTheDocument()
  })
})
