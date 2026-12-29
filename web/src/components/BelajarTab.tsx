import React, { useEffect, useMemo, useState } from 'react';
import { ChevronDown, Sparkles } from 'lucide-react';
import { IslandWorldMap, type UnitIndexItem } from './IslandWorldMap';
import { LessonExerciseView, type WebExercise } from './LessonExerciseView';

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
    <div className="relative min-h-screen w-full">
      {/* Top Floating Bar over Ocean: Clean HSK 1-6 Dropdown (No bookmark icon, matches APK) + XP pill */}
      <div className="sticky top-0 z-30 px-4 py-2.5 pointer-events-none">
        <div className="max-w-2xl mx-auto flex items-center justify-between">
          <div className="relative pointer-events-auto">
            <button
              type="button"
              onClick={() => setDropdownOpen((o) => !o)}
              className="inline-flex items-center gap-1.5 px-4 py-2 rounded-2xl bg-white/92 hover:bg-white backdrop-blur-md border border-white/80 text-slate-900 font-extrabold text-sm shadow-lg transition-all"
            >
              <span>HSK {hskLevel}</span>
              <ChevronDown
                className={`w-4 h-4 text-slate-600 transition-transform ${dropdownOpen ? 'rotate-180' : ''}`}
              />
            </button>

            {dropdownOpen && (
              <div className="absolute left-0 mt-2 w-40 rounded-2xl bg-white shadow-xl border border-slate-200 py-1.5 z-40">
                {[1, 2, 3, 4, 5, 6].map((lvl) => (
                  <button
                    key={lvl}
                    type="button"
                    onClick={() => {
                      setHskLevel(lvl);
                      setDropdownOpen(false);
                      window.scrollTo({ top: 0, behavior: 'smooth' });
                    }}
                    className={`w-full text-left px-4 py-2 text-sm font-bold flex items-center justify-between ${
                      hskLevel === lvl
                        ? 'bg-emerald-50 text-emerald-700'
                        : 'text-slate-700 hover:bg-slate-50'
                    }`}
                  >
                    <span>HSK {lvl}</span>
                    <span className="text-xs text-slate-400">
                      {index.filter((u) => u.hskLevel === lvl).length} Bab
                    </span>
                  </button>
                ))}
              </div>
            )}
          </div>

          <div className="pointer-events-auto inline-flex items-center gap-1.5 px-3.5 py-2 rounded-2xl bg-white/92 backdrop-blur-md border border-white/80 text-amber-700 text-xs font-extrabold shadow-lg">
            <Sparkles className="w-4 h-4 text-amber-500" />
            <span>{totalXp} XP</span>
          </div>
        </div>
      </div>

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
