import React, { useEffect, useMemo, useState } from 'react';
import { ArrowUp, Check, ChevronDown, Flame, Star } from 'lucide-react';
import { IslandWorldMap, type UnitIndexItem } from './IslandWorldMap';
import { LessonExerciseView, type WebExercise } from './LessonExerciseView';

const HSK_META: Record<number, { label: string; sub: string }> = {
  1: { label: 'HSK 1: Pemula', sub: '16 Bab - 300 Kosakata' },
  2: { label: 'HSK 2: Dasar', sub: '14 Bab - 200 Kosakata' },
  3: { label: 'HSK 3: Menengah', sub: '25 Bab - 500 Kosakata' },
  4: { label: 'HSK 4: Menengah Atas', sub: '50 Bab - 1000 Kosakata' },
  5: { label: 'HSK 5: Lanjutan', sub: '80 Bab - 1600 Kosakata' },
  6: { label: 'HSK 6: Mahir', sub: '90 Bab - 1800 Kosakata' },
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

export const BelajarTab: React.FC = () => {
  const [index, setIndex] = useState<UnitIndexItem[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [hskLevel, setHskLevel] = useState<number>(1);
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
        partLabel: `Bagian ${partIdx + 1}`,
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
      } catch {
        // ignore storage quota errors
      }
    }
    setActiveSession(null);
  };

  return (
    <div className="relative min-h-screen w-full max-w-full overflow-x-clip">
      {/* Top Floating Bar over Ocean: 100% Transparent over Ocean (-mb-14 = 0 flow height), zero right-edge clipping at 360-412px */}
      <div className="sticky top-0 z-30 -mb-14 w-full px-3.5 pt-3 pointer-events-none box-border">
        <div className="w-full max-w-[412px] mx-auto flex items-center justify-between gap-2">
          <div className="relative pointer-events-auto">
            <button
              type="button"
              onClick={() => setDropdownOpen((o) => !o)}
              className="inline-flex items-center gap-1 px-3.5 py-2 rounded-[22px] bg-[#FAFDF8] hover:bg-white border border-[#CCE4F7] text-[#0F4C81] font-bold text-[13.5px] shadow-md transition-all"
            >
              <span>HSK {hskLevel}</span>
              <ChevronDown
                className={`w-4 h-4 text-[#0F4C81] transition-transform ${dropdownOpen ? 'rotate-180' : ''}`}
              />
            </button>

            {dropdownOpen && (
              <div className="absolute left-0 mt-2 w-60 rounded-[20px] bg-[#FAFDF8] shadow-xl border border-[#CCE4F7] py-1.5 z-40">
                <p className="px-4 py-2 text-[10.5px] font-bold tracking-wider uppercase text-slate-500 border-b border-[#CCE4F7]">
                  PILIH TINGKAT KEMAMPUAN
                </p>
                <div className="p-1.5 space-y-0.5">
                  {[1, 2, 3, 4, 5, 6].map((lvl) => {
                    const isSelected = hskLevel === lvl;
                    const info = HSK_META[lvl];
                    return (
                      <button
                        key={lvl}
                        type="button"
                        onClick={() => {
                          setHskLevel(lvl);
                          setDropdownOpen(false);
                          window.scrollTo({ top: 0, behavior: 'smooth' });
                        }}
                        className={`w-full text-left px-2.5 py-2 rounded-[14px] flex items-center gap-2 transition-colors ${
                          isSelected ? 'bg-[#EAF5FF]' : 'hover:bg-slate-100/80'
                        }`}
                      >
                        <span className="w-4 flex items-center justify-center shrink-0">
                          {isSelected && <Check className="w-4 h-4 text-[#1E88E5] stroke-[3]" />}
                        </span>
                        <div>
                          <div
                            className={`text-[13px] leading-tight ${
                              isSelected ? 'font-bold text-[#0F4C81]' : 'font-semibold text-[#183049]'
                            }`}
                          >
                            {info.label}
                          </div>
                          <div className="text-[11px] text-slate-500">{info.sub}</div>
                        </div>
                      </button>
                    );
                  })}
                </div>
              </div>
            )}
          </div>

          <div className="pointer-events-auto inline-flex items-center gap-3 px-3.5 py-1.5 rounded-[22px] bg-[#FAFDF8] border border-[#DDE7D8] text-[#183049] font-extrabold text-[13px] shadow-md">
            <span className="inline-flex items-center gap-1">
              <Flame className="w-4 h-4 text-[#FF6D00] fill-[#FF6D00]" />
              <span>1</span>
            </span>
            <span className="inline-flex items-center gap-1">
              <Star className="w-4 h-4 text-[#FFB800] fill-[#FFB800]" />
              <span>{totalXp + 120}</span>
            </span>
          </div>
        </div>
      </div>

      {showScrollTop && (
        <button
          type="button"
          onClick={() => window.scrollTo({ top: 0, behavior: 'smooth' })}
          aria-label="Scroll ke Atas"
          className="fixed right-5 bottom-24 z-30 w-11 h-11 rounded-full bg-[#1F6A3B] hover:bg-[#17552E] text-white shadow-lg flex items-center justify-center transition-transform active:scale-95"
        >
          <ArrowUp className="w-5 h-5" />
        </button>
      )}

      {loading && (
        <div className="min-h-[70vh] flex items-center justify-center bg-sky-50">
          <p className="text-sm font-bold text-slate-500">Memuat 275 Bab kurikulum...</p>
        </div>
      )}

      {error && (
        <div className="min-h-[70vh] flex items-center justify-center p-6">
          <div className="bg-rose-50 border border-rose-200 text-rose-800 rounded-2xl p-6 text-center max-w-md">
            <p className="font-bold">{error}</p>
            <p className="text-xs mt-1">Pastikan <code>python3 tools/export_web_data.py</code> sudah dijalankan.</p>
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
