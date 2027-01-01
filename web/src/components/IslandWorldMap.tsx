import React, { useMemo, useState } from 'react';
import {
  BookOpen,
  Check,
  Dumbbell,
  GraduationCap,
  Shuffle,
  Star,
  Trophy,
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
}

/** Exact CLEAN_PATH_X_FRACTIONS & CLEAN_NODE_ROW_HEIGHT from CleanWindingPathComponents.kt */
const CLEAN_PATH_X_FRACTIONS = [0.74, 0.28, 0.72, 0.26, 0.70, 0.30, 0.68, 0.32];
const CLEAN_NODE_ROW_HEIGHT = 122;
const PATH_VIEWBOX_WIDTH = 400;

function getStageMeta(stageIndex: number, totalStages: number, stageId?: string) {
  if (stageId === 'chapter_checkpoint' || stageIndex === totalStages - 1) {
    return { Icon: Trophy, category: 'REVIEW & CHECKPOINT BAB' };
  }
  if (stageId === 'story_quiz' || stageIndex === totalStages - 2) {
    return { Icon: BookOpen, category: 'KUIS CERITA' };
  }
  // Exact 6-lesson icon pattern from LearningRepository.kt: CAP, DUMBBELL, CAP, DUMBBELL, SHUFFLE, CAP
  switch (stageIndex % 6) {
    case 0:
    case 2:
    case 5:
      return { Icon: GraduationCap, category: 'BELAJAR' };
    case 1:
    case 3:
      return { Icon: Dumbbell, category: 'LATIHAN' };
    case 4:
      return { Icon: Shuffle, category: 'LATIHAN KOMPREHENSIF' };
    default:
      return { Icon: Star, category: 'BELAJAR' };
  }
}

/**
 * 1-to-1 port of CleanWindingPathCanvas from CleanWindingPathComponents.kt:
 * - Outer Soft Peach ribbon (#FFEBD6, 72px wide, round cap)
 * - Inner crisp white dashed centerline (#FFFFFF, 4px wide, dash 18 16)
 * - Flanking 4-point sparkles (#FFC933 & #25B5BD)
 */
const CleanWindingPathSvg: React.FC<{ nodeCount: number }> = ({ nodeCount }) => {
  const totalHeight = nodeCount * CLEAN_NODE_ROW_HEIGHT;
  const w = PATH_VIEWBOX_WIDTH;

  const pathD = useMemo(() => {
    if (nodeCount < 2) return '';
    const pts = Array.from({ length: nodeCount }, (_, i) => ({
      x: w * CLEAN_PATH_X_FRACTIONS[i % CLEAN_PATH_X_FRACTIONS.length],
      y: i * CLEAN_NODE_ROW_HEIGHT + CLEAN_NODE_ROW_HEIGHT * 0.5,
    }));

    let d = `M ${pts[0].x.toFixed(1)} ${pts[0].y.toFixed(1)}`;
    for (let i = 0; i < pts.length - 1; i++) {
      const p0 = pts[i];
      const p1 = pts[i + 1];
      const dy = p1.y - p0.y;
      const c1y = p0.y + dy * (i % 2 === 0 ? 0.58 : 0.46);
      const c2y = p0.y + dy * (i % 2 === 0 ? 0.42 : 0.54);
      d += ` C ${p0.x.toFixed(1)} ${c1y.toFixed(1)}, ${p1.x.toFixed(1)} ${c2y.toFixed(1)}, ${p1.x.toFixed(1)} ${p1.y.toFixed(1)}`;
    }
    return d;
  }, [nodeCount, w]);

  const sparkles = [
    { cx: w * 0.16, cy: CLEAN_NODE_ROW_HEIGHT * 0.85, r: 7, color: '#FFC933' },
    { cx: w * 0.88, cy: CLEAN_NODE_ROW_HEIGHT * 1.55, r: 6.5, color: '#25B5BD' },
    { cx: w * 0.14, cy: CLEAN_NODE_ROW_HEIGHT * 2.55, r: 6.5, color: '#25B5BD' },
    { cx: w * 0.86, cy: CLEAN_NODE_ROW_HEIGHT * 3.35, r: 7, color: '#FFC933' },
  ].filter((s) => s.cy < totalHeight);

  return (
    <svg
      viewBox={`0 0 ${w} ${totalHeight}`}
      preserveAspectRatio="none"
      className="absolute inset-0 w-full h-full pointer-events-none select-none z-0"
      aria-hidden="true"
    >
      {pathD && (
        <>
          {/* Outer Soft Peach ribbon (72px) */}
          <path
            d={pathD}
            fill="none"
            stroke="#FFEBD6"
            strokeWidth={72}
            strokeLinecap="round"
            strokeLinejoin="round"
          />
          {/* Inner crisp white dashed centerline (4px) */}
          <path
            d={pathD}
            fill="none"
            stroke="#FFFFFF"
            strokeWidth={4}
            strokeLinecap="round"
            strokeDasharray="18 16"
          />
        </>
      )}

      {/* Flanking 4-point sparkles */}
      {sparkles.map((sp, idx) => {
        const d = `M ${sp.cx} ${sp.cy - sp.r} Q ${sp.cx} ${sp.cy} ${sp.cx + sp.r} ${sp.cy} Q ${sp.cx} ${sp.cy} ${sp.cx} ${sp.cy + sp.r} Q ${sp.cx} ${sp.cy} ${sp.cx - sp.r} ${sp.cy} Q ${sp.cx} ${sp.cy} ${sp.cx} ${sp.cy - sp.r} Z`;
        return <path key={idx} d={d} fill={sp.color} />;
      })}
    </svg>
  );
};

