import React, { useEffect, useState } from 'react';
import {
  BookOpen,
  Dumbbell,
  Flame,
  GraduationCap,
  Heart,
  MessageCircleMore,
  Star,
  Target,
  Trophy,
  User,
} from 'lucide-react';

export type NavTab = 'belajar' | 'latihan' | 'cerita' | 'imersi' | 'saya';

export interface AppShellStats {
  hskLevel: number;
  streak: number;
  xp: number;
  hearts: number;
  completedPartsCount: number;
  dailyGoalXp: number;
}

interface AppShellProps {
  activeTab: NavTab;
  onSelectTab: (tab: NavTab) => void;
  /** Center column layout mode */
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

const COMPLETED_KEY = 'halohanzi_completed_parts';
const XP_KEY = 'halohanzi_total_xp';
const HSK_KEY = 'halohanzi_hsk_level';

function readStatsFromStorage(): AppShellStats {
  try {
    const rawParts = localStorage.getItem(COMPLETED_KEY);
    const partsArr: string[] = rawParts ? JSON.parse(rawParts) : [];
    const xp = parseInt(localStorage.getItem(XP_KEY) || '0', 10) || 0;
    const hskLevel = parseInt(localStorage.getItem(HSK_KEY) || '1', 10) || 1;
    return {
      hskLevel,
      streak: 1,
      xp,
      hearts: 5,
      completedPartsCount: partsArr.length,
      dailyGoalXp: 50,
    };
  } catch {
    return {
      hskLevel: 1,
      streak: 1,
      xp: 0,
      hearts: 5,
      completedPartsCount: 0,
      dailyGoalXp: 50,
    };
  }
}

export const AppShell: React.FC<AppShellProps> = ({
  activeTab,
  onSelectTab,
  fullBleed = false,
  children,
}) => {
  const [stats, setStats] = useState<AppShellStats>(() => readStatsFromStorage());

  useEffect(() => {
    const refresh = () => setStats(readStatsFromStorage());
    window.addEventListener('storage', refresh);
    window.addEventListener('halohanzi:stats-updated', refresh);
    return () => {
      window.removeEventListener('storage', refresh);
      window.removeEventListener('halohanzi:stats-updated', refresh);
    };
  }, []);

  const dailyXpProgress = Math.min(100, Math.round(((stats.xp % stats.dailyGoalXp === 0 && stats.xp > 0 ? stats.dailyGoalXp : stats.xp % stats.dailyGoalXp) / stats.dailyGoalXp) * 100));
  const dailyXpCurrent = stats.xp >= stats.dailyGoalXp ? stats.dailyGoalXp : stats.xp;
  const chapterPartsTarget = 10;
  const chapterCompletedInCurrent = stats.completedPartsCount % chapterPartsTarget;
  const chapterPct = Math.min(100, Math.round((chapterCompletedInCurrent / chapterPartsTarget) * 100));

  return (
    <div className="min-h-screen flex bg-[#FFFDF6] text-[#2E140B] overflow-x-hidden">
      {/* LEFT FIXED SIDEBAR (Desktop md/lg+, ~248px) — Duolingo Web Style */}
      <aside
        aria-label="Navigasi Utama"
        className="hidden md:flex md:flex-col md:w-[248px] md:shrink-0 md:fixed md:inset-y-0 md:left-0 z-30 bg-white border-r-2 border-[#E5E7EB] px-4 py-6"
      >
        {/* HaloHanzi Brand Logo */}
        <button
          type="button"
          onClick={() => onSelectTab('belajar')}
          className="flex items-center gap-2.5 px-3 mb-7 text-left group"
        >
          <div className="w-10 h-10 rounded-2xl bg-[#FF7A1A] flex items-center justify-center shadow-[0_3px_0_#E06008] shrink-0 overflow-hidden">
            <img
              src="/images/mascot_red_panda.png"
              alt="HaloHanzi"
              className="w-9 h-9 object-contain"
              onError={(e) => {
                (e.currentTarget as HTMLImageElement).style.display = 'none';
              }}
            />
          </div>
          <span className="text-[24px] font-black tracking-tight text-[#FF7A1A] leading-none">
            HaloHanzi
          </span>
        </button>

        {/* Navigation Pills */}
        <nav className="flex-1 space-y-1.5">
          {NAV_ITEMS.map(({ id, label, icon: Icon }) => {
            const active = activeTab === id;
            return (
              <button
                key={id}
                type="button"
                onClick={() => onSelectTab(id)}
                className={`w-full flex items-center gap-3.5 px-4 py-3 rounded-2xl text-[15px] tracking-wide uppercase transition-all select-none ${
                  active
                    ? 'bg-[#FFF4E6] border-2 border-[#FF7A1A] text-[#E06008] font-extrabold shadow-[0_2px_0_rgba(255,122,26,0.18)]'
                    : 'border-2 border-transparent text-[#4B5563] hover:bg-[#F3F4F6] hover:text-[#2E140B] font-bold'
                }`}
              >
                <Icon
                  className={`w-6 h-6 shrink-0 ${
                    active ? 'text-[#FF7A1A] stroke-[2.4]' : 'text-[#6B7280] stroke-[2]'
                  }`}
                />
                <span>{label}</span>
              </button>
            );
          })}
        </nav>

        {/* Bottom subtle footer */}
        <div className="mt-auto pt-4 border-t border-[#F3F4F6] px-3">
          <p className="text-[11px] font-bold text-[#9CA3AF] uppercase tracking-wider">
            HaloHanzi Web · HSK 1–6
          </p>
        </div>
      </aside>

      {/* CENTER + RIGHT WRAPPER (offset by 248px on md+) */}
      <div className="flex-1 min-w-0 flex justify-center md:pl-[248px]">
        <div className="w-full max-w-[1060px] flex items-start justify-center gap-8 px-0 md:px-6 lg:px-8">
          {/* CENTER COLUMN */}
          <main
            className={`flex-1 min-w-0 pb-28 md:pb-12 ${
              fullBleed
                ? 'w-full max-w-[640px] mx-auto'
                : 'w-full max-w-[680px] mx-auto px-4 md:px-0 pt-4'
            }`}
          >
            {children}
          </main>

          {/* RIGHT SIDEBAR (~320px, visible on lg+/xl+) — Duolingo Web Style */}
          <aside
            aria-label="Statistik & Target Harian"
            className="hidden lg:flex lg:flex-col lg:w-[320px] lg:shrink-0 sticky top-0 pt-5 pb-10 space-y-4"
          >
            {/* Top Stats Bar: HSK Level, Streak, XP, Hearts */}
            <div className="flex items-center justify-between gap-2 px-3 py-2.5 bg-white border border-[#E5E7EB] rounded-2xl">
              <div
                className="inline-flex items-center gap-1.5 px-2.5 py-1 rounded-xl bg-[#FFF3E8] text-[#D95B00] font-extrabold text-[13px]"
                title="Level HSK Aktif"
              >
                <span className="text-base leading-none">🇨🇳</span>
                <span>HSK {stats.hskLevel}</span>
              </div>

              <div className="inline-flex items-center gap-1 font-extrabold text-[13.5px] text-[#FF7A1A]" title="Streak Harian">
                <Flame className="w-4 h-4 fill-[#FF7A1A] text-[#FF7A1A]" />
                <span>{stats.streak}</span>
              </div>

              <div className="inline-flex items-center gap-1 font-extrabold text-[13.5px] text-[#D97706]" title="Total XP">
                <Star className="w-4 h-4 fill-[#FFB800] text-[#FFB800]" />
                <span>{stats.xp}</span>
              </div>

              <div className="inline-flex items-center gap-1 font-extrabold text-[13.5px] text-[#EF4444]" title="Nyawa">
                <Heart className="w-4 h-4 fill-[#EF4444] text-[#EF4444]" />
                <span>{stats.hearts}</span>
              </div>
            </div>

            {/* Card 1: Progres Bab */}
            <div className="bg-white border border-[#E5E7EB] rounded-2xl p-4 space-y-3">
              <div className="flex items-center justify-between">
                <div className="flex items-center gap-2">
                  <div className="w-8 h-8 rounded-xl bg-[#FFF3E8] flex items-center justify-center">
                    <Trophy className="w-4 h-4 text-[#FF7A1A]" />
                  </div>
                  <h3 className="text-[15px] font-extrabold text-[#2E140B]">Progres Bab</h3>
                </div>
                <span className="text-xs font-extrabold text-[#FF7A1A]">
                  {chapterCompletedInCurrent}/{chapterPartsTarget} Bagian
                </span>
              </div>

              <div className="h-3 w-full bg-[#F3F4F6] rounded-full overflow-hidden">
                <div
                  className="h-full bg-[#FF7A1A] rounded-full transition-all duration-500"
                  style={{ width: `${Math.max(chapterPct, chapterCompletedInCurrent > 0 ? 10 : 0)}%` }}
                />
              </div>

              <p className="text-[12.5px] text-[#6B7280] leading-relaxed">
                Total <span className="font-bold text-[#2E140B]">{stats.completedPartsCount} bagian</span> telah diselesaikan. Teruskan langkahmu!
              </p>
            </div>

            {/* Card 2: Target Harian */}
            <div className="bg-white border border-[#E5E7EB] rounded-2xl p-4 space-y-3">
              <div className="flex items-center justify-between">
                <div className="flex items-center gap-2">
                  <div className="w-8 h-8 rounded-xl bg-[#FFF3E8] flex items-center justify-center">
                    <Target className="w-4 h-4 text-[#FF7A1A]" />
                  </div>
                  <h3 className="text-[15px] font-extrabold text-[#2E140B]">Target Harian</h3>
                </div>
                <span className="text-xs font-extrabold text-[#6B7280]">
                  {dailyXpCurrent}/{stats.dailyGoalXp} XP
                </span>
              </div>

              <div className="h-3 w-full bg-[#F3F4F6] rounded-full overflow-hidden">
                <div
                  className="h-full bg-gradient-to-r from-[#FF7A1A] to-[#FFB800] rounded-full transition-all duration-500"
                  style={{ width: `${Math.max(dailyXpProgress, dailyXpCurrent > 0 ? 10 : 0)}%` }}
                />
              </div>

              <p className="text-[12.5px] text-[#6B7280] leading-relaxed">
                {dailyXpCurrent >= stats.dailyGoalXp
                  ? 'Target harian tercapai! Mantap sekali.'
                  : `Kumpulkan ${Math.max(0, stats.dailyGoalXp - dailyXpCurrent)} XP lagi untuk menyelesaikan target hari ini.`}
              </p>
            </div>
          </aside>
        </div>
      </div>

      {/* MOBILE BOTTOM NAVBAR (< 768px) */}
      <nav
        aria-label="Navigasi Bawah"
        className="md:hidden fixed bottom-3 inset-x-3 z-40 pointer-events-none"
      >
        <div
          className="pointer-events-auto max-w-[420px] w-full mx-auto bg-white/95 backdrop-blur-md border border-[#E5E7EB] rounded-[28px] px-2 py-1.5 h-[72px] grid grid-cols-5 items-center"
          style={{
            boxShadow: '0 8px 24px rgba(46, 20, 11, 0.12), 0 2px 6px rgba(46, 20, 11, 0.06)',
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
                <div
                  className={`w-[46px] h-[30px] rounded-[15px] flex items-center justify-center transition-all duration-200 ${
                    active
                      ? 'bg-[#FFF3E8] border border-[#FF7A1A]/50'
                      : 'border border-transparent'
                  }`}
                >
                  <Icon
                    className={`w-[22px] h-[22px] transition-transform duration-200 ${
                      active
                        ? 'text-[#FF7A1A] scale-[1.08] stroke-[2.3]'
                        : 'text-[#6B7280] scale-100 stroke-[1.8]'
                    }`}
                  />
                </div>
                <span
                  className={`mt-[3px] text-[11px] leading-tight tracking-[0.2px] truncate max-w-full transition-colors duration-200 ${
                    active ? 'font-bold text-[#D95B00]' : 'font-medium text-[#6B7280]'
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
