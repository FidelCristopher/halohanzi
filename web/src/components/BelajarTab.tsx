import React, { useEffect, useMemo, useRef, useState } from 'react';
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
  const [isScrolled, setIsScrolled] = useState(false);
  const [visibleUnitNumber, setVisibleUnitNumber] = useState<number | null>(null);
  const [slideDirection, setSlideDirection] = useState<'down' | 'up'>('down');
  const prevUnitNumberRef = useRef<number | null>(null);

  useEffect(() => {
    const onScroll = () => {
      const y = window.scrollY;
      setShowScrollTop(y > 360);
      setIsScrolled(y > 24);

      // Sync sticky chapter header with whichever chapter section is currently at the top of viewport
      const sections = document.querySelectorAll<HTMLElement>('section[data-unit-number]');
      let currentNum: number | null = null;
      const stickyOffset = 180;
      sections.forEach((el) => {
        const rect = el.getBoundingClientRect();
        if (rect.top <= stickyOffset) {
          const num = parseInt(el.dataset.unitNumber || '', 10);
          if (!Number.isNaN(num)) currentNum = num;
        }
      });
      if (currentNum !== null && currentNum !== prevUnitNumberRef.current) {
        if (prevUnitNumberRef.current !== null) {
          setSlideDirection(currentNum > prevUnitNumberRef.current ? 'down' : 'up');
        }
        prevUnitNumberRef.current = currentNum;
        setVisibleUnitNumber(currentNum);
      }
    };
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
    () =>
      index
        .filter((u) => u.hskLevel === hskLevel)
        .map((u) => {
          const hasStoryQuiz = u.stages.some((s) => s.stageId === 'story_quiz');
          const hasCheckpoint = u.stages.some((s) => s.stageId === 'chapter_checkpoint');
          const extraStages = [
            ...(!hasStoryQuiz
              ? [
                  {
                    stageId: 'story_quiz',
                    title: `Kuis Cerita Bab ${u.unitNumber}`,
                    subtitle: `Uji pemahaman konteks & kalimat Bab ${u.unitNumber}`,
                    partIds: ['part_1'],
                  },
                ]
              : []),
            ...(!hasCheckpoint
              ? [
                  {
                    stageId: 'chapter_checkpoint',
                    title: `Review & Checkpoint Bab ${u.unitNumber}`,
                    subtitle: `Evaluasi gabungan seluruh kosakata Bab ${u.unitNumber}`,
                    partIds: ['part_1'],
                  },
                ]
              : []),
          ];
          return {
            ...u,
            stages: [...u.stages, ...extraStages],
          };
        }),
    [index, hskLevel]
  );

  // Reset visibleUnitNumber when HSK level changes
  useEffect(() => {
    prevUnitNumberRef.current = null;
    setVisibleUnitNumber(null);
    setSlideDirection('down');
  }, [hskLevel]);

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

  // Sticky chapter displayed in CleanStickyChapterHeader: follows scroll position!
  const stickyUnit = useMemo(() => {
    if (visibleUnitNumber !== null) {
      const found = filteredUnits.find((u) => u.unitNumber === visibleUnitNumber);
      if (found) return found;
    }
    return filteredUnits[0] || activeUnit;
  }, [visibleUnitNumber, filteredUnits, activeUnit]);

  const stickyUnitUnlocked = useMemo(() => {
    if (!stickyUnit || !activeUnit) return true;
    return stickyUnit.unitNumber <= activeUnit.unitNumber;
  }, [stickyUnit, activeUnit]);

  const stickyUnitStats = useMemo(() => {
    if (!stickyUnit) return { completed: 0, total: 0 };
    const total = stickyUnit.stages.length;
    const completed = stickyUnit.stages.filter((s) =>
      s.partIds.every((pid) => completedParts.has(`${stickyUnit.unitNumber}:${s.stageId}:${pid}`))
    ).length;
    return { completed, total };
  }, [stickyUnit, completedParts]);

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

      // Handle the 2 APK bonus nodes: Kuis Cerita Bab N & Review & Checkpoint Bab N
      if (stageId === 'story_quiz' || stageId === 'chapter_checkpoint') {
        const allExercises: WebExercise[] = [];
        for (const l of unit.lessons) {
          for (const p of l.parts) {
            if (p.exercises.length > 0) {
              allExercises.push(...p.exercises);
            }
          }
        }
        if (!allExercises.length) return;

        let selectedExercises: WebExercise[];
        if (stageId === 'story_quiz') {
          const contextTypes = new Set([
            'DIALOGUE_COMPLETE',
            'SENTENCE_CHOICE',
            'FILL_BLANK',
            'SENTENCE_BUILDER',
          ]);
          const preferred = allExercises.filter((e) => contextTypes.has(e.type));
          const pool = preferred.length >= 6 ? preferred : allExercises;
          selectedExercises = pool.slice(0, 8);
        } else {
          // Balanced review across all lessons in the chapter
          const picked: WebExercise[] = [];
          for (const l of unit.lessons) {
            const firstEx = l.parts[0]?.exercises[0];
            if (firstEx) picked.push(firstEx);
            const secondEx = l.parts[1]?.exercises[0] || l.parts[0]?.exercises[1];
            if (secondEx && picked.length < 10) picked.push(secondEx);
          }
          selectedExercises = picked.length > 0 ? picked.slice(0, 10) : allExercises.slice(0, 10);
        }

        setActiveSession({
          unitNumber,
          stageId,
          stageTitle:
            stageId === 'story_quiz'
              ? `Kuis Cerita Bab ${unitNumber}`
              : `Review & Checkpoint Bab ${unitNumber}`,
          partId: 'part_1',
          partLabel: 'Bagian 1/1',
          exercises: selectedExercises,
        });
        return;
      }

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
    <div className="relative min-h-screen w-full max-w-full bg-white">
      {/* 1. Sticky Top Area matching HomeScreen.kt: CleanCompactTopBar + CleanStickyChapterHeader */}
      <div className="sticky top-0 z-30 bg-white/95 backdrop-blur-sm pb-2">
        {/* CleanCompactTopBar: Left white HSK selector pill | Right Streak & XP pills (on mobile/tablet) */}
        <div className="flex items-center justify-between px-4 pt-3 pb-2">
          <div className="relative">
            <button
              type="button"
              onClick={() => setDropdownOpen((o) => !o)}
              className="inline-flex items-center gap-1 px-3.5 py-1.5 rounded-[20px] bg-white border-[1.2px] border-[#F0ECE6] shadow-[0_2px_6px_rgba(46,20,11,0.06)] text-[#FF7A1A] font-extrabold text-[13.5px] hover:bg-[#FFFDF6] transition-colors"
            >
              <span>HSK {hskLevel}</span>
              <ChevronDown
                className={`w-4 h-4 text-[#FF7A1A] transition-transform ${dropdownOpen ? 'rotate-180' : ''}`}
              />
            </button>

            {dropdownOpen && (
              <div className="absolute left-0 mt-2 w-64 rounded-[20px] bg-white shadow-xl border border-[#FFEBD6] py-1.5 z-50 text-[#2E140B]">
                <p className="px-4 py-2 text-[10.5px] font-bold tracking-[0.8px] uppercase text-[#6B7280] border-b border-[#FFEBD6]">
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
                        onClick={() => handleSelectHsk(lvl)}
                        className={`w-full text-left px-2.5 py-2 rounded-[14px] flex items-center gap-2 transition-colors ${
                          isSelected ? 'bg-[#FFF4E6]' : 'hover:bg-[#FFFDF6]'
                        }`}
                      >
                        <span className="w-4 flex items-center justify-center shrink-0">
                          {isSelected && <Check className="w-4 h-4 text-[#FF7A1A] stroke-[3]" />}
                        </span>
                        <div>
                          <div
                            className={`text-[13px] leading-tight ${
                              isSelected ? 'font-extrabold text-[#FF7A1A]' : 'font-semibold text-[#2E140B]'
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

          {/* Mobile/tablet Streak & XP white pills (hidden on lg+ where Right Sidebar shows them) */}
          <div className="lg:hidden flex items-center gap-2">
            <div className="inline-flex items-center gap-1 px-2.5 py-1.5 rounded-[20px] bg-white border border-[#F0ECE6] shadow-[0_2px_6px_rgba(46,20,11,0.05)] text-[13px] font-extrabold text-[#2E140B]">
              <Flame className="w-4 h-4 text-[#FF7A1A] fill-[#FF7A1A]" />
              <span>1</span>
            </div>
            <div className="inline-flex items-center gap-1 px-2.5 py-1.5 rounded-[20px] bg-white border border-[#F0ECE6] shadow-[0_2px_6px_rgba(46,20,11,0.05)] text-[13px] font-extrabold text-[#2E140B]">
              <Star className="w-4 h-4 text-[#FFC933] fill-[#FFC933]" />
              <span>{totalXp + 120}</span>
            </div>
          </div>
        </div>

        {/* CleanStickyChapterHeader — Exact 1-to-1 APK: constant sticky position, smooth compact transition, auto-updates on scroll */}
        <div className="px-4 py-1">
          <div
            className={`w-full rounded-[28px] px-[22px] flex items-center justify-between gap-3 transition-all duration-300 ${
              isScrolled ? 'py-[14px]' : 'py-[20px]'
            } ${
              stickyUnitUnlocked
                ? 'text-white shadow-[0_6px_18px_rgba(242,84,68,0.24)]'
                : 'text-[#4B5563] shadow-[0_2px_8px_rgba(0,0,0,0.06)]'
            }`}
            style={{
              background: stickyUnitUnlocked
                ? 'linear-gradient(135deg, #FF7A1A 0%, #F25444 100%)'
                : 'linear-gradient(135deg, #E5E7EB 0%, #D1D5DB 100%)',
            }}
          >
            <div className="min-w-0 flex-1 overflow-hidden">
              <div
                key={`text-${stickyUnit?.unitNumber ?? 1}`}
                className={
                  slideDirection === 'down'
                    ? 'animate-chapter-from-bottom'
                    : 'animate-chapter-from-top'
                }
              >
                <p
                  className={`text-[13px] font-semibold tracking-[1.4px] uppercase leading-none ${
                    stickyUnitUnlocked ? 'text-white/85' : 'text-[#6B7280]'
                  }`}
                >
                  HSK {hskLevel} · BAB {stickyUnit ? stickyUnit.unitNumber : 1}
                </p>
                <h2
                  className={`mt-1.5 font-extrabold line-clamp-2 transition-all duration-200 ${
                    isScrolled ? 'text-[20px] sm:text-[22px] leading-[26px]' : 'text-[24px] sm:text-[26px] leading-[30px]'
                  } ${stickyUnitUnlocked ? 'text-white' : 'text-[#4B5563]'}`}
                >
                  {stickyUnit ? stickyUnit.title : HSK_META[hskLevel].label}
                </h2>
              </div>
            </div>

            <div
              className={`shrink-0 rounded-[14px] px-3 py-1.5 text-[15px] font-extrabold overflow-hidden ${
                stickyUnitUnlocked ? 'bg-white/22 text-white' : 'bg-[#9CA3AF]/25 text-[#4B5563]'
              }`}
            >
              <span
                key={`prog-${stickyUnit?.unitNumber ?? 1}`}
                className={`block ${
                  slideDirection === 'down'
                    ? 'animate-chapter-from-bottom'
                    : 'animate-chapter-from-top'
                }`}
              >
                {stickyUnitStats.completed}/{stickyUnitStats.total}
              </span>
            </div>
          </div>
        </div>
      </div>

      {showScrollTop && (
        <button
          type="button"
          onClick={() => window.scrollTo({ top: 0, behavior: 'smooth' })}
          aria-label="Scroll ke Atas"
          className="fixed right-5 bottom-24 md:bottom-8 z-30 w-11 h-11 rounded-full bg-[#FF7A1A] hover:bg-[#E06008] text-white shadow-lg flex items-center justify-center transition-transform active:scale-95"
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
