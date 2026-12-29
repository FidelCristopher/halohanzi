import React from 'react';
import { BookOpen, Compass, Dumbbell, Headphones, User } from 'lucide-react';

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
    <div className="min-h-screen flex flex-col bg-[#FFFDF8] text-slate-900">
      {/* Main Content Area — 100% Full-Width without Left Sidebar */}
      <main
        className={`flex-1 min-w-0 pb-28 ${
          fullBleed ? 'w-full' : 'max-w-6xl w-full mx-auto px-4 sm:px-6 lg:px-8 py-5 md:py-8'
        }`}
      >
        {children}
      </main>

      {/* Floating Rounded Pill Bottom Navigation — All Screen Sizes (HP, Tablet, Laptop) */}
      <nav
        aria-label="Navigasi Bawah"
        className="fixed bottom-0 inset-x-0 z-40 px-3 pb-safe pt-2 pointer-events-none"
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
