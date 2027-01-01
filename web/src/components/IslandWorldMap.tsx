import React, { useMemo, useState } from 'react';
import {
  BookOpen,
  Check,
  Dumbbell,
  GraduationCap,
  Lock,
  Play,
  Sparkles,
  Trophy,
  X,
} from 'lucide-react';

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

interface IslandWorldMapProps {
  hskLevel: number;
  units: UnitIndexItem[];
  completedParts: Set<string>;
  onStartPart: (unitNumber: number, stageId: string, partId: string) => void;
  onActiveUnitChange?: (unit: UnitIndexItem) => void;
}

/** Smooth S-curve X offsets (in px from center) matching CleanWindingPathComponents.kt */
const WINDING_X_OFFSETS = [0, -56, -72, -32, 42, 72, 46, -24];

function getStageIcon(stageIndex: number, totalStages: number) {
  if (stageIndex === totalStages - 1) return Trophy;
  if (stageIndex === 0) return GraduationCap;
  if (stageIndex % 3 === 1) return BookOpen;
  if (stageIndex % 3 === 2) return Dumbbell;
  return Sparkles;
}

/**
 * SVG Progress Ring: Dashed Gold base + Solid Halo Orange (#FF7A1A) arc starting at -90deg (12 o'clock).
 * Zero off-by-one:
 *   - 0/2 -> 0deg solid + 360deg dashed
 *   - 1/2 -> 180deg solid + 180deg dashed
 *   - 1/3 -> 120deg solid + 240deg dashed
 *   - 2/3 -> 240deg solid + 120deg dashed
 */
const ActiveProgressRing: React.FC<{ progressFraction: number }> = ({ progressFraction }) => {
  const clamped = Math.max(0, Math.min(1, progressFraction));
  const size = 96;
  const strokeWidth = 5;
  const radius = (size - strokeWidth) / 2;
  const circumference = 2 * Math.PI * radius;
  const solidLength = circumference * clamped;

  return (
    <svg
      width={size}
      height={size}
      viewBox={`0 0 ${size} ${size}`}
      className="absolute -inset-[10px] pointer-events-none"
      aria-hidden="true"
    >
      {/* Dashed gold base ring */}
      <circle
        cx={size / 2}
        cy={size / 2}
        r={radius}
        fill="none"
        stroke="#FFC933"
        strokeWidth={strokeWidth}
        strokeDasharray="7 6"
        strokeLinecap="round"
        transform={`rotate(-90 ${size / 2} ${size / 2})`}
      />
      {/* Solid Halo Orange progress arc */}
      {clamped > 0 && (
        <circle
          cx={size / 2}
          cy={size / 2}
          r={radius}
          fill="none"
          stroke="#FF7A1A"
          strokeWidth={strokeWidth + 0.5}
          strokeDasharray={`${solidLength} ${circumference}`}
          strokeLinecap="round"
          transform={`rotate(-90 ${size / 2} ${size / 2})`}
        />
      )}
    </svg>
  );
};

