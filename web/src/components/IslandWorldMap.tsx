import React, { useMemo, useState } from 'react';
import {
  BookOpen,
  Check,
  ChevronRight,
  Dumbbell,
  GraduationCap,
  Lock,
  Play,
  Shuffle,
  Trophy,
} from 'lucide-react';
import {
  BushSvg,
  EraIslandLandmarks,
  FlowerClusterSvg,
  MiniCloudSvg,
  PineTreeSvg,
  SailboatSvg,
  SeaRockSvg,
} from './IslandPropsSvg';
import { getExactEraOcean, getExactIslandTheme } from '../lib/islandThemes';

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

function getStageIcon(idx: number, total: number, isLocked: boolean) {
  if (isLocked) return <Lock className="w-6 h-6" />;
  if (idx === total - 1) return <Trophy className="w-6 h-6" />;
  const mod = idx % 4;
  if (mod === 0) return <GraduationCap className="w-7 h-7" />;
  if (mod === 1) return <Dumbbell className="w-6 h-6" />;
  if (mod === 2) return <Shuffle className="w-6 h-6" />;
  return <BookOpen className="w-6 h-6" />;
}

/** Exact shortStagePillLabel(node, nodeIdx) from HomeScreen.kt */
function shortStagePillLabel(stage: StageSummary, idx: number, total: number): string {
  if (idx === total - 1) return 'Review';
  if (idx % 4 === 3) return 'Cerita';
  const cleaned = stage.title
    .replace(/^(Tahap|Stage|Bab)\s*\d+\s*[:\-·]?\s*/i, '')
    .trim();
  if (cleaned.length > 0 && cleaned.length <= 13) return cleaned;
  return `Tahap ${idx + 1}`;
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
  const [openStageKey, setOpenStageKey] = useState<string | null>(null);

  const eraOcean = getExactEraOcean(hskLevel);

  return (
    <div
      className="min-h-screen w-full relative overflow-x-clip pb-28"
      style={{
        backgroundColor: eraOcean.oceanColor,
      }}
      onClick={() => setOpenStageKey(null)}
    >
      {/* Full-bleed repeating SVG ocean wave ripples matching APK oceanWaveColor */}
      <svg
        className="pointer-events-none fixed inset-0 w-full h-full opacity-55"
        xmlns="http://www.w3.org/2000/svg"
      >
        <defs>
          <pattern id="ocean-ripples" width="160" height="90" patternUnits="userSpaceOnUse">
            <path
              d="M 10 25 Q 35 15 60 25 T 110 25"
              fill="none"
              stroke={eraOcean.oceanWaveColor}
              strokeWidth="3.2"
              strokeLinecap="round"
            />
            <path
              d="M 70 68 Q 95 58 120 68 T 160 68"
              fill="none"
              stroke={eraOcean.oceanWaveColor}
              strokeWidth="2.8"
              strokeLinecap="round"
            />
          </pattern>
        </defs>
        <rect width="100%" height="100%" fill="url(#ocean-ripples)" />
      </svg>

      {/* Centered Phone-Proportioned Archipelago Column inside Full-Bleed Ocean (zero clipping, no era pill — matches APK) */}
      <div className="relative z-10 max-w-[420px] mx-auto pt-2 space-y-6">
        {units.map((unit, idx) => (
          <ChapterArchipelagoSection
            key={unit.unitId}
            unit={unit}
            hasPrevious={idx > 0}
            hasNext={idx < units.length - 1}
            completedParts={completedParts}
            openStageKey={openStageKey}
            onToggleStage={(stage) => {
              if (stage.partIds.length <= 1) {
                setOpenStageKey(null);
                onStartPart(unit.unitNumber, stage.stageId, stage.partIds[0] || 'part1');
              } else {
                const key = `${unit.unitNumber}:${stage.stageId}`;
                setOpenStageKey((prev) => (prev === key ? null : key));
              }
            }}
            onStartPart={(stageId, partId) => {
              setOpenStageKey(null);
              onStartPart(unit.unitNumber, stageId, partId);
            }}
          />
        ))}
      </div>
    </div>
  );
};

interface ChapterArchipelagoSectionProps {
  unit: UnitIndexItem;
  hasPrevious: boolean;
  hasNext: boolean;
  completedParts: Set<string>;
  openStageKey: string | null;
  onToggleStage: (stage: StageSummary) => void;
  onStartPart: (stageId: string, partId: string) => void;
}

