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

  const dailyXpProgress = Math.min(
    100,
    Math.round(
      (((stats.xp % stats.dailyGoalXp === 0 && stats.xp > 0
        ? stats.dailyGoalXp
        : stats.xp % stats.dailyGoalXp) /
        stats.dailyGoalXp) *
        100)
    )
  );
  const dailyXpCurrent = stats.xp >= stats.dailyGoalXp ? stats.dailyGoalXp : stats.xp;
  const chapterPartsTarget = 10;
  const chapterCompletedInCurrent = stats.completedPartsCount % chapterPartsTarget;
  const chapterPct = Math.min(100, Math.round((chapterCompletedInCurrent / chapterPartsTarget) * 100));

  return (
    <div className="min-h-screen flex bg-[#FFFFFF] text-[#2E140B] overflow-x-hidden">
      {/* LEFT FIXED SIDEBAR (Desktop md+, 248px) — HaloHanzi APK Visual Language */}
      <aside
        aria-label="Navigasi Utama"
        className="hidden md:flex md:flex-col md:w-[248px] md:shrink-0 md:fixed md:inset-y-0 md:left-0 z-30 bg-[#FFFDF6] border-r border-[#F0E4D7] px-4 py-6"
      >
        {/* HaloHanzi Brand Logo */}
        <button
          type="button"
          onClick={() => onSelectTab('belajar')}
          className="flex items-center gap-3 px-2.5 mb-7 text-left group"
        >
          <div className="w-11 h-11 rounded-[16px] bg-gradient-to-br from-[#FF7A1A] to-[#F25444] flex items-center justify-center shadow-[0_4px_0_#E06008] shrink-0 overflow-hidden">
            <img
              src="/images/mascot_red_panda.png"
              alt="HaloHanzi"
              className="w-9 h-9 object-contain"
              onError={(e) => {
                (e.currentTarget as HTMLImageElement).style.display = 'none';
              }}
            />
          </div>
          <div>
            <span className="block text-[22px] font-extrabold tracking-tight text-[#FF7A1A] leading-none">
              HaloHanzi
            </span>
            <span className="block text-[11px] font-bold text-[#8C7365] mt-1">
              Mandarin HSK 1–6
            </span>
          </div>
        </button>

        {/* Navigation Pills — Warm HaloHanzi Surface & 3D Depth */}
        <nav className="flex-1 space-y-2">
          {NAV_ITEMS.map(({ id, label, icon: Icon }) => {
            const active = activeTab === id;
            return (
              <button
                key={id}
                type="button"
                onClick={() => onSelectTab(id)}
                className={`w-full flex items-center gap-3.5 px-4 py-3 rounded-[18px] text-[15px] transition-all select-none ${
                  active
                    ? 'bg-[#FFF4E6] border-[1.5px] border-[#FF7A1A] text-[#FF7A1A] font-extrabold shadow-[0_3px_0_#FFEBD6]'
                    : 'border-[1.5px] border-transparent text-[#6B5B50] hover:bg-[#FFF4E6]/60 hover:text-[#2E140B] font-bold'
                }`}
              >
                <div
                  className={`w-9 h-9 rounded-[12px] flex items-center justify-center shrink-0 transition-colors ${
                    active ? 'bg-[#FF7A1A] text-white shadow-[0_2px_0_#E06008]' : 'bg-[#F7F1E8] text-[#8C7365]'
                  }`}
                >
                  <Icon className="w-5 h-5 stroke-[2.2]" />
                </div>
                <span>{label}</span>
              </button>
            );
          })}
        </nav>

        {/* Bottom subtle footer */}
        <div className="mt-auto pt-4 border-t border-[#F0E4D7] px-2.5">
          <p className="text-[11px] font-bold text-[#9E8B7E] uppercase tracking-wider">
            HaloHanzi · Versi Web
          </p>
        </div>
      </aside>

      {/* CENTER + RIGHT WRAPPER (offset by 248px on md+) */}
      <div className="flex-1 min-w-0 flex justify-center md:pl-[248px]">
        <div className="w-full max-w-[1040px] flex items-start justify-center gap-8 px-0 md:px-6 lg:px-8">
          {/* CENTER COLUMN */}
          <main
            className={`flex-1 min-w-0 pb-28 md:pb-12 ${
              fullBleed
                ? 'w-full max-w-[540px] mx-auto'
                : 'w-full max-w-[680px] mx-auto px-4 md:px-0 pt-4'
            }`}
          >
            {children}
          </main>

          {/* RIGHT SIDEBAR (320px, visible on lg+) — HaloHanzi APK Warm Surface & Cards */}
          <aside
            aria-label="Statistik & Target Harian"
            className="hidden lg:flex lg:flex-col lg:w-[320px] lg:shrink-0 sticky top-0 pt-5 pb-10 space-y-4"
          >
            {/* Top Stats Bar matching CleanCompactTopBar pills */}
            <div className="flex items-center justify-between gap-2 px-3 py-2.5 bg-[#FFFDF6] border border-[#F0E4D7] rounded-[22px] shadow-[0_2px_8px_rgba(46,20,11,0.04)]">
              <div
                className="inline-flex items-center gap-1.5 px-2.5 py-1 rounded-[14px] bg-white border border-[#F0E4D7] text-[#FF7A1A] font-extrabold text-[13px]"
                title="Level HSK Aktif"
              >
                <span className="text-sm leading-none">🇨🇳</span>
                <span>HSK {stats.hskLevel}</span>
              </div>

              <div className="inline-flex items-center gap-1 font-extrabold text-[13.5px] text-[#2E140B]" title="Streak Harian">
                <Flame className="w-4 h-4 fill-[#FF7A1A] text-[#FF7A1A]" />
                <span>{stats.streak}</span>
              </div>

              <div className="inline-flex items-center gap-1 font-extrabold text-[13.5px] text-[#2E140B]" title="Total XP">
                <Star className="w-4 h-4 fill-[#FFC933] text-[#FFC933]" />
                <span>{stats.xp + 120}</span>
              </div>

              <div className="inline-flex items-center gap-1 font-extrabold text-[13.5px] text-[#F25444]" title="Nyawa">
                <Heart className="w-4 h-4 fill-[#F25444] text-[#F25444]" />
                <span>{stats.hearts}</span>
              </div>
            </div>

            {/* Card 1: Progres Bab */}
            <div className="bg-[#FFFDF6] border border-[#F0E4D7] rounded-[24px] p-4 shadow-[0_3px_10px_rgba(46,20,11,0.04)] space-y-3">
              <div className="flex items-center justify-between">
                <div className="flex items-center gap-2.5">
                  <div className="w-9 h-9 rounded-[14px] bg-[#FFEBD6] flex items-center justify-center">
                    <Trophy className="w-4 h-4 text-[#FF7A1A]" />
                  </div>
                  <h3 className="text-[15px] font-extrabold text-[#2E140B]">Progres Bab</h3>
                </div>
                <span className="px-2.5 py-1 rounded-[10px] bg-[#FFEBD6] text-[12px] font-extrabold text-[#FF7A1A]">
                  {chapterCompletedInCurrent}/{chapterPartsTarget}
                </span>
              </div>

              <div className="h-3 w-full bg-[#F0E4D7]/70 rounded-full overflow-hidden">
                <div
                  className="h-full bg-gradient-to-r from-[#FF7A1A] to-[#F25444] rounded-full transition-all duration-500"
                  style={{ width: `${Math.max(chapterPct, chapterCompletedInCurrent > 0 ? 10 : 0)}%` }}
                />
              </div>

              <p className="text-[12.5px] text-[#6B5B50] leading-relaxed">
                Total <span className="font-extrabold text-[#2E140B]">{stats.completedPartsCount} bagian</span> selesai. Terus lanjutkan perjalanan belajarmu!
              </p>
            </div>

            {/* Card 2: Target Harian */}
            <div className="bg-[#FFFDF6] border border-[#F0E4D7] rounded-[24px] p-4 shadow-[0_3px_10px_rgba(46,20,11,0.04)] space-y-3">
              <div className="flex items-center justify-between">
                <div className="flex items-center gap-2.5">
                  <div className="w-9 h-9 rounded-[14px] bg-[#FFEFB5] flex items-center justify-center">
                    <Target className="w-4 h-4 text-[#E06008]" />
                  </div>
                  <h3 className="text-[15px] font-extrabold text-[#2E140B]">Target Harian</h3>
                </div>
                <span className="text-xs font-extrabold text-[#6B5B50]">
                  {dailyXpCurrent}/{stats.dailyGoalXp} XP
                </span>
              </div>

              <div className="h-3 w-full bg-[#F0E4D7]/70 rounded-full overflow-hidden">
                <div
                  className="h-full bg-gradient-to-r from-[#FFC933] to-[#FF7A1A] rounded-full transition-all duration-500"
                  style={{ width: `${Math.max(dailyXpProgress, dailyXpCurrent > 0 ? 10 : 0)}%` }}
                />
              </div>

              <p className="text-[12.5px] text-[#6B5B50] leading-relaxed">
                {dailyXpCurrent >= stats.dailyGoalXp
                  ? 'Target harian tercapai! Mantap sekali.'
                  : `Kumpulkan ${Math.max(0, stats.dailyGoalXp - dailyXpCurrent)} XP lagi untuk mencapai target hari ini.`}
              </p>
            </div>
          </aside>
        </div>
      </div>

      {/* MOBILE BOTTOM NAVBAR (< 768px) — Warm HaloHanzi Floating Pill */}
      <nav
        aria-label="Navigasi Bawah"
        className="md:hidden fixed bottom-3 inset-x-3 z-40 pointer-events-none"
      >
        <div
          className="pointer-events-auto max-w-[420px] w-full mx-auto bg-white/95 backdrop-blur-md border border-[#F0E4D7] rounded-[28px] px-2 py-1.5 h-[72px] grid grid-cols-5 items-center"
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
                      ? 'bg-[#FFF4E6] border border-[#FF7A1A]/50'
                      : 'border border-transparent'
                  }`}
                >
                  <Icon
                    className={`w-[22px] h-[22px] transition-transform duration-200 ${
                      active
                        ? 'text-[#FF7A1A] scale-[1.08] stroke-[2.3]'
                        : 'text-[#8C7365] scale-100 stroke-[1.8]'
                    }`}
                  />
                </div>
                <span
                  className={`mt-[3px] text-[11px] leading-tight tracking-[0.2px] truncate max-w-full transition-colors duration-200 ${
                    active ? 'font-extrabold text-[#FF7A1A]' : 'font-semibold text-[#8C7365]'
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
