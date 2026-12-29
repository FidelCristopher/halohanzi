import React, { useMemo, useState } from 'react';
import {
  BookOpen,
  Check,
  ChevronRight,
  Dumbbell,
  GraduationCap,
  Play,
  Shuffle,
  Sparkles,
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

interface IslandTheme {
  eraLabel: string;
  oceanDeep: string;
  oceanMid: string;
  oceanShallow: string;
  waveColor: string;
  shallowHalo: string;
  sandColor: string;
  landTop: string;
  landHighlight: string;
  cliffFront: string;
  cliffShadow: string;
  roadBorder: string;
  roadFill: string;
  roadDash: string;
  treeLight: string;
  treeDark: string;
  frameColor: string;
  rimColor: string;
  boardFaceColor: string;
  postColor: string;
  isDarkFace: boolean;
  nodeFace: string;
  nodeLip: string;
}

const ERA_THEMES: Record<number, IslandTheme> = {
  1: {
    eraLabel: 'ERA I · ALAM MURNI & FAJAR',
    oceanDeep: '#1E88C7',
    oceanMid: '#2EA3E0',
    oceanShallow: '#58C4F2',
    waveColor: 'rgba(255,255,255,0.22)',
    shallowHalo: '#7CE4F5',
    sandColor: '#F5DFB0',
    landTop: '#74C947',
    landHighlight: '#9BE066',
    cliffFront: '#C89B5B',
    cliffShadow: '#9B723A',
    roadBorder: '#C7A972',
    roadFill: '#F7E7C4',
    roadDash: '#D9BC84',
    treeLight: '#49B638',
    treeDark: '#2E8A2A',
    frameColor: '#3BA338',
    rimColor: '#256F26',
    boardFaceColor: '#F6FDEA',
    postColor: '#7D4B22',
    isDarkFace: false,
    nodeFace: '#58CC02',
    nodeLip: '#3E9A00',
  },
  2: {
    eraLabel: 'ERA II · PERADABAN PURBA',
    oceanDeep: '#187B8C',
    oceanMid: '#2498AB',
    oceanShallow: '#48BDC9',
    waveColor: 'rgba(255,255,255,0.20)',
    shallowHalo: '#82E6E2',
    sandColor: '#F1D8A8',
    landTop: '#56B87A',
    landHighlight: '#7FD49B',
    cliffFront: '#A98456',
    cliffShadow: '#7A5B36',
    roadBorder: '#B99867',
    roadFill: '#F2E2BE',
    roadDash: '#CCA972',
    treeLight: '#36A162',
    treeDark: '#227545',
    frameColor: '#2D9C6C',
    rimColor: '#1B6B48',
    boardFaceColor: '#EFFBF4',
    postColor: '#3E9E58',
    isDarkFace: false,
    nodeFace: '#2EB872',
    nodeLip: '#1D844E',
  },
  3: {
    eraLabel: 'ERA III · KEAJAIBAN KLASIK',
    oceanDeep: '#1A6DA8',
    oceanMid: '#2989C9',
    oceanShallow: '#58B1E6',
    waveColor: 'rgba(255,255,255,0.22)',
    shallowHalo: '#8CD8FA',
    sandColor: '#F3DFBA',
    landTop: '#7EC45C',
    landHighlight: '#A6DF84',
    cliffFront: '#B6895B',
    cliffShadow: '#855E38',
    roadBorder: '#C79F70',
    roadFill: '#F8E9CE',
    roadDash: '#DAB382',
    treeLight: '#E87A9A',
    treeDark: '#BD4B6F',
    frameColor: '#C83E37',
    rimColor: '#8B211C',
    boardFaceColor: '#FFF7F2',
    postColor: '#9E211E',
    isDarkFace: false,
    nodeFace: '#1CB0F6',
    nodeLip: '#117EB3',
  },
  4: {
    eraLabel: 'ERA IV · MARITIM & STEAMPUNK',
    oceanDeep: '#203E72',
    oceanMid: '#2C5696',
    oceanShallow: '#497BBF',
    waveColor: 'rgba(255,255,255,0.16)',
    shallowHalo: '#7EB3EB',
    sandColor: '#DEC293',
    landTop: '#6AA86D',
    landHighlight: '#8EC78F',
    cliffFront: '#8F6A47',
    cliffShadow: '#614328',
    roadBorder: '#9D7B52',
    roadFill: '#E9D6B5',
    roadDash: '#C2A072',
    treeLight: '#4A8E59',
    treeDark: '#2F653D',
    frameColor: '#D48A3B',
    rimColor: '#8C5219',
    boardFaceColor: '#1E2D45',
    postColor: '#9E5A27',
    isDarkFace: true,
    nodeFace: '#E69A2E',
    nodeLip: '#A66912',
  },
  5: {
    eraLabel: 'ERA V · METROPOLIS FUTURISTIK',
    oceanDeep: '#1B2554',
    oceanMid: '#283878',
    oceanShallow: '#3F56A6',
    waveColor: 'rgba(125,211,252,0.18)',
    shallowHalo: '#60D2F7',
    sandColor: '#8EA8D6',
    landTop: '#3C7A9E',
    landHighlight: '#5AA0C4',
    cliffFront: '#384D7A',
    cliffShadow: '#233254',
    roadBorder: '#47A3C9',
    roadFill: '#CBEBF7',
    roadDash: '#72CBE8',
    treeLight: '#34D399',
    treeDark: '#059669',
    frameColor: '#38BDF8',
    rimColor: '#0284C7',
    boardFaceColor: '#0F1B33',
    postColor: '#0EA5E9',
    isDarkFace: true,
    nodeFace: '#38BDF8',
    nodeLip: '#0369A1',
  },
  6: {
    eraLabel: 'ERA VI · MITOLOGI & KOSMOS',
    oceanDeep: '#2A1854',
    oceanMid: '#43257E',
    oceanShallow: '#653BA8',
    waveColor: 'rgba(216,180,254,0.18)',
    shallowHalo: '#C084FC',
    sandColor: '#D4B8F0',
    landTop: '#6A4C9C',
    landHighlight: '#8B6BC2',
    cliffFront: '#4B3278',
    cliffShadow: '#2E1C52',
    roadBorder: '#B78EF2',
    roadFill: '#EFE3FF',
    roadDash: '#C8A5FA',
    treeLight: '#F472B6',
    treeDark: '#BE185D',
    frameColor: '#A855F7',
    rimColor: '#6B21A8',
    boardFaceColor: '#1B1136',
    postColor: '#4C3385',
    isDarkFace: true,
    nodeFace: '#A855F7',
    nodeLip: '#7E22CE',
  },
};

/** Generate an organic sculpted SVG island path matching APK IslandCoastShape */
function buildOrganicIslandPath(
  cx: number,
  cy: number,
  rx: number,
  ry: number,
  seed: number,
  shapeVariant: number
): string {
  const steps = 48;
  const pts: [number, number][] = [];
  for (let i = 0; i < steps; i++) {
    const a = (i / steps) * Math.PI * 2;
    let mul = 1;
    switch (shapeVariant % 6) {
      case 0:
        mul = 1 + 0.07 * Math.sin(a * 3 + seed) + 0.04 * Math.cos(a * 5 - seed);
        break;
      case 1:
        mul = 1 + 0.11 * Math.cos(a - seed) - 0.08 * Math.cos(a * 2 - seed) + 0.04 * Math.sin(a * 3);
        break;
      case 2:
        mul = 1 + 0.08 * Math.sin(a * 4 + seed) + 0.04 * Math.cos(a * 2);
        break;
      case 3:
        mul = 1 + 0.09 * Math.sin(a * 2 + seed) + 0.05 * Math.cos(a * 3 - seed);
        break;
      case 4:
        mul = 1 + 0.08 * Math.cos(a * 3 + seed) + 0.04 * Math.sin(a * 5);
        break;
      default:
        mul = 1 + 0.06 * Math.sin(a * 2 - seed) + 0.06 * Math.cos(a * 4 + seed);
        break;
    }
    pts.push([cx + Math.cos(a) * rx * mul, cy + Math.sin(a) * ry * mul]);
  }
  return (
    pts
      .map(([x, y], i) => `${i === 0 ? 'M' : 'L'} ${x.toFixed(1)} ${y.toFixed(1)}`)
      .join(' ') + ' Z'
  );
}

function getStageIcon(idx: number, total: number, isCompleted: boolean) {
  if (isCompleted) return <Check className="w-7 h-7 stroke-[3.2]" />;
  if (idx === total - 1) return <Trophy className="w-6 h-6" />;
  const mod = idx % 4;
  if (mod === 0) return <GraduationCap className="w-7 h-7" />;
  if (mod === 1) return <Dumbbell className="w-6 h-6" />;
  if (mod === 2) return <Shuffle className="w-6 h-6" />;
  return <BookOpen className="w-6 h-6" />;
}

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

  const theme = ERA_THEMES[hskLevel] || ERA_THEMES[1];

  return (
    <div
      className="min-h-screen w-full relative overflow-x-hidden pb-28"
      style={{
        background: `linear-gradient(180deg, ${theme.oceanShallow} 0%, ${theme.oceanMid} 35%, ${theme.oceanDeep} 100%)`,
      }}
    >
      {/* Full-bleed repeating SVG ocean wave ripples */}
      <svg
        className="pointer-events-none fixed inset-0 w-full h-full opacity-45"
        xmlns="http://www.w3.org/2000/svg"
      >
        <defs>
          <pattern id="ocean-ripples" width="160" height="90" patternUnits="userSpaceOnUse">
            <path
              d="M 10 25 Q 35 15 60 25 T 110 25"
              fill="none"
              stroke={theme.waveColor}
              strokeWidth="3"
              strokeLinecap="round"
            />
            <path
              d="M 70 68 Q 95 58 120 68 T 160 68"
              fill="none"
              stroke={theme.waveColor}
              strokeWidth="2.5"
              strokeLinecap="round"
            />
          </pattern>
        </defs>
        <rect width="100%" height="100%" fill="url(#ocean-ripples)" />
      </svg>

      {/* Era Banner Pill */}
      <div className="relative z-10 max-w-2xl mx-auto px-4 pt-5 pb-2 flex justify-center">
        <span className="px-4 py-1.5 rounded-full text-[11px] font-extrabold tracking-widest uppercase text-white/95 bg-slate-950/25 backdrop-blur-sm border border-white/20 shadow-sm">
          {theme.eraLabel}
        </span>
      </div>

      {/* Centered Responsive Archipelago Column */}
      <div className="relative z-10 max-w-xl mx-auto px-3 sm:px-6 pt-2 space-y-12">
        {units.map((unit) => (
          <ChapterIslandSection
            key={unit.unitId}
            unit={unit}
            theme={theme}
            completedParts={completedParts}
            onSelectStage={(stage) => {
              if (stage.partIds.length <= 1) {
                onStartPart(unit.unitNumber, stage.stageId, stage.partIds[0] || 'part1');
              } else {
                setSelectedStage({ unit, stage });
              }
            }}
          />
        ))}
      </div>

      {/* Part Selector Modal */}
      {selectedStage && (
        <div
          className="fixed inset-0 z-50 bg-slate-950/55 backdrop-blur-xs flex items-end sm:items-center justify-center p-4"
          onClick={() => setSelectedStage(null)}
        >
          <div
            className="bg-white rounded-3xl w-full max-w-md p-6 shadow-2xl border border-slate-200"
            onClick={(e) => e.stopPropagation()}
          >
            <p className="text-xs font-extrabold uppercase tracking-wider text-emerald-600">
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
                        {isDone ? (
                          <Check className="w-4 h-4 stroke-[3]" />
                        ) : (
                          <Play className="w-4 h-4 fill-white" />
                        )}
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

interface ChapterIslandSectionProps {
  unit: UnitIndexItem;
  theme: IslandTheme;
  completedParts: Set<string>;
  onSelectStage: (stage: StageSummary) => void;
}

const ChapterIslandSection: React.FC<ChapterIslandSectionProps> = ({
  unit,
  theme,
  completedParts,
  onSelectStage,
}) => {
  const totalParts = unit.stages.reduce((acc, s) => acc + Math.max(1, s.partIds.length), 0);
  const doneParts = unit.stages.reduce(
    (acc, s) =>
      acc +
      s.partIds.filter((pid) => completedParts.has(`${unit.unitNumber}:${s.stageId}:${pid}`)).length,
    0
  );
  const isUnitDone = totalParts > 0 && doneParts >= totalParts;

  // Compute proportional island height & SVG organic paths
  const nodeCount = Math.max(1, unit.stages.length);
  const svgW = 420;
  const svgH = Math.max(380, nodeCount * 118 + 120);
  const cx = svgW / 2;
  const cy = svgH / 2 + 12;
  const rx = 186;
  const ry = svgH * 0.44;
  const seed = unit.unitNumber * 1.37;

  const { haloPath, foamPath, cliffPath, sandPath, landPath, highlightPath, nodeCoords, roadPath } =
    useMemo(() => {
      const v = unit.unitNumber;
      const halo = buildOrganicIslandPath(cx, cy + 8, rx + 20, ry + 18, seed, v);
      const foam = buildOrganicIslandPath(cx, cy + 4, rx + 10, ry + 9, seed, v);
      const cliff = buildOrganicIslandPath(cx, cy + 16, rx + 2, ry + 2, seed, v);
      const sand = buildOrganicIslandPath(cx, cy + 2, rx + 2, ry + 2, seed, v);
      const land = buildOrganicIslandPath(cx, cy - 2, rx - 10, ry - 10, seed, v);
      const hi = buildOrganicIslandPath(cx - 8, cy - 10, rx - 46, ry - 44, seed + 0.5, v);

      // S-curve coordinates for stage nodes inside the island
      const coords = unit.stages.map((_, i) => {
        const y = 96 + i * 112;
        const xOffset = Math.sin(i * 1.15 + (unit.unitNumber % 2) * 0.8) * 68;
        return { x: cx + xOffset, y };
      });

      let road = '';
      if (coords.length > 1) {
        road = `M ${coords[0].x} ${coords[0].y}`;
        for (let i = 1; i < coords.length; i++) {
          const prev = coords[i - 1];
          const curr = coords[i];
          const midY = (prev.y + curr.y) / 2;
          road += ` C ${prev.x} ${midY}, ${curr.x} ${midY}, ${curr.x} ${curr.y}`;
        }
      }

      return {
        haloPath: halo,
        foamPath: foam,
        cliffPath: cliff,
        sandPath: sand,
        landPath: land,
        highlightPath: hi,
        nodeCoords: coords,
        roadPath: road,
      };
    }, [cx, cy, rx, ry, seed, unit.unitNumber, unit.stages]);

  return (
    <section className="relative flex flex-col items-center">
      {/* 3D IslandChapterSignboard with Dual Support Posts planted into the island */}
      <div className="relative z-20 w-[86%] sm:w-[78%] -mb-7">
        <div
          className="rounded-2xl p-1 shadow-xl"
          style={{
            backgroundColor: theme.rimColor,
            boxShadow: `0 6px 0 ${theme.rimColor}, 0 12px 24px rgba(0,0,0,0.22)`,
          }}
        >
          <div
            className="rounded-[14px] p-1"
            style={{ backgroundColor: theme.frameColor }}
          >
            <div
              className="rounded-[10px] px-4 py-3 text-center"
              style={{ backgroundColor: theme.boardFaceColor }}
            >
              <div className="flex items-center justify-center gap-2">
                <span
                  className="text-[11px] font-extrabold uppercase tracking-wider px-2.5 py-0.5 rounded-full"
                  style={{
                    backgroundColor: theme.isDarkFace
                      ? 'rgba(255,255,255,0.14)'
                      : `${theme.frameColor}24`,
                    color: theme.isDarkFace ? '#FDE68A' : theme.rimColor,
                  }}
                >
                  Bab {unit.unitNumber} · HSK {unit.hskLevel}
                </span>
                <span
                  className="text-[11px] font-extrabold inline-flex items-center gap-1"
                  style={{ color: theme.isDarkFace ? '#E2E8F0' : '#475569' }}
                >
                  {isUnitDone ? (
                    <>
                      <Trophy className="w-3.5 h-3.5 text-amber-400" />
                      Selesai
                    </>
                  ) : (
                    <>
                      <Sparkles className="w-3.5 h-3.5 text-amber-500" />
                      {doneParts}/{totalParts}
                    </>
                  )}
                </span>
              </div>
              <h2
                className="text-base sm:text-lg font-extrabold mt-1 leading-snug"
                style={{ color: theme.isDarkFace ? '#FFFFFF' : '#0F172A' }}
              >
                {unit.title}
              </h2>
              {unit.subtitle && (
                <p
                  className="text-xs mt-0.5 line-clamp-1"
                  style={{ color: theme.isDarkFace ? '#CBD5E1' : '#475569' }}
                >
                  {unit.subtitle}
                </p>
              )}
            </div>
          </div>
        </div>
        {/* Dual wooden/biome support posts */}
        <div className="flex justify-between px-12 -mt-0.5">
          <div
            className="w-3.5 h-7 rounded-b-md shadow-inner"
            style={{ backgroundColor: theme.postColor }}
          />
          <div
            className="w-3.5 h-7 rounded-b-md shadow-inner"
            style={{ backgroundColor: theme.postColor }}
          />
        </div>
      </div>

      {/* Organic 2.5D Sculpted Island + Winding Road + 3D Stage Nodes */}
      <div className="relative w-full" style={{ height: `${svgH}px` }}>
        <svg
          viewBox={`0 0 ${svgW} ${svgH}`}
          preserveAspectRatio="none"
          className="absolute inset-0 w-full h-full drop-shadow-xl"
        >
          {/* Shallow water turquoise halo */}
          <path d={haloPath} fill={theme.shallowHalo} opacity="0.35" />
          {/* White surf foam */}
          <path d={foamPath} fill="#FFFFFF" opacity="0.45" />
          {/* 2.5D Cliff extrusion */}
          <path d={cliffPath} fill={theme.cliffShadow} />
          <path d={sandPath} fill={theme.sandColor} />
          {/* Main green/biome island top */}
          <path d={landPath} fill={theme.landTop} />
          {/* Inner highland highlight */}
          <path d={highlightPath} fill={theme.landHighlight} opacity="0.65" />

          {/* Decorative trees inside the island */}
          {[
            { x: cx - 125, y: cy - ry * 0.42, r: 16 },
            { x: cx + 128, y: cy - ry * 0.28, r: 14 },
            { x: cx - 118, y: cy + ry * 0.35, r: 15 },
            { x: cx + 120, y: cy + ry * 0.4, r: 17 },
          ].map((t, i) => (
            <g key={i}>
              <ellipse cx={t.x} cy={t.y + t.r * 0.85} rx={t.r * 0.7} ry={t.r * 0.35} fill="rgba(0,0,0,0.14)" />
              <circle cx={t.x} cy={t.y} r={t.r} fill={theme.treeDark} />
              <circle cx={t.x - 3} cy={t.y - 4} r={t.r * 0.72} fill={theme.treeLight} />
            </g>
          ))}

          {/* S-curve stepping stone road */}
          {roadPath && (
            <>
              <path
                d={roadPath}
                fill="none"
                stroke={theme.roadBorder}
                strokeWidth="22"
                strokeLinecap="round"
              />
              <path
                d={roadPath}
                fill="none"
                stroke={theme.roadFill}
                strokeWidth="16"
                strokeLinecap="round"
              />
              <path
                d={roadPath}
                fill="none"
                stroke={theme.roadDash}
                strokeWidth="3"
                strokeDasharray="8 10"
                strokeLinecap="round"
              />
            </>
          )}
        </svg>

        {/* Interactive 3D Stage Nodes overlaid at exact S-curve coordinates */}
        {unit.stages.map((stage, i) => {
          const coord = nodeCoords[i];
          const stageDoneCount = stage.partIds.filter((pid) =>
            completedParts.has(`${unit.unitNumber}:${stage.stageId}:${pid}`)
          ).length;
          const stageTotal = Math.max(1, stage.partIds.length);
          const stageCompleted = stageDoneCount >= stageTotal;
          const leftPct = (coord.x / svgW) * 100;
          const topPx = coord.y;

          return (
            <div
              key={stage.stageId}
              className="absolute -translate-x-1/2 -translate-y-1/2 flex flex-col items-center z-10"
              style={{ left: `${leftPct}%`, top: `${topPx}px` }}
            >
              <button
                type="button"
                onClick={() => onSelectStage(stage)}
                className="group relative w-16 h-16 sm:w-[68px] sm:h-[68px] rounded-full flex items-center justify-center text-white active:translate-y-1 transition-transform"
                style={{
                  backgroundColor: stageCompleted ? '#FFC800' : theme.nodeFace,
                  boxShadow: stageCompleted
                    ? '0 6px 0 #CC9A00, 0 10px 18px rgba(0,0,0,0.22)'
                    : `0 6px 0 ${theme.nodeLip}, 0 10px 18px rgba(0,0,0,0.22)`,
                }}
              >
                {/* Top specular highlight */}
                <span className="pointer-events-none absolute top-1.5 left-3 right-3 h-2.5 rounded-full bg-white/30" />
                {getStageIcon(i, unit.stages.length, stageCompleted)}
                <span className="absolute -bottom-2 px-2 py-0.5 rounded-full bg-white text-slate-800 text-[10px] font-extrabold shadow border border-slate-200">
                  {stageDoneCount}/{stageTotal}
                </span>
              </button>
              <span className="mt-2.5 px-2.5 py-0.5 rounded-full bg-white/92 backdrop-blur-xs text-[11px] font-extrabold text-slate-800 shadow-sm border border-white/80 text-center max-w-[165px] truncate">
                {stage.title}
              </span>
            </div>
          );
        })}
      </div>
    </section>
  );
};
