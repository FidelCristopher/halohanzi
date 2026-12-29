import React from 'react';
import { BookOpen, Dumbbell, GraduationCap, MessageCircleMore, User } from 'lucide-react';

export type NavTab = 'belajar' | 'latihan' | 'cerita' | 'imersi' | 'saya';

interface AppShellProps {
  activeTab: NavTab;
  onSelectTab: (tab: NavTab) => void;
  /** Full-bleed layout for the ocean island map in Belajar tab */
  fullBleed?: boolean;
  children: React.ReactNode;
}

const NAV_ITEMS: { id: NavTab; label: string; icon: React.ComponentType<{ className?: string }> }[] = [
  { id: 'belajar', label: 'Belajar', icon: GraduationCap },
  { id: 'latihan', label: 'Latihan', icon: Dumbbell },
  { id: 'cerita', label: 'Cerita', icon: BookOpen },
  { id: 'imersi', label: 'Imersi', icon: MessageCircleMore },
  { id: 'saya', label: 'Saya', icon: User },
];

export const AppShell: React.FC<AppShellProps> = ({
  activeTab,
  onSelectTab,
  fullBleed = false,
  children,
}) => {
  return (
    <div className="min-h-screen flex flex-col bg-[#F8FBF5] text-[#142812] overflow-x-hidden">
      {/* Main Content Area — 100% Full-Width without Left Sidebar */}
      <main
        className={`flex-1 min-w-0 pb-28 ${
          fullBleed ? 'w-full' : 'max-w-5xl w-full mx-auto px-4 sm:px-6 lg:px-8 pt-3.5 pb-28'
        }`}
      >
        {children}
      </main>

      {/* HaloHanziNavBar — Exact 1-to-1 APK Floating White Pill (grid-cols-5, zero overflow at 412px) */}
      <nav
        aria-label="Navigasi Bawah"
        className="fixed bottom-3 left-3 right-3 z-40 pointer-events-none"
      >
        <div
          className="pointer-events-auto max-w-[400px] w-full mx-auto bg-white/95 backdrop-blur-md border border-[#CCE7F5] rounded-[28px] px-2 py-1.5 h-[72px] grid grid-cols-5 items-center"
          style={{
            boxShadow: '0 8px 24px rgba(12, 74, 110, 0.14), 0 2px 6px rgba(12, 74, 110, 0.06)',
          }}
        >
          {NAV_ITEMS.map(({ id, label, icon: Icon }) => {
            const active = activeTab === id;
            return (
              <button
                key={id}
                type="button"
                onClick={() => onSelectTab(id)}
                className="min-w-0 h-full flex flex-col items-center justify-center rounded-[22px] transition-all select-none"
              >
                {/* Icon pill: 46x30px rounded-[15px] with OceanSkyTop -> OceanSoftBg gradient */}
                <div
                  className={`w-[46px] h-[30px] rounded-[15px] flex items-center justify-center transition-all duration-200 ${
                    active
                      ? 'border border-[#7DD3FC]/80'
                      : 'border border-transparent'
                  }`}
                  style={
                    active
                      ? {
                          background:
                            'linear-gradient(180deg, rgba(186,230,253,0.72) 0%, rgba(224,242,254,0.92) 100%)',
                        }
                      : undefined
                  }
                >
                  <Icon
                    className={`w-[22px] h-[22px] transition-transform duration-200 ${
                      active
                        ? 'text-[#0C4A6E] scale-[1.1] stroke-[2.3]'
                        : 'text-[#64748B] scale-100 stroke-[1.8]'
                    }`}
                  />
                </div>
                <span
                  className={`mt-[3px] text-[11px] leading-tight tracking-[0.2px] truncate max-w-full transition-colors duration-200 ${
                    active ? 'font-bold text-[#0C4A6E]' : 'font-medium text-[#64748B]'
                  }`}
                >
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
