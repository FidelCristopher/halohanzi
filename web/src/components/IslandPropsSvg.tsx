import React from 'react';

interface PropPos {
  x: number;
  y: number;
  scale?: number;
}

/** Ambient fluffy cloud */
export const MiniCloudSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`} opacity="0.88">
    <ellipse cx="0" cy="4" rx="18" ry="7" fill="#FFFFFF" />
    <circle cx="-7" cy="0" r="8" fill="#FFFFFF" />
    <circle cx="4" cy="-2" r="9.5" fill="#FFFFFF" />
    <circle cx="12" cy="2" r="6" fill="#FFFFFF" />
  </g>
);

/** Floating sailboat in the ocean */
export const SailboatSvg: React.FC<PropPos & { sailColor?: string }> = ({
  x,
  y,
  scale = 1,
  sailColor = '#FF6B6B',
}) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    {/* Water wake */}
    <ellipse cx="0" cy="11" rx="17" ry="4" fill="rgba(255,255,255,0.45)" />
    {/* Hull */}
    <path d="M -14 4 L 14 4 L 9 11 L -9 11 Z" fill="#8B5A2B" />
    <path d="M -13 4 L 13 4 L 11 6.5 L -11 6.5 Z" fill="#B57B45" />
    {/* Mast */}
    <rect x="-1" y="-17" width="2.2" height="21" fill="#5C3A1A" />
    {/* Main sail */}
    <path d="M 1 -16 L 13 1 L 1 1 Z" fill={sailColor} />
    {/* Secondary sail */}
    <path d="M -1 -13 L -10 1 L -1 1 Z" fill="#FFF8E7" />
  </g>
);

/** Sea rock islet with foam ring */
export const SeaRockSvg: React.FC<{ cx: number; cy: number; r?: number }> = ({
  cx,
  cy,
  r = 13,
}) => (
  <g transform={`translate(${cx}, ${cy})`}>
    <ellipse cx="0" cy="3" rx={r * 1.35} ry={r * 0.65} fill="rgba(255,255,255,0.42)" />
    <ellipse cx="0" cy="1" rx={r} ry={r * 0.55} fill="#6B7A8C" />
    <ellipse cx="-2" cy="-2" rx={r * 0.65} ry={r * 0.38} fill="#8FA0B5" />
  </g>
);

/** Micro-terrain details: bushes, flowers, mushrooms, grass tufts, pebbles */
export const BushSvg: React.FC<PropPos & { light: string; dark: string }> = ({
  x,
  y,
  scale = 1,
  light,
  dark,
}) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="5" rx="11" ry="4" fill="rgba(0,0,0,0.14)" />
    <circle cx="-6" cy="1" r="6" fill={dark} />
    <circle cx="6" cy="1" r="5.5" fill={dark} />
    <circle cx="0" cy="-2" r="7.5" fill={light} />
  </g>
);

export const FlowerClusterSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <circle cx="-5" cy="1" r="2.6" fill="#FF7EB3" />
    <circle cx="-5" cy="1" r="1" fill="#FFE066" />
    <circle cx="3" cy="-2" r="2.8" fill="#FFE066" />
    <circle cx="3" cy="-2" r="1" fill="#FF8C42" />
    <circle cx="7" cy="3" r="2.3" fill="#FFFFFF" />
    <circle cx="7" cy="3" r="0.9" fill="#FF7EB3" />
  </g>
);

export const MushroomPairSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <rect x="-5" y="0" width="3" height="5" rx="1" fill="#F5E6CC" />
    <path d="M -8 1 Q -3.5 -6 1 1 Z" fill="#E63946" />
    <circle cx="-4.5" cy="-1.5" r="0.9" fill="#FFF" />
    <rect x="2" y="1" width="2.4" height="4" rx="1" fill="#F5E6CC" />
    <path d="M 0 2 Q 3.2 -3 6.4 2 Z" fill="#F4A261" />
  </g>
);

export const WoodenFenceSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <rect x="-14" y="-5" width="28" height="2.5" rx="1" fill="#A97142" />
    <rect x="-14" y="-1" width="28" height="2.5" rx="1" fill="#8C5828" />
    {[-11, -3.5, 3.5, 11].map((px) => (
      <rect key={px} x={px - 1.5} y="-8" width="3" height="12" rx="1" fill="#C48B57" />
    ))}
  </g>
);

/** ERA 1 Landmarks: Cozy Cabin, Windmill, Lighthouse, Pine Tree, Bamboo Grove */
export const CabinSvg: React.FC<PropPos & { roofColor?: string }> = ({
  x,
  y,
  scale = 1,
  roofColor = '#D94E4E',
}) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="14" rx="18" ry="5" fill="rgba(0,0,0,0.16)" />
    <rect x="-13" y="-3" width="26" height="16" rx="2" fill="#F7E4C4" stroke="#B89364" strokeWidth="1" />
    <path d="M -17 -2 L 0 -17 L 17 -2 Z" fill={roofColor} />
    <rect x="-3" y="4" width="6" height="9" rx="1.5" fill="#7D4B22" />
    <rect x="6" y="1" width="5" height="5" rx="1" fill="#7DD3FC" stroke="#7D4B22" strokeWidth="1" />
    <rect x="-10" y="1" width="5" height="5" rx="1" fill="#7DD3FC" stroke="#7D4B22" strokeWidth="1" />
  </g>
);

export const WindmillSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="16" rx="14" ry="4" fill="rgba(0,0,0,0.16)" />
    <path d="M -9 15 L -6 -10 L 6 -10 L 9 15 Z" fill="#FFF7E8" stroke="#C7A972" strokeWidth="1" />
    <path d="M -8 -10 L 0 -18 L 8 -10 Z" fill="#D9534F" />
    <rect x="-2.5" y="7" width="5" height="8" rx="1" fill="#7D4B22" />
    {/* Blades */}
    <g transform="translate(0, -8) rotate(22)">
      <rect x="-1.5" y="-17" width="3" height="34" rx="1" fill="#8C5828" />
      <rect x="-17" y="-1.5" width="34" height="3" rx="1" fill="#8C5828" />
      <circle cx="0" cy="0" r="3" fill="#F59E0B" />
    </g>
  </g>
);

export const LighthouseSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="18" rx="12" ry="3.5" fill="rgba(0,0,0,0.16)" />
    <path d="M -8 17 L -5 -12 L 5 -12 L 8 17 Z" fill="#FFFFFF" />
    <path d="M -6.8 6 L 6.8 6 L 6.1 0 L -6.1 0 Z" fill="#E63946" />
    <path d="M -5.8 -6 L 5.8 -6 L 5.2 -11 L -5.2 -11 Z" fill="#E63946" />
    <rect x="-5" y="-17" width="10" height="5" rx="1" fill="#FDE047" />
    <path d="M -6 -17 L 0 -23 L 6 -17 Z" fill="#1E293B" />
  </g>
);

export const PineTreeSvg: React.FC<PropPos & { light: string; dark: string }> = ({
  x,
  y,
  scale = 1,
  light,
  dark,
}) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="13" rx="9" ry="3.5" fill="rgba(0,0,0,0.16)" />
    <rect x="-2" y="5" width="4" height="8" fill="#7D4B22" />
    <path d="M -11 7 L 0 -8 L 11 7 Z" fill={dark} />
    <path d="M -9 0 L 0 -14 L 9 0 Z" fill={light} />
  </g>
);

/** ERA 2 Landmarks: Pyramid, Totem Pole, Volcano */
export const PyramidSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="14" rx="20" ry="5" fill="rgba(0,0,0,0.15)" />
    <path d="M -18 13 L 0 -16 L 18 13 Z" fill="#EAB676" />
    <path d="M 0 -16 L 18 13 L 4 13 Z" fill="#C98A4B" />
  </g>
);

export const VolcanoSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <path d="M -20 14 L -6 -12 L 6 -12 L 20 14 Z" fill="#6B5344" />
    <path d="M -5 -12 L 5 -12 L 3 -6 L -3 -6 Z" fill="#F97316" />
    <circle cx="-3" cy="-18" r="4" fill="rgba(255,255,255,0.65)" />
    <circle cx="3" cy="-23" r="5.5" fill="rgba(255,255,255,0.55)" />
  </g>
);

/** ERA 3 Landmarks: Imperial Pagoda, Sakura Tree, Paifang Gate */
export const PagodaSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="17" rx="16" ry="4" fill="rgba(0,0,0,0.16)" />
    <rect x="-10" y="6" width="20" height="10" fill="#FFF1E0" stroke="#B91C1C" strokeWidth="1" />
    <path d="M -16 7 Q 0 1 16 7 L 12 3 L -12 3 Z" fill="#DC2626" />
    <rect x="-7" y="-4" width="14" height="8" fill="#FFF1E0" stroke="#B91C1C" strokeWidth="1" />
    <path d="M -13 -3 Q 0 -9 13 -3 L 9 -7 L -9 -7 Z" fill="#DC2626" />
    <path d="M -9 -11 L 0 -20 L 9 -11 Z" fill="#B91C1C" />
    <rect x="-0.8" y="-24" width="1.6" height="5" fill="#F59E0B" />
  </g>
);

export const SakuraTreeSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="13" rx="10" ry="3.5" fill="rgba(0,0,0,0.15)" />
    <rect x="-2.2" y="2" width="4.4" height="11" rx="1" fill="#6D4C41" />
    <circle cx="-6" cy="-2" r="8" fill="#F472B6" />
    <circle cx="6" cy="-1" r="7.5" fill="#F9A8D4" />
    <circle cx="0" cy="-8" r="8.5" fill="#FBCFE8" />
  </g>
);

/** ERA 4 Landmarks: Brass Gear, Zeppelin */
export const BrassGearSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <circle cx="0" cy="0" r="11" fill="#D97706" stroke="#92400E" strokeWidth="2.5" strokeDasharray="5 3" />
    <circle cx="0" cy="0" r="4.5" fill="#FEF3C7" />
  </g>
);

export const ZeppelinSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="0" rx="18" ry="8" fill="#D48A3B" stroke="#8C5219" strokeWidth="1.2" />
    <path d="M -18 0 L -23 -5 L -23 5 Z" fill="#B45309" />
    <rect x="-5" y="7" width="10" height="4" rx="1" fill="#475569" />
  </g>
);

/** ERA 5 Landmarks: Future Dome, Rocket Pad */
export const FutureDomeSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="8" rx="16" ry="4.5" fill="rgba(0,0,0,0.22)" />
    <path d="M -14 7 A 14 14 0 0 1 14 7 Z" fill="#38BDF8" opacity="0.85" stroke="#BAE6FD" strokeWidth="1.5" />
    <ellipse cx="0" cy="7" rx="14" ry="3.5" fill="#0284C7" />
  </g>
);

export const RocketPadSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="14" rx="12" ry="3.5" fill="#334155" />
    <path d="M -5 12 L -5 -4 Q 0 -16 5 -4 L 5 12 Z" fill="#F8FAFC" />
    <path d="M -5 6 L -10 13 L -5 12 Z" fill="#EF4444" />
    <path d="M 5 6 L 10 13 L 5 12 Z" fill="#EF4444" />
    <circle cx="0" cy="-2" r="2.5" fill="#38BDF8" />
  </g>
);

/** ERA 6 Landmarks: Crystal Spire, Star Sparkle */
export const CrystalSpireSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="14" rx="12" ry="3.5" fill="rgba(0,0,0,0.25)" />
    <path d="M -7 13 L 0 -18 L 7 13 Z" fill="#C084FC" />
    <path d="M 0 -18 L 7 13 L 1 13 Z" fill="#9333EA" />
    <path d="M -12 13 L -8 -5 L -4 13 Z" fill="#E879F9" />
    <path d="M 4 13 L 9 -3 L 13 13 Z" fill="#A855F7" />
  </g>
);

export const StarSparkleSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <path d="M 0 -8 L 2 -2 L 8 0 L 2 2 L 0 8 L -2 2 L -8 0 L -2 -2 Z" fill="#FDE047" opacity="0.9" />
  </g>
);

/** Renders Era-specific primary & secondary landmarks inside an island */
export const EraIslandLandmarks: React.FC<{
  hskLevel: number;
  unitNumber: number;
  cx: number;
  cy: number;
  rx: number;
  ry: number;
  treeLight: string;
  treeDark: string;
}> = ({ hskLevel, unitNumber, cx, cy, rx, ry, treeLight, treeDark }) => {
  const leftX = cx - rx * 0.56;
  const rightX = cx + rx * 0.55;
  const topY = cy - ry * 0.28;
  const botY = cy + ry * 0.26;
  const variant = unitNumber % 3;

  return (
    <g>
      {/* Micro-terrain details present across islands */}
      <BushSvg x={cx - rx * 0.35} y={cy + ry * 0.45} light={treeLight} dark={treeDark} scale={0.9} />
      <FlowerClusterSvg x={cx + rx * 0.32} y={cy - ry * 0.42} />
      <MushroomPairSvg x={cx - rx * 0.62} y={cy + ry * 0.18} />

      {hskLevel === 1 && (
        <>
          {variant === 0 && <CabinSvg x={leftX} y={topY} scale={1.2} />}
          {variant === 1 && <WindmillSvg x={leftX} y={topY} scale={1.2} />}
          {variant === 2 && <LighthouseSvg x={leftX} y={topY} scale={1.18} />}
          <PineTreeSvg x={rightX} y={topY + 12} light={treeLight} dark={treeDark} scale={1.12} />
          <WoodenFenceSvg x={rightX - 8} y={botY} scale={1.08} />
        </>
      )}

      {hskLevel === 2 && (
        <>
          {variant % 2 === 0 ? (
            <PyramidSvg x={leftX} y={topY} scale={1.2} />
          ) : (
            <VolcanoSvg x={leftX} y={topY} scale={1.2} />
          )}
          <PineTreeSvg x={rightX} y={botY} light={treeLight} dark={treeDark} scale={1.12} />
        </>
      )}

      {hskLevel === 3 && (
        <>
          <PagodaSvg x={leftX} y={topY} scale={1.22} />
          <SakuraTreeSvg x={rightX} y={topY + 10} scale={1.16} />
          <SakuraTreeSvg x={leftX + 10} y={botY} scale={0.95} />
        </>
      )}

      {hskLevel === 4 && (
        <>
          <LighthouseSvg x={leftX} y={topY} scale={1.18} />
          <BrassGearSvg x={rightX} y={botY} scale={1.15} />
          <ZeppelinSvg x={rightX - 4} y={topY - 12} scale={1.0} />
        </>
      )}

      {hskLevel === 5 && (
        <>
          <FutureDomeSvg x={leftX} y={topY} scale={1.2} />
          <RocketPadSvg x={rightX} y={botY} scale={1.18} />
        </>
      )}

      {hskLevel === 6 && (
        <>
          <CrystalSpireSvg x={leftX} y={topY} scale={1.22} />
          <CrystalSpireSvg x={rightX} y={botY} scale={1.0} />
          <StarSparkleSvg x={rightX - 10} y={topY - 8} scale={1.15} />
        </>
      )}
    </g>
  );
};
