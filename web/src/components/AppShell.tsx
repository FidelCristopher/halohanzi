import React from 'react';
import { BookOpen, Compass, Dumbbell, Flame, Headphones, User } from 'lucide-react';

export type NavTab = 'belajar' | 'latihan' | 'cerita' | 'imersi' | 'saya';

interface AppShellProps {
  activeTab: NavTab;
  onSelectTab: (tab: NavTab) => void;
  /** Full-bleed layout for the ocean island map in Belajar tab */
  fullBleed?: boolean;
  children: React.ReactNode;
}

const NAV_ITEMS: { id: NavTab; label: string; icon: React.ComponentType<{ className?: string }> }[] = [
  { id: 'belajar', label: 'Belajar', icon: Compass },
  { id: 'latihan', label: 'Latihan', icon: Dumbbell },
  { id: 'cerita', label: 'Cerita', icon: BookOpen },
  { id: 'imersi', label: 'Imersi', icon: Headphones },
  { id: 'saya', label: 'Saya', icon: User },
];

export const AppShell: React.FC<AppShellProps> = ({
  activeTab,
  onSelectTab,
  fullBleed = false,
  children,
}) => {
  return (
    <div className="min-h-screen flex flex-col md:flex-row bg-[#FFFDF8] text-slate-900">
      {/* Desktop / Tablet Sidebar (>= 768px) — 1-to-1 APK Sky-Blue Active Pill */}
      <aside className="hidden md:flex md:flex-col md:w-64 lg:w-72 shrink-0 bg-white border-r border-sky-100 sticky top-0 h-screen shadow-sm">
        <div className="px-6 py-6 flex items-center gap-3 border-b border-slate-100">
          <div className="w-10 h-10 rounded-2xl bg-gradient-to-br from-sky-500 to-blue-600 text-white flex items-center justify-center font-hanzi font-bold text-xl shadow-sm">
            汉
          </div>
          <div>
            <h1 className="font-extrabold text-lg tracking-tight text-slate-900 leading-none">
              HaloHanzi
            </h1>
            <p className="text-xs text-slate-500 mt-1 font-medium">HSK 1–6 Interaktif</p>
          </div>
        </div>

        <nav className="flex-1 px-4 py-5 space-y-1.5" aria-label="Navigasi Utama">
          {NAV_ITEMS.map(({ id, label, icon: Icon }) => {
            const active = activeTab === id;
            return (
              <button
                key={id}
                type="button"
                onClick={() => onSelectTab(id)}
                className={`w-full flex items-center gap-3.5 px-4 py-3 rounded-full text-sm font-semibold transition-all ${
                  active
                    ? 'bg-[#E0F2FE] text-[#0284C7] shadow-sm ring-1 ring-sky-200/80'
                    : 'text-slate-600 hover:bg-slate-100/80 hover:text-slate-900'
                }`}
              >
                <Icon className={`w-5 h-5 ${active ? 'text-[#0284C7]' : 'text-slate-400'}`} />
                <span>{label}</span>
                {active && <span className="ml-auto w-2 h-2 rounded-full bg-[#0284C7]" />}
              </button>
            );
          })}
        </nav>

        <div className="p-4 m-4 rounded-2xl bg-gradient-to-br from-amber-50 to-orange-50 border border-amber-200/60">
          <div className="flex items-center gap-2.5">
            <div className="w-8 h-8 rounded-xl bg-amber-500/15 text-amber-600 flex items-center justify-center">
              <Flame className="w-4 h-4" />
            </div>
            <div>
              <p className="text-xs font-bold text-amber-900">275 Bab • 419 Cerita</p>
              <p className="text-[11px] text-amber-700">100% Sinkron dengan APK</p>
            </div>
          </div>
        </div>
      </aside>

      {/* Main Content Area */}
      <main
        className={`flex-1 min-w-0 pb-28 md:pb-8 ${
          fullBleed ? 'w-full' : 'max-w-6xl w-full mx-auto px-4 sm:px-6 lg:px-8 py-5 md:py-8'
        }`}
      >
        {children}
      </main>

      {/* Mobile Floating Rounded Pill Bottom Navigation (< 768px) — Exact APK Parity */}
      <nav
        aria-label="Navigasi Bawah"
        className="md:hidden fixed bottom-0 inset-x-0 z-40 px-3 pb-safe pt-2 pointer-events-none"
      >
        <div className="pointer-events-auto max-w-md mx-auto bg-white/95 backdrop-blur-md border border-sky-100 shadow-lg shadow-sky-900/10 rounded-full px-2 py-1.5 flex items-center justify-around">
          {NAV_ITEMS.map(({ id, label, icon: Icon }) => {
            const active = activeTab === id;
            return (
              <button
                key={id}
                type="button"
                onClick={() => onSelectTab(id)}
                className={`flex flex-col items-center justify-center gap-0.5 px-3.5 py-1.5 rounded-full transition-all ${
                  active ? 'bg-[#E0F2FE] text-[#0284C7]' : 'text-slate-500 hover:text-slate-800'
                }`}
              >
                <Icon className={`w-5 h-5 ${active ? 'stroke-[2.3]' : 'stroke-[1.8]'}`} />
                <span className={`text-[11px] leading-tight ${active ? 'font-bold' : 'font-medium'}`}>
                  {label}
                </span>
              </button>
            );
          })}
        </div>
      </nav>
    </div>
  );
};
