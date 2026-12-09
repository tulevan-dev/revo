import { SystemStatus } from '../pages/SystemStatus'

export function App() {
  return (
    <main className="mx-auto flex min-h-dvh max-w-md flex-col justify-center gap-6 px-4 text-slate-900">
      <header>
        <h1 className="text-3xl font-semibold">Revo</h1>
        <p className="mt-1 text-slate-600">Ôn tập sau buổi luyện Speaking</p>
      </header>
      <SystemStatus />
    </main>
  )
}
