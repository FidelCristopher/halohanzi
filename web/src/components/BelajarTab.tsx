import React, { useEffect, useMemo, useState } from 'react';
import { ArrowUp, BookOpen, Check, ChevronDown, Flame, Star } from 'lucide-react';
import { IslandWorldMap, type UnitIndexItem } from './IslandWorldMap';
import { LessonExerciseView, type WebExercise } from './LessonExerciseView';

const HSK_META: Record<number, { label: string; sub: string }> = {
  1: { label: 'HSK 1: Pemula', sub: '16 Bab · 300 Kosakata' },
  2: { label: 'HSK 2: Dasar', sub: '14 Bab · 200 Kosakata' },
  3: { label: 'HSK 3: Menengah', sub: '25 Bab · 500 Kosakata' },
  4: { label: 'HSK 4: Menengah Atas', sub: '50 Bab · 1000 Kosakata' },
  5: { label: 'HSK 5: Lanjutan', sub: '80 Bab · 1600 Kosakata' },
  6: { label: 'HSK 6: Mahir', sub: '90 Bab · 1800 Kosakata' },
};

interface LoadedLesson {
  id: string;
  title: string;
  parts: { partId: string; exercises: WebExercise[] }[];
}

interface LoadedUnit {
  unitNumber: number;
  title: string;
  lessons: LoadedLesson[];
}

const COMPLETED_KEY = 'halohanzi_completed_parts';
const XP_KEY = 'halohanzi_total_xp';
const HSK_KEY = 'halohanzi_hsk_level';

function loadCompletedParts(): Set<string> {
  try {
    const raw = localStorage.getItem(COMPLETED_KEY);
    return raw ? new Set(JSON.parse(raw)) : new Set();
  } catch {
    return new Set();
  }
}

function loadXp(): number {
  try {
    return parseInt(localStorage.getItem(XP_KEY) || '0', 10) || 0;
  } catch {
    return 0;
  }
}

function loadHskLevel(): number {
  try {
    const v = parseInt(localStorage.getItem(HSK_KEY) || '1', 10);
    return v >= 1 && v <= 6 ? v : 1;
  } catch {
    return 1;
  }
}