const ChapterArchipelagoSection: React.FC<ChapterArchipelagoSectionProps> = ({
  unit,
  completedParts,
  openStageKey,
  onToggleStage,
  onStartPart,
}) => {
  const theme = useMemo(
    () => getExactIslandTheme(unit.unitNumber, unit.hskLevel),
    [unit.unitNumber, unit.hskLevel]
  );
  const frameColor = theme.bannerMid;
  const rimColor = theme.bannerStart;
  const boardFaceColor = theme.isDarkFace ? theme.bannerStart : '#F6FBF2';
  const postColor =
    unit.hskLevel === 1
      ? '#7D4B22'
      : unit.hskLevel === 2
      ? '#69503C'
      : unit.hskLevel === 3
      ? '#9E211E'
      : unit.hskLevel === 4
      ? '#9E5A27'
      : unit.hskLevel === 5
      ? theme.bannerMid
      : '#4C3385';

  const firstActiveStageIdx = useMemo(() => {
    const idx = unit.stages.findIndex((s) => {
      const done = s.partIds.filter((pid) =>
        completedParts.has(`${unit.unitNumber}:${s.stageId}:${pid}`)
      ).length;
      return done < Math.max(1, s.partIds.length);
    });
    return idx === -1 ? 0 : idx;
  }, [unit.stages, unit.unitNumber, completedParts]);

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
      {/* 3D IslandChapterSignboard (Exact 1-to-1 APK: Left BAB pill + title, Right Book icon badge, Twin Posts) */}
      <div className="relative z-20 w-[78%] -mb-10">
        {/* Biome Roof Ornament: Pagoda curved eaves (HSK 3) or Snow cap (HSK 1 alpine) */}
        {unit.hskLevel === 3 && (
          <svg viewBox="0 0 320 22" className="w-full h-5 -mb-1.5 overflow-visible">
            <path
              d="M 8 20 Q 38 2 70 6 L 250 6 Q 282 2 312 20 L 296 22 L 24 22 Z"
              fill={rimColor}
            />
            <path
              d="M 18 18 Q 44 6 72 9 L 248 9 Q 276 6 302 18 Z"
              fill={theme.bannerAccent}
              opacity="0.85"
            />
          </svg>
        )}
        {unit.hskLevel === 1 && unit.unitNumber % 4 === 3 && (
          <svg viewBox="0 0 320 14" className="w-full h-3.5 -mb-1 overflow-visible">
            <path
              d="M 20 14 Q 60 0 110 8 Q 160 0 210 7 Q 260 0 300 14 Z"
              fill="#FFFFFF"
              opacity="0.95"
            />
          </svg>
        )}

        <div
          className="relative rounded-2xl p-1"
          style={{
            backgroundColor: rimColor,
            boxShadow: theme.isDarkFace
              ? `0 6px 0 ${rimColor}, 0 0 18px ${theme.bannerAccent}55`
              : `0 6px 0 ${rimColor}, 0 12px 22px rgba(0,0,0,0.22)`,
          }}
        >
          {/* 4-corner rivets (Meadow/Steampunk) or diamonds (Prehistoric/Cosmic) */}
          {['top-2 left-2', 'top-2 right-2', 'bottom-2 left-2', 'bottom-2 right-2'].map((pos) => (
            <span
              key={pos}
              className={`pointer-events-none absolute ${pos} w-2 h-2 z-10 ${
                unit.hskLevel === 2 || unit.hskLevel === 6 ? 'rotate-45 rounded-[1px]' : 'rounded-full'
              }`}
              style={{ backgroundColor: theme.bannerAccent, opacity: 0.9 }}
            />
          ))}

          <div className="rounded-[13px] p-1" style={{ backgroundColor: frameColor }}>
            <div
              className="rounded-[9px] px-3.5 py-2.5 flex items-center justify-between gap-2.5 text-left"
              style={{ backgroundColor: boardFaceColor }}
            >
              <div className="min-w-0 flex-1">
                <span
                  className="inline-block text-[10px] font-extrabold uppercase tracking-wider px-2 py-0.5 rounded-[8px]"
                  style={{
                    backgroundColor: theme.isDarkFace
                      ? 'rgba(255,255,255,0.16)'
                      : `${frameColor}26`,
                    color: theme.isDarkFace ? theme.bannerAccent : rimColor,
                  }}
                >
                  BAB {unit.unitNumber}
                </span>
                <h2
                  className="text-[15px] font-extrabold mt-1 leading-snug truncate"
                  style={{ color: theme.isDarkFace ? '#FFFFFF' : '#183049' }}
                >
                  {unit.title}
                </h2>
              </div>
              <div
                className="w-[34px] h-[34px] rounded-[10px] shrink-0 flex items-center justify-center"
                style={{
                  backgroundColor: theme.isDarkFace
                    ? 'rgba(255,255,255,0.16)'
                    : `${frameColor}26`,
                  color: theme.isDarkFace ? theme.bannerAccent : rimColor,
                }}
              >
                <BookOpen className="w-[17px] h-[17px]" />
              </div>
            </div>
          </div>
        </div>
        {/* Dual support posts with elliptical ground shadows + island turf base */}
        <div className="flex justify-between px-12 -mt-0.5">
          {[0, 1].map((p) => (
            <div key={p} className="relative flex flex-col items-center">
              <div className="w-[11px] h-7 rounded-b-sm shadow-inner" style={{ backgroundColor: postColor }} />
              <div className="w-7 h-2 -mt-1 rounded-full" style={{ backgroundColor: theme.landDark }} />
              <div className="w-8 h-1.5 -mt-0.5 rounded-full bg-black/20" />
            </div>
          ))}
        </div>
      </div>

      {/* Exact 1-to-1 Multi-Island 2.5D Archipelago SVG (overflow-visible: 0% edge clipping!) */}
      <div className="relative w-full" style={{ height: `${h}px` }}>
        <svg
          viewBox={`0 0 ${w} ${h}`}
          overflow="visible"
          className="absolute inset-0 w-full h-full overflow-visible"
        >
          {/* 1. Render all 2.5D layered islands */}
          {islands.map((isl, idx) => (
            <g key={idx}>
              {/* Shallow water halo */}
              <path
                d={buildIslandSvgPath(isl, 1.12, 1.12, isl.cliffDepth * 0.45)}
                fill={theme.shallowHaloColor}
                opacity="0.38"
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
              {/* Rich Era-specific Landmarks + Micro-Terrain Details inside all islands (>55px) */}
              {isl.rx > 100 ? (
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
              ) : isl.rx > 55 ? (
                <g>
                  <PineTreeSvg
                    x={isl.cx - 8}
                    y={isl.cy - 6}
                    light={theme.treeLight}
                    dark={theme.treeDark}
                    scale={0.85}
                  />
                  <BushSvg
                    x={isl.cx + 12}
                    y={isl.cy + 6}
                    light={theme.treeLight}
                    dark={theme.treeDark}
                    scale={0.75}
                  />
                  <FlowerClusterSvg x={isl.cx - 12} y={isl.cy + 10} scale={0.85} />
                </g>
              ) : null}
            </g>
          ))}

          {/* 1b. Ambient Sea Rocks, Sailboats, Floating Clouds & Seagulls ('m') */}
          <SeaRockSvg cx={32} cy={h * 0.32} r={14} />
          <SeaRockSvg cx={w - 30} cy={h * 0.68} r={13} />
          <SailboatSvg
            x={unit.unitNumber % 2 === 0 ? 44 : w - 46}
            y={h * 0.48}
            sailColor={theme.propPrimary}
          />
          <MiniCloudSvg x={unit.unitNumber % 2 === 0 ? w - 60 : 62} y={76} scale={0.95} />
          <MiniCloudSvg x={unit.unitNumber % 2 === 0 ? 58 : w - 58} y={h * 0.78} scale={0.8} />
          {[
            { x: w * 0.85, y: h * 0.1 },
            { x: w * 0.91, y: h * 0.12 },
            { x: w * 0.08, y: h * 0.52 + (unit.unitNumber % 3) * 14 },
            { x: w * 0.13, y: h * 0.54 + (unit.unitNumber % 3) * 14 },
          ].map((b, bi) => (
            <path
              key={`bird-${bi}`}
              d={`M ${b.x - 5} ${b.y - 1.5} Q ${b.x - 2} ${b.y - 4} ${b.x} ${b.y} Q ${b.x + 2} ${b.y - 4} ${b.x + 5} ${b.y - 1.5}`}
              fill="none"
              stroke="rgba(255,255,255,0.88)"
              strokeWidth="1.6"
              strokeLinecap="round"
            />
          ))}

          {/* 2. Wooden bridges & Stepping stones across open water */}
          {bridgeSegments.map((b, i) =>
            i % 2 === 1 ? (
              <g key={`step-${i}`}>
                {[1, 2, 3].map((s) => {
                  const t = 0.34 + s * 0.11;
                  const sx = b.p0.x + (b.p1.x - b.p0.x) * t;
                  const sy = b.p0.y + (b.p1.y - b.p0.y) * t;
                  return (
                    <g key={s}>
                      <ellipse cx={sx} cy={sy + 2} rx={8} ry={4} fill="rgba(10,50,77,0.25)" />
                      <ellipse cx={sx} cy={sy} rx={7.5} ry={3.8} fill="#6F808D" />
                      <ellipse cx={sx} cy={sy - 1.5} rx={6} ry={2.8} fill="#B5C4CF" />
                    </g>
                  );
                })}
              </g>
            ) : (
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
            )
          )}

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

        {/* 4. Exact 1-to-1 HexagonStageNode from IslandWorldMapComponents.kt */}
        {unit.stages.map((stage, i) => {
          const pt = nodePoints[i];
          const stageDoneCount = stage.partIds.filter((pid) =>
            completedParts.has(`${unit.unitNumber}:${stage.stageId}:${pid}`)
          ).length;
          const stageTotal = Math.max(1, stage.partIds.length);
          const stageCompleted = stageDoneCount >= stageTotal;
          const isCurrentActive = i === firstActiveStageIdx && !stageCompleted;
          const isLockedVisual = i > firstActiveStageIdx && !stageCompleted;
          const isChest = i === unit.stages.length - 1;
          const isGold = (stageCompleted && !isLockedVisual) || (isChest && !isLockedVisual);

          const innerFill = isGold
            ? '#FFF7DB'
            : isCurrentActive
            ? theme.activeHexTint
            : isLockedVisual
            ? '#DCE5EE'
            : '#F3F6FA';
          const iconColor = isGold
            ? '#D98200'
            : isCurrentActive
            ? theme.activeHexIconTint
            : isLockedVisual
            ? '#8393A4'
            : '#183049';

          const stageKey = `${unit.unitNumber}:${stage.stageId}`;
          const isDropdownOpen = openStageKey === stageKey;
          const xFrac = pt.x / w;
          const bubbleShiftClass =
            xFrac < 0.38
              ? 'left-0 -translate-x-4'
              : xFrac > 0.62
              ? 'right-0 translate-x-4'
              : 'left-1/2 -translate-x-1/2';

          return (
            <div
              key={stage.stageId}
              className={`absolute -translate-x-1/2 -translate-y-1/2 flex flex-col items-center ${
                isDropdownOpen ? 'z-40' : 'z-10'
              }`}
              style={{ left: `${xFrac * 100}%`, top: `${pt.y}px` }}
            >
              {/* Floating Dark "Mulai!" Bubble above the current active stage (Exact APK!) */}
              {isCurrentActive && !isDropdownOpen && (
                <div className="flex flex-col items-center mb-0.5 pointer-events-none">
                  <div className="px-3 py-1 rounded-[10px] bg-[#2B2438] text-white text-[12px] font-extrabold shadow-md leading-none">
                    Mulai!
                  </div>
                  <div className="w-0 h-0 border-l-[5px] border-l-transparent border-r-[5px] border-r-transparent border-t-[5px] border-t-[#2B2438]" />
                </div>
              )}

              <button
                type="button"
                onClick={(e) => {
                  e.stopPropagation();
                  onToggleStage(stage);
                }}
                className="relative w-[68px] h-[74px] flex items-center justify-center active:scale-95 transition-transform"
              >
                <svg viewBox="0 0 100 108" className="absolute inset-0 w-full h-full">
                  <defs>
                    <linearGradient id={`gold-rim-${stage.stageId}`} x1="0" y1="0" x2="1" y2="1">
                      <stop offset="0%" stopColor="#FFE57F" />
                      <stop offset="50%" stopColor="#FFC107" />
                      <stop offset="100%" stopColor="#E89B00" />
                    </linearGradient>
                  </defs>
                  {/* Soft 3D drop shadow */}
                  <path d={ROUNDED_HEX_PATH} transform="translate(0, 6)" fill="rgba(18,51,71,0.21)" />
                  {/* Thick White (or Gold) Outer Hexagon Border */}
                  <path
                    d={ROUNDED_HEX_PATH}
                    fill={isGold ? `url(#gold-rim-${stage.stageId})` : '#FFFFFF'}
                  />
                  {/* Inner Hexagon Face */}
                  <path
                    d={ROUNDED_HEX_PATH}
                    transform="translate(50, 50) scale(0.85) translate(-50, -50)"
                    fill={innerFill}
                  />
                </svg>
                <span className="relative z-10 -mt-1" style={{ color: iconColor }}>
                  {getStageIcon(i, unit.stages.length, isLockedVisual)}
                </span>
              </button>

              {/* Crisp White Pill Label right below Hexagon (Exact APK offset y = -8dp) */}
              <span className="-mt-2 relative z-20 inline-flex items-center gap-1 px-2.5 py-0.5 rounded-[12px] bg-white text-[11.5px] font-bold text-[#183049] shadow-md max-w-[120px] truncate">
                {stageCompleted && !isLockedVisual && (
                  <Check className="w-3 h-3 text-[#7C3AED] stroke-[3] shrink-0" />
                )}
                <span className="truncate">{shortStagePillLabel(stage, i, unit.stages.length)}</span>
              </span>

              {/* Inline Dropdown / Popover Bubble right below the clicked stage node (matches APK!) */}
              {isDropdownOpen && (
                <div
                  onClick={(e) => e.stopPropagation()}
                  className={`absolute top-full mt-2.5 ${bubbleShiftClass} w-64 rounded-2xl bg-white shadow-2xl border-2 border-slate-200/90 p-3.5 text-left`}
                >
                  {/* Upward pointer arrow */}
                  <div
                    className={`absolute -top-2 w-3.5 h-3.5 bg-white border-t-2 border-l-2 border-slate-200/90 rotate-45 ${
                      xFrac < 0.38
                        ? 'left-10'
                        : xFrac > 0.62
                        ? 'right-10'
                        : 'left-1/2 -translate-x-1/2'
                    }`}
                  />
                  <p className="text-[11px] font-extrabold uppercase tracking-wider text-emerald-600">
                    Bab {unit.unitNumber} · Stage {i + 1}
                  </p>
                  <h4 className="text-sm font-extrabold text-slate-900 mt-0.5 leading-snug">
                    {stage.title}
                  </h4>
                  {stage.subtitle && (
                    <p className="text-xs text-slate-500 mt-0.5 line-clamp-2">{stage.subtitle}</p>
                  )}
                  <div className="mt-3 space-y-1.5">
                    {stage.partIds.map((pid, pIdx) => {
                      const pKey = `${unit.unitNumber}:${stage.stageId}:${pid}`;
                      const isDone = completedParts.has(pKey);
                      return (
                        <button
                          key={pid}
                          type="button"
                          onClick={() => onStartPart(stage.stageId, pid)}
                          className={`w-full flex items-center justify-between px-3 py-2.5 rounded-xl border-2 border-b-4 text-xs font-extrabold active:translate-y-0.5 transition-all ${
                            isDone
                              ? 'bg-amber-50 border-amber-300 text-amber-900'
                              : 'bg-[#58CC02] hover:bg-[#4DB800] border-[#3E9A00] text-white'
                          }`}
                        >
                          <span className="flex items-center gap-2">
                            {isDone ? (
                              <Check className="w-4 h-4 stroke-[3] text-amber-600" />
                            ) : (
                              <Play className="w-3.5 h-3.5 fill-white" />
                            )}
                            <span>Bagian {pIdx + 1}</span>
                          </span>
                          <ChevronRight className={`w-4 h-4 ${isDone ? 'text-amber-500' : 'text-white/90'}`} />
                        </button>
                      );
                    })}
                  </div>
                </div>
              )}
            </div>
          );
        })}
      </div>
    </section>
  );
};
