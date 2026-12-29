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
import {
  EraIslandLandmarks,
  MiniCloudSvg,
  SailboatSvg,
  SeaRockSvg,
} from './IslandPropsSvg';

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

// ---------------------------------------------------------------------------
// 1-to-1 Port of IslandWorldMapComponents.kt (APK)
// ---------------------------------------------------------------------------

type IslandCoastShape =
  | 'CLASSIC_ROUND'
  | 'CRESCENT_COVE'
  | 'STAR_PENINSULA'
  | 'DIAGONAL_RIDGE'
  | 'FJORD_BAY'
  | 'TWIN_LOBED';

interface IslandBody {
  cx: number;
  cy: number;
  rx: number;
  ry: number;
  seed: number;
  cliffDepth: number;
  coastShape: IslandCoastShape;
  rotationRad: number;
}

/** Exact radiusMultiplier(angleRad) from IslandWorldMapComponents.kt */
function radiusMultiplier(body: IslandBody, angleRad: number): number {
  const { coastShape, seed } = body;
  switch (coastShape) {
    case 'CLASSIC_ROUND':
      return 1 + 0.08 * Math.sin(angleRad * 3 + seed) + 0.04 * Math.cos(angleRad * 5 - seed * 0.8);
    case 'CRESCENT_COVE':
      return Math.min(
        1.24,
        Math.max(
          0.72,
          1 +
            0.14 * Math.cos(angleRad - seed) -
            0.12 * Math.cos(angleRad * 2 - seed) +
            0.05 * Math.sin(angleRad * 3 + seed)
        )
      );
    case 'STAR_PENINSULA':
      return Math.min(
        1.24,
        Math.max(0.76, 1 + 0.16 * Math.sin(angleRad * 4 + seed) + 0.07 * Math.cos(angleRad * 3 - seed))
      );
    case 'DIAGONAL_RIDGE':
      return Math.min(
        1.22,
        Math.max(0.76, 1 + 0.16 * Math.cos(angleRad * 2 + seed) + 0.06 * Math.sin(angleRad * 3))
      );
    case 'FJORD_BAY':
      return Math.min(
        1.22,
        Math.max(0.72, 1 - 0.15 * Math.cos(angleRad * 2) + 0.11 * Math.sin(angleRad * 5 + seed))
      );
    case 'TWIN_LOBED':
      return Math.min(
        1.22,
        Math.max(0.76, 1 + 0.14 * Math.sin(angleRad * 2 + seed * 0.5) + 0.08 * Math.cos(angleRad * 4 - seed))
      );
  }
}

function boundaryPoint(
  body: IslandBody,
  angleRad: number,
  scaleX = 1,
  scaleY = 1,
  offsetY = 0
): { x: number; y: number } {
  const m = radiusMultiplier(body, angleRad);
  const lx = Math.cos(angleRad) * body.rx * scaleX * m;
  const ly = Math.sin(angleRad) * body.ry * scaleY * m;
  const cosR = Math.cos(body.rotationRad);
  const sinR = Math.sin(body.rotationRad);
  return {
    x: body.cx + (lx * cosR - ly * sinR),
    y: body.cy + offsetY + (lx * sinR + ly * cosR),
  };
}

function containsPoint(body: IslandBody, pt: { x: number; y: number }, marginScale = 1.02): boolean {
  const dx = pt.x - body.cx;
  const dy = pt.y - body.cy;
  const cosR = Math.cos(-body.rotationRad);
  const sinR = Math.sin(-body.rotationRad);
  const lx = dx * cosR - dy * sinR;
  const ly = dx * sinR + dy * cosR;
  const angle = Math.atan2(ly / body.ry, lx / body.rx);
  const m = radiusMultiplier(body, angle) * marginScale;
  const nx = lx / (body.rx * m);
  const ny = ly / (body.ry * m);
  return nx * nx + ny * ny <= 1;
}

