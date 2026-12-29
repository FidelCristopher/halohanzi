import React, { useState } from 'react';
import { Check, ChevronRight, Play, Sparkles, Star, Trophy } from 'lucide-react';

export interface StageSummary {
  stageId: string;
  title: string;
  subtitle: string;
  partIds: string[];
}

export interface UnitIndexItem {
  unitId: string;
  unitNumber: number;
  hskLevel: number;
  title: string;
  subtitle: string;
  islandTheme: string;
  stages: StageSummary[];
}

interface ThemePalette {
  oceanBg: string;
  islandSurface: string;
  islandBorder: string;
  signBg: string;
  signBorder: string;
  signText: string;
  signBadge: string;
  nodeBg: string;
  nodeRing: string;
  pathStroke: string;
}

const ISLAND_PALETTES: Record<number, ThemePalette> = {
  1: {
    oceanBg: 'from-sky-400 via-sky-500 to-cyan-600',
    islandSurface: 'from-emerald-50 to-green-100/90',
    islandBorder: 'border-emerald-300/80',
    signBg: 'from-emerald-600 to-green-700',
    signBorder: 'border-emerald-300/60',
    signText: 'text-white',
    signBadge: 'bg-emerald-900/35 text-emerald-100',
    nodeBg: 'bg-emerald-500 hover:bg-emerald-600',
    nodeRing: 'ring-emerald-200',
    pathStroke: 'border-emerald-400/70',
  },
  2: {
    oceanBg: 'from-teal-400 via-teal-500 to-emerald-700',
    islandSurface: 'from-teal-50 to-emerald-100/90',
    islandBorder: 'border-teal-300/80',
    signBg: 'from-teal-600 to-emerald-700',
    signBorder: 'border-teal-300/60',
    signText: 'text-white',
    signBadge: 'bg-teal-900/35 text-teal-100',
    nodeBg: 'bg-teal-500 hover:bg-teal-600',
    nodeRing: 'ring-teal-200',
    pathStroke: 'border-teal-400/70',
  },
  3: {
    oceanBg: 'from-cyan-500 via-sky-600 to-blue-700',
    islandSurface: 'from-sky-50 to-cyan-100/90',
    islandBorder: 'border-sky-300/80',
    signBg: 'from-sky-600 to-blue-700',
    signBorder: 'border-sky-300/60',
    signText: 'text-white',
    signBadge: 'bg-blue-900/35 text-sky-100',
    nodeBg: 'bg-sky-500 hover:bg-sky-600',
    nodeRing: 'ring-sky-200',
    pathStroke: 'border-sky-400/70',
  },
  4: {
    oceanBg: 'from-indigo-400 via-indigo-500 to-blue-700',
    islandSurface: 'from-indigo-50 to-sky-100/90',
    islandBorder: 'border-indigo-300/80',
    signBg: 'from-indigo-600 to-blue-700',
    signBorder: 'border-indigo-300/60',
    signText: 'text-white',
    signBadge: 'bg-indigo-950/35 text-indigo-100',
    nodeBg: 'bg-indigo-500 hover:bg-indigo-600',
    nodeRing: 'ring-indigo-200',
    pathStroke: 'border-indigo-400/70',
  },
  5: {
    oceanBg: 'from-amber-400 via-orange-500 to-rose-600',
    islandSurface: 'from-amber-50 to-orange-100/90',
    islandBorder: 'border-amber-300/80',
    signBg: 'from-amber-600 to-orange-700',
    signBorder: 'border-amber-300/60',
    signText: 'text-white',
    signBadge: 'bg-amber-950/35 text-amber-100',
    nodeBg: 'bg-amber-500 hover:bg-amber-600',
    nodeRing: 'ring-amber-200',
    pathStroke: 'border-amber-400/70',
  },
  6: {
    oceanBg: 'from-violet-500 via-purple-600 to-fuchsia-700',
    islandSurface: 'from-purple-50 to-fuchsia-100/90',
    islandBorder: 'border-purple-300/80',
    signBg: 'from-purple-700 to-fuchsia-700',
    signBorder: 'border-purple-300/60',
    signText: 'text-white',
    signBadge: 'bg-purple-950/35 text-purple-100',
    nodeBg: 'bg-purple-600 hover:bg-purple-700',
    nodeRing: 'ring-purple-200',
    pathStroke: 'border-purple-400/70',
  },
};

