import { useEffect, useState } from 'react'
import { fetchHealth } from '../lib/health'

type Status = 'checking' | 'up' | 'down'

const view: Record<Status, { label: string; dot: string }> = {
  checking: { label: 'Đang kiểm tra backend…', dot: 'bg-slate-400' },
  up: { label: 'Backend đang hoạt động', dot: 'bg-emerald-600' },
  down: { label: 'Không kết nối được backend', dot: 'bg-red-600' },
}

export function SystemStatus() {
  const [status, setStatus] = useState<Status>('checking')

  useEffect(() => {
    const controller = new AbortController()

    fetchHealth(controller.signal)
      .then((isUp) => {
        if (!controller.signal.aborted) setStatus(isUp ? 'up' : 'down')
      })
      .catch(() => {
        if (!controller.signal.aborted) setStatus('down')
      })

    return () => controller.abort()
  }, [])

  const { label, dot } = view[status]

  return (
    <p role="status" className="flex items-center gap-3 rounded-lg border border-slate-200 p-4">
      <span aria-hidden="true" className={`size-3 shrink-0 rounded-full ${dot}`} />
      {label}
    </p>
  )
}