/**
 * 1-to-1 port of CleanStageNode active ring from CleanWindingPathComponents.kt:
 * - White circle base
 * - Dashed gold ring (#FFC933, 3.5px) for remaining parts
 * - Solid Halo Orange (#FF7A1A, 4.5px, round cap) progress arc starting at -90deg
 */
const ActiveNodeRing: React.FC<{ progressFraction: number }> = ({ progressFraction }) => {
  const clamped = Math.max(0, Math.min(1, progressFraction));
  const size = 92;
  const r = size * 0.46;
  const circumference = 2 * Math.PI * r;
  const solidLength = circumference * clamped;

  return (
    <svg
      width={size}
      height={size}
      viewBox={`0 0 ${size} ${size}`}
      className="absolute inset-0 pointer-events-none"
      aria-hidden="true"
    >
      <circle cx={size / 2} cy={size / 2} r={r} fill="#FFFFFF" />
      <circle
        cx={size / 2}
        cy={size / 2}
        r={r}
        fill="none"
        stroke="#FFC933"
        strokeWidth={3.5}
        strokeDasharray="13 8"
        transform={`rotate(-90 ${size / 2} ${size / 2})`}
      />
      {clamped > 0 && (
        <circle
          cx={size / 2}
          cy={size / 2}
          r={r}
          fill="none"
          stroke="#FF7A1A"
          strokeWidth={4.5}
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

  // Single globally active stage (first incomplete stage); never unlocks next stage early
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
        if (isActive) foundActive = true;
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
    <div className="w-full pb-20 pt-2 space-y-6">
      {units.map((unit, unitIdx) => {
        const totalStages = unit.stages.length;
        const completedStages = unit.stages.filter(
          (s) => stageStates.get(`${unit.unitNumber}:${s.stageId}`)?.isCompleted
        ).length;

        const containerHeight = totalStages * CLEAN_NODE_ROW_HEIGHT;
        const mascotSrc =
          unitIdx % 2 === 0
            ? '/images/mascot_red_panda.png'
            : '/images/mascot_red_panda_branch.png';
        // Place mascot opposite the node's X fraction so it NEVER overlaps any node:
        // Row 0 has xFrac=0.74 (right) -> mascot on left; Row 1 has xFrac=0.28 (left) -> mascot on right.
        const mascotRowIdx = totalStages > 1 && unitIdx % 2 === 1 ? 1 : 0;
        const mascotRowXFrac = CLEAN_PATH_X_FRACTIONS[mascotRowIdx % CLEAN_PATH_X_FRACTIONS.length];
        const mascotOnLeft = mascotRowXFrac >= 0.5;
        const mascotTopPx = mascotRowIdx * CLEAN_NODE_ROW_HEIGHT + 4;

        return (
          <section
            key={unit.unitId}
            data-unit-number={unit.unitNumber}
            className="relative w-full"
          >
            {/* Slim CleanChapterPillHeader for Bab 2+ (exact 1-to-1 APK) */}
            {unitIdx > 0 && (
              <div className="flex items-center gap-2.5 px-5 py-2 mb-2">
                <span className="shrink-0 px-2.5 py-1 rounded-[12px] bg-[#25B5BD] text-white text-[11px] font-extrabold tracking-wide">
                  BAB {unit.unitNumber}
                </span>
                <h3 className="flex-1 min-w-0 truncate text-[15.5px] font-extrabold text-[#2E140B]">
                  {unit.title}
                </h3>
                <span className="shrink-0 px-2.5 py-0.5 rounded-[12px] bg-[#FFEBD6] text-[#FF7A1A] text-[11.5px] font-extrabold">
                  {completedStages}/{totalStages}
                </span>
              </div>
            )}

            {/* Winding Path Canvas + Positioned Nodes + Red Panda Mascot */}
            <div
              className="relative w-full max-w-[440px] mx-auto"
              style={{ height: `${containerHeight}px` }}
            >
              {/* 1-to-1 Soft Peach Winding Ribbon + White Dashed Centerline + Sparkles */}
              <CleanWindingPathSvg nodeCount={totalStages} />

              {/* Expressive Red Panda Mascot (120px, NO circle frame!) guaranteed opposite node X */}
              <div
                className={`absolute pointer-events-none select-none z-10 ${
                  mascotOnLeft ? 'left-[4%]' : 'right-[4%]'
                }`}
                style={{ top: `${mascotTopPx}px` }}
              >
                <img
                  src={mascotSrc}
                  alt="Maskot Red Panda HaloHanzi"
                  className="w-[104px] h-[104px] sm:w-[120px] sm:h-[120px] object-contain drop-shadow-sm"
                  loading="lazy"
                />
              </div>

              {/* Stage Nodes centered 100% on the exact winding path coordinates */}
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

                const xFrac = CLEAN_PATH_X_FRACTIONS[stageIdx % CLEAN_PATH_X_FRACTIONS.length];
                const centerY = stageIdx * CLEAN_NODE_ROW_HEIGHT + CLEAN_NODE_ROW_HEIGHT * 0.5;
                const { Icon: StageCategoryIcon, category: stageCategory } = getStageMeta(
                  stageIdx,
                  totalStages,
                  stage.stageId
                );
                const isPopoverOpen = selectedNodeKey === key;

                const isContinuing = st.completedCount > 0 && st.completedCount < st.maxParts;
                const currentPartDisplay = Math.min(st.completedCount + 1, st.maxParts);
                const calloutOnLeft = xFrac > 0.5;
                const popupButtonText = st.isCompleted ? 'ULANGI' : 'MULAI';
                const popupProgressText = `${st.isCompleted ? st.maxParts : currentPartDisplay}/${st.maxParts}`;

                return (
                  <div
                    key={key}
                    className={`absolute -translate-x-1/2 -translate-y-1/2 ${isPopoverOpen ? 'z-50' : 'z-20'}`}
                    style={{
                      left: `${xFrac * 100}%`,
                      top: `${centerY}px`,
                    }}
                  >
                    {/* CleanActiveStartCallout beside the active gold node */}
                    {st.isActive && (
                      <button
                        type="button"
                        onClick={() => setSelectedNodeKey(isPopoverOpen ? null : key)}
                        className={`absolute top-1/2 -translate-y-1/2 z-20 whitespace-nowrap bg-white border-[1.2px] border-[#FFEBD6] rounded-[16px] px-[13px] py-[8px] shadow-[0_4px_12px_rgba(46,20,11,0.10)] hover:shadow-md transition-all text-left ${
                          calloutOnLeft ? 'right-[100px]' : 'left-[100px]'
                        }`}
                      >
                        <div className="text-[12px] font-extrabold text-[#FF7A1A] leading-tight">
                          {isContinuing ? 'LANJUT' : 'MULAI'}
                        </div>
                        <div className="text-[11.5px] font-medium text-[#6B7280] leading-tight mt-0.5">
                          {isContinuing
                            ? `Tahap ${stageIdx + 1} · Bagian ${currentPartDisplay}/${st.maxParts}`
                            : `Tahap ${stageIdx + 1} · 5 mnt`}
                        </div>
                      </button>
                    )}

                    {/* CleanStageNode — 100% parity with CleanWindingPathComponents.kt */}
                    {st.isActive ? (
                      <button
                        type="button"
                        onClick={() => setSelectedNodeKey(isPopoverOpen ? null : key)}
                        aria-label={`Tahap ${stageIdx + 1}: ${stage.title}`}
                        className="relative w-[92px] h-[92px] rounded-full flex items-center justify-center cursor-pointer active:scale-95 transition-transform"
                      >
                        <ActiveNodeRing progressFraction={st.progressFraction} />
                        {/* 74px Sunny Yellow inner circle with MascotYellowDark (#E5A910) 3D lip + Halo Orange Star */}
                        <div className="relative w-[74px] h-[74px] rounded-full bg-[#E5A910] shadow-[0_6px_14px_rgba(255,201,51,0.45)] flex items-start justify-center">
                          <div className="w-full h-[70px] rounded-full bg-[#FFC933] flex items-center justify-center">
                            <Star className="w-9 h-9 text-[#FF7A1A] fill-[#FF7A1A]" />
                          </div>
                        </div>
                      </button>
                    ) : st.isCompleted ? (
                      <button
                        type="button"
                        onClick={() => setSelectedNodeKey(isPopoverOpen ? null : key)}
                        aria-label={`Tahap ${stageIdx + 1}: ${stage.title} (Selesai)`}
                        className="relative w-[74px] h-[74px] rounded-full bg-[#E06008] shadow-[0_6px_14px_rgba(255,122,26,0.35)] flex items-start justify-center cursor-pointer active:scale-95 transition-transform"
                      >
                        <div className="w-full h-[70px] rounded-full bg-[#FF7A1A] flex items-center justify-center">
                          <Check className="w-8 h-8 text-white stroke-[3]" />
                        </div>
                      </button>
                    ) : (
                      <button
                        type="button"
                        disabled
                        aria-label={`Tahap ${stageIdx + 1}: ${stage.title} (Terkunci)`}
                        className="relative w-[74px] h-[74px] rounded-full bg-[#D1D5DB] shadow-[0_3px_6px_rgba(0,0,0,0.08)] flex items-start justify-center cursor-not-allowed"
                      >
                        <div className="w-full h-[70px] rounded-full bg-[#E5E7EB] flex items-center justify-center">
                          <StageCategoryIcon className="w-[30px] h-[30px] text-[#9CA3AF] stroke-[2]" />
                        </div>
                      </button>
                    )}

                    {/* 1-to-1 GoldenStagePopup from GoldenStagePopup.kt */}
                    {isPopoverOpen && !st.isLocked && (
                      <>
                        {/* Click-outside backdrop */}
                        <div
                          className="fixed inset-0 z-30"
                          onClick={() => setSelectedNodeKey(null)}
                          aria-hidden="true"
                        />
                        <div
                          className="absolute top-[90px] z-40 w-[332px] max-w-[calc(100vw-32px)]"
                          style={{
                            left: xFrac >= 0.5 ? 'auto' : '-28px',
                            right: xFrac >= 0.5 ? '-28px' : 'auto',
                          }}
                        >
                          {/* Crisp upward triangle pointer notch aligned to the tapped node */}
                          <div
                            className="relative h-[10px] w-full"
                            aria-hidden="true"
                          >
                            <svg
                              width="22"
                              height="11"
                              viewBox="0 0 22 11"
                              className="absolute top-0"
                              style={{
                                left: xFrac >= 0.5 ? 'auto' : '60px',
                                right: xFrac >= 0.5 ? '60px' : 'auto',
                              }}
                            >
                              <path d="M11 0 L0 11 L22 11 Z" fill="#FFFFFF" />
                              <path
                                d="M0 11 L11 0 L22 11"
                                fill="none"
                                stroke="#FFE0BD"
                                strokeWidth="1.6"
                              />
                            </svg>
                          </div>

                          {/* Clean HaloHanzi White Popover Card (rounded-[24px], #FFE0BD border) */}
                          <div className="w-full rounded-[24px] bg-white border-[1.5px] border-[#FFE0BD] p-4 shadow-[0_10px_24px_rgba(46,20,11,0.12)] text-left">
                            {/* Header Row: 46px Soft Yellow Circle Icon + Peach Category Pill + Stage Title */}
                            <div className="flex items-center gap-3">
                              <div className="w-[46px] h-[46px] rounded-full bg-[#FFEFB5] flex items-center justify-center shrink-0">
                                <StageCategoryIcon className="w-[22px] h-[22px] text-[#FF7A1A] stroke-[2.2]" />
                              </div>

                              <div className="min-w-0 flex-1">
                                <span className="inline-block rounded-[8px] bg-[#FFF4E6] px-2 py-0.5 text-[10.5px] font-extrabold tracking-[0.6px] uppercase text-[#FF7A1A]">
                                  {stageCategory}
                                </span>
                                <h4 className="mt-1 text-[18px] font-extrabold text-[#2E140B] leading-snug line-clamp-2">
                                  {stage.title}
                                </h4>
                              </div>
                            </div>

                            {/* Action Row: Halo Orange Pill MULAI/ULANGI Button + Warm Peach Progress Badge */}
                            <div className="mt-3.5 flex items-center gap-2.5">
                              <button
                                type="button"
                                onClick={() => {
                                  setSelectedNodeKey(null);
                                  onStartPart(unit.unitNumber, stage.stageId, st.nextPartId);
                                }}
                                className="flex-1 h-[48px] rounded-full bg-[#FF7A1A] hover:bg-[#F06D0D] text-white font-extrabold text-[15.5px] tracking-[0.7px] uppercase shadow-[0_3px_8px_rgba(255,122,26,0.28)] active:scale-[0.98] transition-all"
                              >
                                {popupButtonText}
                              </button>

                              <div className="w-[74px] h-[48px] rounded-full bg-[#FFF4E6] border-[1.2px] border-[#FFE0BD] flex items-center justify-center text-[15.5px] font-extrabold text-[#2E140B] shrink-0">
                                {popupProgressText}
                              </div>
                            </div>
                          </div>
                        </div>
                      </>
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