interface IslandWorldMapProps {
  hskLevel: number;
  units: UnitIndexItem[];
  completedParts: Set<string>;
  onStartPart: (unitNumber: number, stageId: string, partId: string) => void;
}

export const IslandWorldMap: React.FC<IslandWorldMapProps> = ({
  hskLevel,
  units,
  completedParts,
  onStartPart,
}) => {
  const [selectedStage, setSelectedStage] = useState<{
    unit: UnitIndexItem;
    stage: StageSummary;
  } | null>(null);

  const palette = ISLAND_PALETTES[hskLevel] || ISLAND_PALETTES[1];

  return (
    <div
      className={`min-h-screen w-full bg-gradient-to-b ${palette.oceanBg} relative overflow-x-hidden pb-24`}
    >
      {/* Subtle full-bleed ocean wave decor */}
      <div
        className="pointer-events-none absolute inset-0 opacity-15"
        style={{
          backgroundImage:
            'radial-gradient(circle at 20% 20%, rgba(255,255,255,0.6) 0, transparent 45%), radial-gradient(circle at 80% 50%, rgba(255,255,255,0.4) 0, transparent 50%)',
        }}
      />

      {/* Centered responsive archipelago column */}
      <div className="relative z-10 max-w-2xl mx-auto px-4 sm:px-6 pt-6 space-y-10">
        {units.map((unit) => {
          const totalParts = unit.stages.reduce((acc, s) => acc + Math.max(1, s.partIds.length), 0);
          const doneParts = unit.stages.reduce(
            (acc, s) =>
              acc +
              s.partIds.filter((pid) => completedParts.has(`${unit.unitNumber}:${s.stageId}:${pid}`))
                .length,
            0
          );
          const isUnitDone = totalParts > 0 && doneParts >= totalParts;

          return (
            <section
              key={unit.unitId}
              className={`rounded-[2rem] bg-gradient-to-b ${palette.islandSurface} border-2 ${palette.islandBorder} shadow-xl p-4 sm:p-6`}
            >
              {/* IslandChapterSignboard (Harmonious with Island Theme) */}
              <div
                className={`rounded-2xl bg-gradient-to-r ${palette.signBg} border ${palette.signBorder} ${palette.signText} px-4 py-3.5 sm:px-5 sm:py-4 shadow-md`}
              >
                <div className="flex items-center justify-between gap-2">
                  <span
                    className={`text-xs font-bold uppercase tracking-wider px-2.5 py-0.5 rounded-full ${palette.signBadge}`}
                  >
                    Bab {unit.unitNumber} · HSK {unit.hskLevel}
                  </span>
                  <span className="text-xs font-bold flex items-center gap-1 opacity-95">
                    {isUnitDone ? (
                      <>
                        <Trophy className="w-3.5 h-3.5 text-amber-300" />
                        Selesai
                      </>
                    ) : (
                      <>
                        <Sparkles className="w-3.5 h-3.5 text-amber-200" />
                        {doneParts}/{totalParts}
                      </>
                    )}
                  </span>
                </div>
                <h2 className="text-lg sm:text-xl font-extrabold mt-1.5 leading-snug">
                  {unit.title}
                </h2>
                {unit.subtitle && (
                  <p className="text-xs sm:text-sm opacity-90 mt-0.5 line-clamp-2">
                    {unit.subtitle}
                  </p>
                )}
              </div>

              {/* Winding Archipelago Stage Nodes */}
              <div className="mt-6 mb-2 flex flex-col items-center gap-4">
                {unit.stages.map((stage, idx) => {
                  const stageDoneCount = stage.partIds.filter((pid) =>
                    completedParts.has(`${unit.unitNumber}:${stage.stageId}:${pid}`)
                  ).length;
                  const stageTotal = Math.max(1, stage.partIds.length);
                  const stageCompleted = stageDoneCount >= stageTotal;
                  // Gentle S-curve horizontal offset
                  const offsets = [
                    'translate-x-0',
                    'translate-x-8 sm:translate-x-12',
                    'translate-x-12 sm:translate-x-16',
                    'translate-x-6 sm:translate-x-8',
                    '-translate-x-6 sm:-translate-x-8',
                    '-translate-x-12 sm:-translate-x-16',
                    '-translate-x-6 sm:-translate-x-8',
                  ];
                  const offsetClass = offsets[idx % offsets.length];

                  return (
                    <div
                      key={stage.stageId}
                      className={`flex flex-col items-center transition-transform ${offsetClass}`}
                    >
                      <button
                        type="button"
                        onClick={() => {
                          if (stage.partIds.length <= 1) {
                            onStartPart(unit.unitNumber, stage.stageId, stage.partIds[0] || 'part1');
                          } else {
                            setSelectedStage({ unit, stage });
                          }
                        }}
                        className={`group relative w-16 h-16 sm:w-[70px] sm:h-[70px] rounded-full flex items-center justify-center text-white shadow-lg ring-4 ${
                          stageCompleted
                            ? 'bg-amber-400 hover:bg-amber-500 ring-amber-200'
                            : `${palette.nodeBg} ${palette.nodeRing}`
                        } active:scale-95 transition-all`}
                      >
                        {stageCompleted ? (
                          <Check className="w-7 h-7 stroke-[3]" />
                        ) : (
                          <Star className="w-7 h-7 fill-white/90" />
                        )}
                        <span className="absolute -bottom-1.5 px-2 py-0.5 rounded-full bg-white text-slate-800 text-[10px] font-extrabold shadow border border-slate-200">
                          {stageDoneCount}/{stageTotal}
                        </span>
                      </button>
                      <p className="mt-2.5 text-xs sm:text-sm font-bold text-slate-800 text-center max-w-[180px] leading-tight">
                        {stage.title}
                      </p>
                    </div>
                  );
                })}
              </div>
            </section>
          );
        })}
      </div>

      {/* Part Selector Modal */}
      {selectedStage && (
        <div
          className="fixed inset-0 z-50 bg-slate-900/50 backdrop-blur-xs flex items-end sm:items-center justify-center p-4"
          onClick={() => setSelectedStage(null)}
        >
          <div
            className="bg-white rounded-3xl w-full max-w-md p-6 shadow-2xl border border-slate-200"
            onClick={(e) => e.stopPropagation()}
          >
            <p className="text-xs font-bold uppercase tracking-wider text-emerald-600">
              Bab {selectedStage.unit.unitNumber} · {selectedStage.unit.title}
            </p>
            <h3 className="text-xl font-extrabold text-slate-900 mt-1">
              {selectedStage.stage.title}
            </h3>
            {selectedStage.stage.subtitle && (
              <p className="text-sm text-slate-500 mt-1">{selectedStage.stage.subtitle}</p>
            )}

            <div className="mt-5 space-y-2.5">
              {selectedStage.stage.partIds.map((pid, i) => {
                const key = `${selectedStage.unit.unitNumber}:${selectedStage.stage.stageId}:${pid}`;
                const isDone = completedParts.has(key);
                return (
                  <button
                    key={pid}
                    type="button"
                    onClick={() => {
                      const uNum = selectedStage.unit.unitNumber;
                      const sId = selectedStage.stage.stageId;
                      setSelectedStage(null);
                      onStartPart(uNum, sId, pid);
                    }}
                    className={`w-full flex items-center justify-between px-4 py-3.5 rounded-2xl border-2 font-bold transition-all ${
                      isDone
                        ? 'bg-amber-50 border-amber-300 text-amber-900'
                        : 'bg-emerald-50/70 border-emerald-200 hover:border-emerald-400 text-slate-800'
                    }`}
                  >
                    <span className="flex items-center gap-3">
                      <span
                        className={`w-8 h-8 rounded-full flex items-center justify-center text-white ${
                          isDone ? 'bg-amber-400' : 'bg-emerald-500'
                        }`}
                      >
                        {isDone ? <Check className="w-4 h-4 stroke-[3]" /> : <Play className="w-4 h-4 fill-white" />}
                      </span>
                      <span>Bagian {i + 1}</span>
                    </span>
                    <ChevronRight className="w-5 h-5 text-slate-400" />
                  </button>
                );
              })}
            </div>

            <button
              type="button"
              onClick={() => setSelectedStage(null)}
              className="mt-4 w-full py-2.5 rounded-xl text-sm font-bold text-slate-500 hover:bg-slate-100"
            >
              Tutup
            </button>
          </div>
        </div>
      )}
    </div>
  );
};