function buildIslandSvgPath(body: IslandBody, scaleX = 1, scaleY = 1, offsetY = 0): string {
  const steps = 64;
  let d = '';
  for (let i = 0; i < steps; i++) {
    const a = (i / steps) * Math.PI * 2;
    const pt = boundaryPoint(body, a, scaleX, scaleY, offsetY);
    d += `${i === 0 ? 'M' : 'L'} ${pt.x.toFixed(1)} ${pt.y.toFixed(1)} `;
  }
  return `${d}Z`;
}

/** Exact ARCHIPELAGO_X_FRACTIONS from IslandWorldMapComponents.kt */
const ARCHIPELAGO_X_FRACTIONS = [0.58, 0.34, 0.52, 0.70, 0.36, 0.60, 0.48, 0.50];
const ARCHIPELAGO_NODE_ROW_HEIGHT = 116;
const ARCHIPELAGO_CHAPTER_TOP_MARGIN = 64;
const ARCHIPELAGO_CHAPTER_BOTTOM_MARGIN = 28;

/** Exact 6-sided vertical-pointy RoundedHexagonShape SVG path (0..100 viewBox) */
const ROUNDED_HEX_PATH = (() => {
  const cx = 50;
  const cy = 50;
  const rx = 47;
  const ry = 48;
  const verts = Array.from({ length: 6 }, (_, i) => {
    const a = ((-90 + i * 60) * Math.PI) / 180;
    return { x: cx + rx * Math.cos(a), y: cy + ry * Math.sin(a) };
  });
  const cf = 0.18;
  let d = '';
  for (let i = 0; i < 6; i++) {
    const prev = verts[(i + 5) % 6];
    const curr = verts[i];
    const next = verts[(i + 1) % 6];
    const sx = curr.x + (prev.x - curr.x) * cf;
    const sy = curr.y + (prev.y - curr.y) * cf;
    const ex = curr.x + (next.x - curr.x) * cf;
    const ey = curr.y + (next.y - curr.y) * cf;
    d += i === 0 ? `M ${sx.toFixed(1)} ${sy.toFixed(1)} ` : `L ${sx.toFixed(1)} ${sy.toFixed(1)} `;
    d += `Q ${curr.x.toFixed(1)} ${curr.y.toFixed(1)} ${ex.toFixed(1)} ${ey.toFixed(1)} `;
  }
  return `${d}Z`;
})();

interface IslandTheme {
  eraLabel: string;
  oceanDeep: string;
  oceanMid: string;
  oceanShallow: string;
  waveColor: string;
  shallowHalo: string;
  landHighlight: string;
  landTop: string;
  landPatch: string;
  landDark: string;
  cliffLight: string;
  cliffFront: string;
  cliffShadow: string;
  roadFill: string;
  roadBorder: string;
  roadDash: string;
  bridgeWood: string;
  bridgeRail: string;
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
    landHighlight: '#9CE368',
    landTop: '#76CA48',
    landPatch: '#64B83A',
    landDark: '#4D9B2A',
    cliffLight: '#D8AE6E',
    cliffFront: '#BC8C4B',
    cliffShadow: '#8B622D',
    roadFill: '#F7E7C4',
    roadBorder: '#C7A972',
    roadDash: '#D4B47B',
    bridgeWood: '#C98A4B',
    bridgeRail: '#8B5624',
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
    landHighlight: '#83D9A0',
    landTop: '#58BA7D',
    landPatch: '#45A368',
    landDark: '#318450',
    cliffLight: '#C49C6B',
    cliffFront: '#9F7A4D',
    cliffShadow: '#6F502D',
    roadFill: '#F2E2BE',
    roadBorder: '#B99867',
    roadDash: '#CCA972',
    bridgeWood: '#B57D46',
    bridgeRail: '#754921',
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
    landHighlight: '#A8E287',
    landTop: '#7EC45C',
    landPatch: '#69B048',
    landDark: '#519234',
    cliffLight: '#C99B6D',
    cliffFront: '#A97C50',
    cliffShadow: '#7A5430',
    roadFill: '#F8E9CE',
    roadBorder: '#C79F70',
    roadDash: '#DAB382',
    bridgeWood: '#C25B4A',
    bridgeRail: '#872D21',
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
    landHighlight: '#92CC94',
    landTop: '#6AA86D',
    landPatch: '#56915A',
    landDark: '#3E7342',
    cliffLight: '#A8815B',
    cliffFront: '#866240',
    cliffShadow: '#593D23',
    roadFill: '#E9D6B5',
    roadBorder: '#9D7B52',
    roadDash: '#C2A072',
    bridgeWood: '#A86B38',
    bridgeRail: '#6B3E18',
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
    landHighlight: '#62ABD0',
    landTop: '#3C7A9E',
    landPatch: '#2F6585',
    landDark: '#214D69',
    cliffLight: '#506A9E',
    cliffFront: '#384D7A',
    cliffShadow: '#233254',
    roadFill: '#CBEBF7',
    roadBorder: '#47A3C9',
    roadDash: '#72CBE8',
    bridgeWood: '#38BDF8',
    bridgeRail: '#0284C7',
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
    landHighlight: '#9272CA',
    landTop: '#6A4C9C',
    landPatch: '#563B85',
    landDark: '#412A69',
    cliffLight: '#644599',
    cliffFront: '#4B3278',
    cliffShadow: '#2E1C52',
    roadFill: '#EFE3FF',
    roadBorder: '#B78EF2',
    roadDash: '#C8A5FA',
    bridgeWood: '#A855F7',
    bridgeRail: '#6B21A8',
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
      <div className="relative z-10 max-w-md mx-auto px-4 pt-5 pb-2 flex justify-center">
        <span className="px-4 py-1.5 rounded-full text-[11px] font-extrabold tracking-widest uppercase text-white/95 bg-slate-950/25 backdrop-blur-sm border border-white/20 shadow-sm">
          {theme.eraLabel}
        </span>
      </div>