export const IslandWorldMap: React.FC<IslandWorldMapProps> = ({
  units,
  completedParts,
  onStartPart,
}) => {
  const [selectedNodeKey, setSelectedNodeKey] = useState<string | null>(null);

  // Flatten all stages in order to determine the single globally active stage (first incomplete stage)
  const stageStates = useMemo(() => {
    let foundActive = false;
    const map = new Map<
      string,
      {
        completedCount: number;
        maxParts: number;
        isCompleted: boolean;
        isActive: boolean;
        isLocked: boolean;
        nextPartId: string;
        progressFraction: number;
      }
    >();

    for (const unit of units) {
      for (const stage of unit.stages) {
        const key = `${unit.unitNumber}:${stage.stageId}`;
        const maxParts = Math.max(1, stage.partIds.length);
        let completedCount = 0;
        for (const pid of stage.partIds) {
          if (completedParts.has(`${unit.unitNumber}:${stage.stageId}:${pid}`)) {
            completedCount += 1;
          }
        }
        const isCompleted = completedCount >= maxParts;
        const isActive = !isCompleted && !foundActive;
        if (isActive) {
          foundActive = true;
        }
        const isLocked = !isCompleted && !isActive;
        const nextPartIdx = Math.min(completedCount, maxParts - 1);
        const nextPartId = stage.partIds[nextPartIdx] || 'part_1';
        const progressFraction = isCompleted ? 1 : completedCount / maxParts;

        map.set(key, {
          completedCount,
          maxParts,
          isCompleted,
          isActive,
          isLocked,
          nextPartId,
          progressFraction,
        });
      }
    }
    return map;
  }, [units, completedParts]);

  if (!units.length) {
    return (
      <div className="py-16 text-center text-sm font-bold text-[#6B7280]">
        Belum ada bab untuk level HSK ini.
      </div>
    );
  }

  return (
    <div className="w-full pb-16 pt-2 space-y-10">
      {units.map((unit, unitIdx) => {
        const totalUnitParts = unit.stages.reduce((acc, s) => acc + Math.max(1, s.partIds.length), 0);
        const doneUnitParts = unit.stages.reduce((acc, s) => {
          const st = stageStates.get(`${unit.unitNumber}:${s.stageId}`);
          return acc + (st ? st.completedCount : 0);
        }, 0);
        const mascotSrc =
          unitIdx % 2 === 0
            ? '/images/mascot_red_panda.png'
            : '/images/mascot_red_panda_branch.png';

        return (
          <section key={unit.unitId} className="relative">
            {/* Chapter Divider Header */}
            {unitIdx > 0 && (
              <div className="mx-3 md:mx-0 mb-6 rounded-2xl bg-[#FF7A1A] text-white px-5 py-3.5 shadow-[0_4px_0_#E06008] flex items-center justify-between gap-3">
                <div className="min-w-0">
                  <p className="text-[11px] font-extrabold uppercase tracking-wider text-white/85">
                    BAB {unit.unitNumber} · HSK {unit.hskLevel}
                  </p>
                  <h3 className="text-[17px] font-extrabold leading-snug truncate">
                    {unit.title}
                  </h3>
                </div>
                <div className="shrink-0 px-3 py-1 rounded-xl bg-white/20 text-xs font-extrabold">
                  {doneUnitParts}/{totalUnitParts}
                </div>
              </div>
            )}

            {/* Tilted Teal UNIT N Pill (-6deg) matching Designer Spec */}
            <div className="flex justify-center mb-4">
              <span className="inline-block -rotate-6 px-4 py-1.5 rounded-full bg-[#25B5BD] text-white text-xs font-extrabold uppercase tracking-wider shadow-[0_3px_0_#1A8B91]">
                UNIT {unit.unitNumber}
              </span>
            </div>

            {/* Winding Path Column with #FFEBD6 Peach Path Backbone */}
            <div className="relative flex flex-col items-center gap-8 py-4">
              {/* Soft Peach Winding Path Backbone (#FFEBD6) */}
              <div
                aria-hidden="true"
                className="absolute inset-y-8 left-1/2 -translate-x-1/2 w-5 rounded-full bg-[#FFEBD6] pointer-events-none z-0"
              />
              {/* Red Panda Mascot floating gracefully beside the path */}
              <div
                className={`hidden sm:block absolute top-14 pointer-events-none select-none z-0 ${
                  unitIdx % 2 === 0 ? 'right-4 md:right-8' : 'left-4 md:left-8'
                }`}
              >
                <img
                  src={mascotSrc}
                  alt="Maskot Red Panda HaloHanzi"
                  className="w-28 h-28 md:w-32 md:h-32 object-contain drop-shadow-md opacity-95"
                  loading="lazy"
                />
              </div>

              {unit.stages.map((stage, stageIdx) => {
                const key = `${unit.unitNumber}:${stage.stageId}`;
                const st = stageStates.get(key) || {
                  completedCount: 0,
                  maxParts: Math.max(1, stage.partIds.length),
                  isCompleted: false,
                  isActive: false,
                  isLocked: true,
                  nextPartId: stage.partIds[0] || 'part_1',
                  progressFraction: 0,
                };

                const xOffset = WINDING_X_OFFSETS[stageIdx % WINDING_X_OFFSETS.length];
                const Icon = getStageIcon(stageIdx, unit.stages.length);
                const isPopoverOpen = selectedNodeKey === key;

                // Callout label matching CleanActiveStartCallout in APK
                const isContinuing = st.completedCount > 0 && st.completedCount < st.maxParts;
                const calloutAction = isContinuing ? 'LANJUT' : 'MULAI';
                const currentPartDisplay = Math.min(st.completedCount + 1, st.maxParts);
                const calloutSubtitle = `Tahap ${stageIdx + 1} · Bagian ${currentPartDisplay}/${st.maxParts}`;

                return (
                  <div
                    key={key}
                    className="relative flex items-center justify-center z-10"
                    style={{ transform: `translateX(${xOffset}px)` }}
                  >
                    {/* Active Stage Side Callout Card (MULAI / LANJUT · Tahap N · Bagian X/Y) */}
                    {st.isActive && (
                      <button
                        type="button"
                        onClick={() => setSelectedNodeKey(isPopoverOpen ? null : key)}
                        className={`absolute top-1/2 -translate-y-1/2 z-20 whitespace-nowrap bg-white border-2 border-[#FF7A1A] rounded-2xl px-3.5 py-2 shadow-md hover:shadow-lg transition-all text-left ${
                          xOffset >= 0 ? 'right-[92px]' : 'left-[92px]'
                        }`}
                      >
                        <div className="flex items-center gap-1.5">
                          <span className="text-[12px] font-black tracking-wider uppercase text-[#FF7A1A]">
                            {calloutAction}
                          </span>
                          <Play className="w-3 h-3 fill-[#FF7A1A] text-[#FF7A1A]" />
                        </div>
                        <p className="text-[11.5px] font-bold text-[#2E140B] mt-0.5">
                          {calloutSubtitle}
                        </p>
                      </button>
                    )}

                    {/* Round Stage Node */}
                    <div className="relative">
                      {st.isActive && (
                        <ActiveProgressRing progressFraction={st.progressFraction} />
                      )}

                      <button
                        type="button"
                        onClick={() => {
                          if (st.isLocked) return;
                          setSelectedNodeKey(isPopoverOpen ? null : key);
                        }}
                        disabled={st.isLocked}
                        aria-label={`Tahap ${stageIdx + 1}: ${stage.title}`}
                        className={`relative w-[76px] h-[76px] rounded-full flex items-center justify-center transition-all select-none ${
                          st.isActive
                            ? 'bg-[#FF7A1A] text-white shadow-[0_6px_0_#D95B00] active:translate-y-1 active:shadow-[0_2px_0_#D95B00] cursor-pointer'
                            : st.isCompleted
                            ? 'bg-[#FFB800] text-white shadow-[0_6px_0_#D98A00] active:translate-y-1 active:shadow-[0_2px_0_#D98A00] cursor-pointer'
                            : 'bg-[#E5E7EB] text-[#9CA3AF] shadow-[0_6px_0_#D1D5DB] cursor-not-allowed'
                        }`}
                      >
                        {/* Inner subtle highlight ring */}
                        <span className="absolute inset-1.5 rounded-full border-2 border-white/25 pointer-events-none" />
                        {st.isCompleted ? (
                          <Check className="w-8 h-8 stroke-[3]" />
                        ) : st.isLocked ? (
                          <Lock className="w-6 h-6 stroke-[2.2]" />
                        ) : (
                          <Icon className="w-8 h-8 stroke-[2.2]" />
                        )}
                      </button>
                    </div>

                    {/* Stage Popover Card */}
                    {isPopoverOpen && !st.isLocked && (
                      <div className="absolute top-[94px] left-1/2 -translate-x-1/2 z-30 w-[264px] bg-white border-2 border-[#FF7A1A] rounded-2xl p-4 shadow-xl text-left">
                        <div className="flex items-start justify-between gap-2">
                          <div>
                            <p className="text-[11px] font-extrabold uppercase tracking-wider text-[#FF7A1A]">
                              Tahap {stageIdx + 1} · {st.isCompleted ? 'Selesai' : `Bagian ${currentPartDisplay}/${st.maxParts}`}
                            </p>
                            <h4 className="text-[15px] font-extrabold text-[#2E140B] leading-snug mt-0.5">
                              {stage.title}
                            </h4>
                            {stage.subtitle && (
                              <p className="text-[12px] text-[#6B7280] mt-0.5">
                                {stage.subtitle}
                              </p>
                            )}
                          </div>
                          <button
                            type="button"
                            onClick={() => setSelectedNodeKey(null)}
                            className="p-1 rounded-lg text-[#9CA3AF] hover:bg-[#F3F4F6] hover:text-[#2E140B]"
                            aria-label="Tutup"
                          >
                            <X className="w-4 h-4" />
                          </button>
                        </div>

                        <button
                          type="button"
                          onClick={() => {
                            setSelectedNodeKey(null);
                            onStartPart(unit.unitNumber, stage.stageId, st.nextPartId);
                          }}
                          className="mt-3.5 w-full py-2.5 rounded-xl bg-[#FF7A1A] hover:bg-[#F06D0D] text-white font-extrabold text-sm uppercase tracking-wide shadow-[0_4px_0_#D95B00] active:translate-y-0.5 transition-all"
                        >
                          {st.isCompleted
                            ? 'ULANGI LATIHAN'
                            : isContinuing
                            ? `LANJUT BAGIAN ${currentPartDisplay}/${st.maxParts}`
                            : 'MULAI +20 XP'}
                        </button>
                      </div>
                    )}
                  </div>
                );
              })}
            </div>
          </section>
        );
      })}
    </div>
  );
};