export const BelajarTab: React.FC = () => {
  const [index, setIndex] = useState<UnitIndexItem[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [hskLevel, setHskLevel] = useState<number>(() => loadHskLevel());
  const [dropdownOpen, setDropdownOpen] = useState(false);

  const [completedParts, setCompletedParts] = useState<Set<string>>(() => loadCompletedParts());
  const [totalXp, setTotalXp] = useState<number>(() => loadXp());
  const [showScrollTop, setShowScrollTop] = useState(false);

  useEffect(() => {
    const onScroll = () => setShowScrollTop(window.scrollY > 360);
    window.addEventListener('scroll', onScroll, { passive: true });
    return () => window.removeEventListener('scroll', onScroll);
  }, []);

  const [activeSession, setActiveSession] = useState<{
    unitNumber: number;
    stageId: string;
    stageTitle: string;
    partId: string;
    partLabel: string;
    exercises: WebExercise[];
  } | null>(null);

  useEffect(() => {
    let cancelled = false;
    fetch('/data/curriculum_index.json')
      .then((r) => {
        if (!r.ok) throw new Error(`HTTP ${r.status}`);
        return r.json();
      })
      .then((data: UnitIndexItem[]) => {
        if (!cancelled) {
          setIndex(data);
          setLoading(false);
        }
      })
      .catch((err) => {
        if (!cancelled) {
          setError(`Gagal memuat kurikulum: ${err.message}`);
          setLoading(false);
        }
      });
    return () => {
      cancelled = true;
    };
  }, []);

  const filteredUnits = useMemo(
    () => index.filter((u) => u.hskLevel === hskLevel),
    [index, hskLevel]
  );

  // Determine the currently active unit (first unit with any incomplete part)
  const activeUnit = useMemo(() => {
    for (const u of filteredUnits) {
      for (const s of u.stages) {
        for (const pid of s.partIds) {
          if (!completedParts.has(`${u.unitNumber}:${s.stageId}:${pid}`)) {
            return u;
          }
        }
      }
    }
    return filteredUnits[0] || null;
  }, [filteredUnits, completedParts]);

  const handleSelectHsk = (lvl: number) => {
    setHskLevel(lvl);
    setDropdownOpen(false);
    try {
      localStorage.setItem(HSK_KEY, String(lvl));
      window.dispatchEvent(new Event('halohanzi:stats-updated'));
    } catch {
      // ignore
    }
    window.scrollTo({ top: 0, behavior: 'smooth' });
  };

  const handleStartPart = async (unitNumber: number, stageId: string, partId: string) => {
    try {
      const res = await fetch(`/data/curriculum/bab_${unitNumber}.json`);
      if (!res.ok) throw new Error(`HTTP ${res.status}`);
      const unit: LoadedUnit = await res.json();
      const lesson = unit.lessons.find((l) => l.id === stageId) || unit.lessons[0];
      if (!lesson) return;
      const partIdx = Math.max(
        0,
        lesson.parts.findIndex((p) => p.partId === partId)
      );
      const part = lesson.parts[partIdx] || lesson.parts[0];
      if (!part || !part.exercises.length) return;

      setActiveSession({
        unitNumber,
        stageId: lesson.id,
        stageTitle: lesson.title,
        partId: part.partId,
        partLabel: `Bagian ${partIdx + 1}/${lesson.parts.length}`,
        exercises: part.exercises,
      });
    } catch (e) {
      console.error('Failed to load chapter:', e);
    }
  };

  const handleCompleteSession = (xpEarned: number) => {
    if (activeSession) {
      const key = `${activeSession.unitNumber}:${activeSession.stageId}:${activeSession.partId}`;
      const nextSet = new Set(completedParts);
      nextSet.add(key);
      setCompletedParts(nextSet);
      const nextXp = totalXp + xpEarned;
      setTotalXp(nextXp);
      try {
        localStorage.setItem(COMPLETED_KEY, JSON.stringify(Array.from(nextSet)));
        localStorage.setItem(XP_KEY, String(nextXp));
        window.dispatchEvent(new Event('halohanzi:stats-updated'));
      } catch {
        // ignore storage quota errors
      }
    }
    setActiveSession(null);
  };

  return (
    <div className="relative min-h-screen w-full max-w-full">
      {/* Mobile-only top compact stats bar (hidden on lg+ where Right Sidebar shows stats) */}
      <div className="lg:hidden flex items-center justify-between px-4 pt-3 pb-2 bg-[#FAFBF7]">
        <span className="text-lg font-black tracking-tight text-[#FF7A1A]">HaloHanzi</span>
        <div className="inline-flex items-center gap-3 px-3 py-1 rounded-full bg-white border border-[#E5E7EB] text-[#2E140B] font-extrabold text-[13px]">
          <span className="inline-flex items-center gap-1">
            <Flame className="w-4 h-4 text-[#FF7A1A] fill-[#FF7A1A]" />
            <span>1</span>
          </span>
          <span className="inline-flex items-center gap-1">
            <Star className="w-4 h-4 text-[#FFB800] fill-[#FFB800]" />
            <span>{totalXp}</span>
          </span>
        </div>
      </div>

      {/* Sticky Compact Chapter Banner — HaloHanzi Orange #FF7A1A (100% parity with HomeScreen.kt) */}
      <div className="sticky top-0 z-30 pt-3 md:pt-5 pb-2 px-3 md:px-0 bg-[#FAFBF7]/95 backdrop-blur-sm">
        <div className="relative rounded-2xl bg-[#FF7A1A] text-white px-4 sm:px-5 py-3.5 shadow-[0_4px_0_#D95B00] flex items-center justify-between gap-3">
          <div className="min-w-0 flex-1">
            <div className="flex items-center gap-2">
              {/* HSK Level Dropdown Trigger */}
              <div className="relative">
                <button
                  type="button"
                  onClick={() => setDropdownOpen((o) => !o)}
                  className="inline-flex items-center gap-1 px-2.5 py-0.5 rounded-lg bg-white/20 hover:bg-white/30 text-white font-extrabold text-[11.5px] uppercase tracking-wider transition-colors"
                >
                  <span>HSK {hskLevel}</span>
                  <ChevronDown
                    className={`w-3.5 h-3.5 transition-transform ${dropdownOpen ? 'rotate-180' : ''}`}
                  />
                </button>

                {dropdownOpen && (
                  <div className="absolute left-0 mt-2 w-60 rounded-2xl bg-white shadow-xl border border-[#E5E7EB] py-1.5 z-50 text-[#2E140B]">
                    <p className="px-4 py-2 text-[10.5px] font-bold tracking-wider uppercase text-[#6B7280] border-b border-[#F3F4F6]">
                      PILIH TINGKAT HSK
                    </p>
                    <div className="p-1.5 space-y-0.5">
                      {[1, 2, 3, 4, 5, 6].map((lvl) => {
                        const isSelected = hskLevel === lvl;
                        const info = HSK_META[lvl];
                        return (
                          <button
                            key={lvl}
                            type="button"
                            onClick={() => handleSelectHsk(lvl)}
                            className={`w-full text-left px-2.5 py-2 rounded-xl flex items-center gap-2 transition-colors ${
                              isSelected ? 'bg-[#FFF3E8]' : 'hover:bg-[#F3F4F6]'
                            }`}
                          >
                            <span className="w-4 flex items-center justify-center shrink-0">
                              {isSelected && <Check className="w-4 h-4 text-[#FF7A1A] stroke-[3]" />}
                            </span>
                            <div>
                              <div
                                className={`text-[13px] leading-tight ${
                                  isSelected ? 'font-extrabold text-[#D95B00]' : 'font-semibold text-[#2E140B]'
                                }`}
                              >
                                {info.label}
                              </div>
                              <div className="text-[11px] text-[#6B7280]">{info.sub}</div>
                            </div>
                          </button>
                        );
                      })}
                    </div>
                  </div>
                )}
              </div>

              {activeUnit && (
                <span className="text-[11.5px] font-extrabold uppercase tracking-wider text-white/85">
                  · BAB {activeUnit.unitNumber}
                </span>
              )}
            </div>

            <h2 className="mt-1 text-[17px] sm:text-[18px] font-extrabold leading-snug truncate">
              {activeUnit ? activeUnit.title : HSK_META[hskLevel].label}
            </h2>
          </div>

          <div className="shrink-0 flex items-center gap-2">
            <div className="hidden sm:flex items-center gap-1.5 px-3 py-1.5 rounded-xl bg-white/15 border border-white/25 text-xs font-extrabold">
              <BookOpen className="w-4 h-4" />
              <span>Panduan</span>
            </div>
          </div>
        </div>
      </div>

      {showScrollTop && (
        <button
          type="button"
          onClick={() => window.scrollTo({ top: 0, behavior: 'smooth' })}
          aria-label="Scroll ke Atas"
          className="fixed right-5 bottom-24 md:bottom-8 z-30 w-11 h-11 rounded-full bg-[#FF7A1A] hover:bg-[#D95B00] text-white shadow-lg flex items-center justify-center transition-transform active:scale-95"
        >
          <ArrowUp className="w-5 h-5" />
        </button>
      )}

      {loading && (
        <div className="min-h-[60vh] flex items-center justify-center">
          <p className="text-sm font-bold text-[#6B7280]">Memuat kurikulum HaloHanzi...</p>
        </div>
      )}

      {error && (
        <div className="min-h-[60vh] flex items-center justify-center p-6">
          <div className="bg-rose-50 border border-rose-200 text-rose-800 rounded-2xl p-6 text-center max-w-md">
            <p className="font-bold">{error}</p>
            <p className="text-xs mt-1">
              Pastikan <code>python3 tools/export_web_data.py</code> sudah dijalankan.
            </p>
          </div>
        </div>
      )}

      {!loading && !error && (
        <IslandWorldMap
          hskLevel={hskLevel}
          units={filteredUnits}
          completedParts={completedParts}
          onStartPart={handleStartPart}
        />
      )}

      {activeSession && (
        <LessonExerciseView
          unitNumber={activeSession.unitNumber}
          stageTitle={activeSession.stageTitle}
          partLabel={activeSession.partLabel}
          exercises={activeSession.exercises}
          onClose={() => setActiveSession(null)}
          onComplete={handleCompleteSession}
        />
      )}
    </div>
  );
};