      {/* Centered Phone-Proportioned Archipelago Column inside Full-Bleed Ocean */}
      <div className="relative z-10 max-w-[420px] mx-auto pt-1 space-y-6">
        {units.map((unit, idx) => (
          <ChapterArchipelagoSection
            key={unit.unitId}
            unit={unit}
            theme={theme}
            hasPrevious={idx > 0}
            hasNext={idx < units.length - 1}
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

interface ChapterArchipelagoSectionProps {
  unit: UnitIndexItem;
  theme: IslandTheme;
  hasPrevious: boolean;
  hasNext: boolean;
  completedParts: Set<string>;
  onSelectStage: (stage: StageSummary) => void;
}

const ChapterArchipelagoSection: React.FC<ChapterArchipelagoSectionProps> = ({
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

  const w = 400;
  const safeNodeCount = Math.max(1, unit.stages.length);
  const h =
    ARCHIPELAGO_CHAPTER_TOP_MARGIN +
    safeNodeCount * ARCHIPELAGO_NODE_ROW_HEIGHT +
    ARCHIPELAGO_CHAPTER_BOTTOM_MARGIN;

  const { islands, nodePoints, roadSegments, bridgeSegments } = useMemo(() => {
    // 1. Exact node positions from ARCHIPELAGO_X_FRACTIONS
    const pts = unit.stages.map((_, i) => ({
      x: w * ARCHIPELAGO_X_FRACTIONS[i % ARCHIPELAGO_X_FRACTIONS.length],
      y: ARCHIPELAGO_CHAPTER_TOP_MARGIN + i * ARCHIPELAGO_NODE_ROW_HEIGHT + ARCHIPELAGO_NODE_ROW_HEIGHT * 0.5,
    }));

    // 2. Exact multi-island archipelago cluster from IslandWorldMapComponents.kt
    const signboardPromontory: IslandBody = {
      cx: w * 0.5,
      cy: 44,
      rx: w * 0.43,
      ry: 38,
      seed: unit.unitNumber * 0.9 + 0.3,
      cliffDepth: 18,
      coastShape: 'CLASSIC_ROUND',
      rotationRad: 0,
    };

    const upPts = pts.slice(0, Math.min(2, pts.length));
    const upperIsland: IslandBody = {
      cx: Math.min(w * 0.54, Math.max(w * 0.42, upPts.reduce((s, p) => s + p.x, 0) / upPts.length)),
      cy: upPts.reduce((s, p) => s + p.y, 0) / upPts.length,
      rx: w * 0.41,
      ry: ARCHIPELAGO_NODE_ROW_HEIGHT * 0.96,
      seed: unit.unitNumber * 1.1 + 0.4,
      cliffDepth: 24,
      coastShape: unit.unitNumber % 2 === 0 ? 'FJORD_BAY' : 'DIAGONAL_RIDGE',
      rotationRad: unit.unitNumber % 2 === 0 ? 0.08 : -0.14,
    };

    const sideIslet: IslandBody = {
      cx: unit.unitNumber % 2 === 0 ? w * 0.88 : w * 0.12,
      cy: ARCHIPELAGO_CHAPTER_TOP_MARGIN + ARCHIPELAGO_NODE_ROW_HEIGHT * 2.55,
      rx: w * 0.17,
      ry: ARCHIPELAGO_NODE_ROW_HEIGHT * 0.36,
      seed: unit.unitNumber * 1.9,
      cliffDepth: 19,
      coastShape: 'STAR_PENINSULA',
      rotationRad: 0,
    };

    const midIsland: IslandBody | null =
      safeNodeCount >= 4
        ? {
            cx: (pts[2].x + pts[3].x) / 2,
            cy: (pts[2].y + pts[3].y) / 2,
            rx: w * 0.36,
            ry: ARCHIPELAGO_NODE_ROW_HEIGHT * 0.94,
            seed: unit.unitNumber * 2.3,
            cliffDepth: 22,
            coastShape: 'TWIN_LOBED',
            rotationRad: 0.16,
          }
        : null;

    const lowerIsland: IslandBody | null =
      safeNodeCount >= 5
        ? (() => {
            const lowPts = pts.slice(4);
            return {
              cx: w * 0.48,
              cy: (lowPts[0].y + lowPts[lowPts.length - 1].y) / 2,
              rx: w * 0.44,
              ry:
                (lowPts[lowPts.length - 1].y - lowPts[0].y) / 2 +
                ARCHIPELAGO_NODE_ROW_HEIGHT * 0.58,
              seed: unit.unitNumber * 3.1,
              cliffDepth: 25,
              coastShape: 'CRESCENT_COVE' as IslandCoastShape,
              rotationRad: 0.1,
            };
          })()
        : null;

    const allIslands: IslandBody[] = [signboardPromontory, upperIsland, sideIslet];
    if (midIsland) allIslands.push(midIsland);
    if (lowerIsland) allIslands.push(lowerIsland);

    // 3. Separate land roads vs open-water wooden bridges
    const roads: string[] = [];
    const bridges: { p0: { x: number; y: number }; p1: { x: number; y: number } }[] = [];

    for (let i = 0; i < pts.length - 1; i++) {
      const p0 = pts[i];
      const p1 = pts[i + 1];
      const mid = { x: (p0.x + p1.x) / 2, y: (p0.y + p1.y) / 2 };
      const onLand = allIslands.some((isl) => containsPoint(isl, mid, 1.02));
      if (onLand) {
        const midY = (p0.y + p1.y) / 2;
        roads.push(`M ${p0.x} ${p0.y} C ${p0.x} ${midY}, ${p1.x} ${midY}, ${p1.x} ${p1.y}`);
      } else {
        bridges.push({ p0, p1 });
      }
    }

    return {
      islands: allIslands,
      nodePoints: pts,
      roadSegments: roads,
      bridgeSegments: bridges,
    };
  }, [unit.unitNumber, unit.stages, safeNodeCount]);

  return (
    <section className="relative flex flex-col items-center">
      {/* 3D IslandChapterSignboard planted into signboardPromontory */}
      <div className="relative z-20 w-[82%] -mb-10">
        <div
          className="rounded-2xl p-1"
          style={{
            backgroundColor: theme.rimColor,
            boxShadow: `0 6px 0 ${theme.rimColor}, 0 12px 22px rgba(0,0,0,0.22)`,
          }}
        >
          <div className="rounded-[13px] p-1" style={{ backgroundColor: theme.frameColor }}>
            <div
              className="rounded-[9px] px-4 py-2.5 text-center"
              style={{ backgroundColor: theme.boardFaceColor }}
            >
              <div className="flex items-center justify-center gap-2">
                <span
                  className="text-[10px] font-extrabold uppercase tracking-wider px-2.5 py-0.5 rounded-full"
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
                  className="text-[10px] font-extrabold inline-flex items-center gap-1"
                  style={{ color: theme.isDarkFace ? '#E2E8F0' : '#475569' }}
                >
                  {isUnitDone ? (
                    <>
                      <Trophy className="w-3 h-3 text-amber-400" />
                      Selesai
                    </>
                  ) : (
                    <>
                      <Sparkles className="w-3 h-3 text-amber-500" />
                      {doneParts}/{totalParts}
                    </>
                  )}
                </span>
              </div>
              <h2
                className="text-base font-extrabold mt-1 leading-snug"
                style={{ color: theme.isDarkFace ? '#FFFFFF' : '#0F172A' }}
              >
                {unit.title}
              </h2>
            </div>
          </div>
        </div>
        {/* Dual support posts */}
        <div className="flex justify-between px-12 -mt-0.5">
          <div className="w-3.5 h-8 rounded-b-md" style={{ backgroundColor: theme.postColor }} />
          <div className="w-3.5 h-8 rounded-b-md" style={{ backgroundColor: theme.postColor }} />
        </div>
      </div>

      {/* Exact 1-to-1 Multi-Island 2.5D Archipelago SVG */}
      <div className="relative w-full" style={{ height: `${h}px` }}>
        <svg viewBox={`0 0 ${w} ${h}`} className="absolute inset-0 w-full h-full">
          {/* 1. Render all 2.5D layered islands */}
          {islands.map((isl, idx) => (
            <g key={idx}>
              {/* Shallow water halo */}
              <path
                d={buildIslandSvgPath(isl, 1.12, 1.12, isl.cliffDepth * 0.45)}
                fill={theme.shallowHalo}
                opacity="0.34"
              />
              {/* Ocean foam ring */}
              <path
                d={buildIslandSvgPath(isl, 1.05, 1.05, isl.cliffDepth * 0.3)}
                fill="#FFFFFF"
                opacity="0.45"
              />
              {/* 2.5D Cliff shadow + front */}
              <path d={buildIslandSvgPath(isl, 1.0, 1.0, isl.cliffDepth)} fill={theme.cliffShadow} />
              <path
                d={buildIslandSvgPath(isl, 1.0, 1.0, isl.cliffDepth * 0.55)}
                fill={theme.cliffFront}
              />
              {/* Main land top + highland highlight */}
              <path d={buildIslandSvgPath(isl, 1.0, 1.0, 0)} fill={theme.landTop} />
              <path d={buildIslandSvgPath(isl, 0.82, 0.78, -4)} fill={theme.landHighlight} opacity="0.6" />
              {/* Rich Era-specific Landmarks + Micro-Terrain Details inside larger islands */}
              {isl.rx > 100 && (
                <EraIslandLandmarks
                  hskLevel={unit.hskLevel}
                  unitNumber={unit.unitNumber + idx}
                  cx={isl.cx}
                  cy={isl.cy}
                  rx={isl.rx}
                  ry={isl.ry}
                  treeLight={theme.treeLight}
                  treeDark={theme.treeDark}
                />
              )}
            </g>
          ))}

          {/* 1b. Ambient Sea Rocks, Sailboats & Floating Clouds */}
          <SeaRockSvg cx={32} cy={h * 0.32} r={14} />
          <SeaRockSvg cx={w - 30} cy={h * 0.68} r={13} />
          <SailboatSvg
            x={unit.unitNumber % 2 === 0 ? 44 : w - 46}
            y={h * 0.48}
            sailColor={theme.frameColor}
          />
          <MiniCloudSvg x={unit.unitNumber % 2 === 0 ? w - 60 : 62} y={76} scale={0.95} />
          <MiniCloudSvg x={unit.unitNumber % 2 === 0 ? 58 : w - 58} y={h * 0.78} scale={0.8} />

          {/* 2. Wooden bridges across open water */}
          {bridgeSegments.map((b, i) => (
            <g key={`br-${i}`}>
              <line
                x1={b.p0.x}
                y1={b.p0.y}
                x2={b.p1.x}
                y2={b.p1.y}
                stroke={theme.bridgeRail}
                strokeWidth="30"
                strokeLinecap="round"
              />
              <line
                x1={b.p0.x}
                y1={b.p0.y}
                x2={b.p1.x}
                y2={b.p1.y}
                stroke={theme.bridgeWood}
                strokeWidth="22"
                strokeDasharray="6 4"
              />
            </g>
          ))}

          {/* 3. Exact 4-layer cream serpentine road on land */}
          {roadSegments.map((d, i) => (
            <g key={`rd-${i}`}>
              <path d={d} fill="none" stroke="rgba(0,0,0,0.12)" strokeWidth="38" strokeLinecap="round" />
              <path d={d} fill="none" stroke={theme.roadBorder} strokeWidth="34" strokeLinecap="round" />
              <path d={d} fill="none" stroke={theme.roadFill} strokeWidth="28" strokeLinecap="round" />
              <path
                d={d}
                fill="none"
                stroke={theme.roadDash}
                strokeWidth="2.6"
                strokeDasharray="9 10"
                strokeLinecap="round"
                opacity="0.72"
              />
            </g>
          ))}
        </svg>

        {/* 4. Exact 6-sided Rounded Hexagon 3D Stage Nodes */}
        {unit.stages.map((stage, i) => {
          const pt = nodePoints[i];
          const stageDoneCount = stage.partIds.filter((pid) =>
            completedParts.has(`${unit.unitNumber}:${stage.stageId}:${pid}`)
          ).length;
          const stageTotal = Math.max(1, stage.partIds.length);
          const stageCompleted = stageDoneCount >= stageTotal;
          const faceColor = stageCompleted ? '#FFC800' : theme.nodeFace;
          const lipColor = stageCompleted ? '#CC9A00' : theme.nodeLip;

          return (
            <div
              key={stage.stageId}
              className="absolute -translate-x-1/2 -translate-y-1/2 flex flex-col items-center z-10"
              style={{ left: `${(pt.x / w) * 100}%`, top: `${pt.y}px` }}
            >
              <button
                type="button"
                onClick={() => onSelectStage(stage)}
                className="relative w-[70px] h-[74px] flex items-center justify-center active:translate-y-1 transition-transform"
              >
                <svg viewBox="0 0 100 108" className="absolute inset-0 w-full h-full drop-shadow-md">
                  {/* 3D Hexagon bottom lip */}
                  <path d={ROUNDED_HEX_PATH} transform="translate(0, 7)" fill={lipColor} />
                  {/* Hexagon face */}
                  <path d={ROUNDED_HEX_PATH} fill={faceColor} />
                  {/* Specular top rim */}
                  <path d={ROUNDED_HEX_PATH} fill="none" stroke="rgba(255,255,255,0.35)" strokeWidth="4" />
                </svg>
                <span className="relative z-10 text-white -mt-1">
                  {getStageIcon(i, unit.stages.length, stageCompleted)}
                </span>
                <span className="absolute -bottom-1.5 z-20 px-2 py-0.5 rounded-full bg-white text-slate-800 text-[10px] font-extrabold shadow border border-slate-200">
                  {stageDoneCount}/{stageTotal}
                </span>
              </button>
              <span className="mt-1.5 px-2.5 py-0.5 rounded-full bg-white/92 backdrop-blur-xs text-[11px] font-extrabold text-slate-800 shadow-sm border border-white/80 text-center max-w-[160px] truncate">
                {stage.title}
              </span>
            </div>
          );
        })}
      </div>
    </section>
  );
};
