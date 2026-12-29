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

/** Ambient seagull gliding over open ocean */
export const SeagullSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <path
      d="M -8 2 Q -4 -3 0 1 Q 4 -3 8 2"
      fill="none"
      stroke="#FFFFFF"
      strokeWidth="1.8"
      strokeLinecap="round"
      opacity="0.9"
    />
  </g>
);

/** Shallow-water stepping stones with foam ring */
export const SteppingStonesSvg: React.FC<{
  from: { x: number; y: number };
  to: { x: number; y: number };
}> = ({ from, to }) => (
  <g>
    {[1, 2, 3].map((s) => {
      const t = 0.34 + s * 0.11;
      const sx = from.x + (to.x - from.x) * t;
      const sy = from.y + (to.y - from.y) * t;
      return (
        <g key={s}>
          <ellipse cx={sx} cy={sy + 2.5} rx={10} ry={5} fill="rgba(255,255,255,0.45)" />
          <ellipse cx={sx} cy={sy + 1.5} rx={8} ry={4} fill="rgba(10,50,77,0.22)" />
          <ellipse cx={sx} cy={sy} rx={7.5} ry={3.8} fill="#D6D3D1" />
          <ellipse cx={sx - 1} cy={sy - 1.2} rx={5.2} ry={2.4} fill="#F5F5F4" />
        </g>
      );
    })}
  </g>
);

/** Waterfall cliff with cascading stream & splash */
export const WaterfallCliffSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="15" rx="16" ry="4.5" fill="rgba(56,189,248,0.35)" />
    <path d="M -15 13 L -11 -12 L 11 -12 L 15 13 Z" fill="#64748B" />
    <path d="M -12 -12 L 12 -12 L 9 -6 L -9 -6 Z" fill="#94A3B8" />
    <path d="M -4.5 -9 L 4.5 -9 L 6.5 13 L -6.5 13 Z" fill="#38BDF8" />
    <line x1="-1.5" y1="-7" x2="-2.2" y2="11" stroke="#E0F2FE" strokeWidth="1.4" strokeLinecap="round" />
    <line x1="2" y1="-6" x2="2.6" y2="11" stroke="#E0F2FE" strokeWidth="1.2" strokeLinecap="round" />
    <ellipse cx="0" cy="13.5" rx="8" ry="2.8" fill="#E0F2FE" />
  </g>
);

/** Micro-terrain: grass tuft, pebbles, road lantern, road signpost */
export const GrassTuftSvg: React.FC<PropPos & { dark: string }> = ({ x, y, scale = 1, dark }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <path d="M -4 3 Q -6 -3 -2 -6 Q -1 -1 0 3" fill="none" stroke={dark} strokeWidth="1.6" strokeLinecap="round" />
    <path d="M 0 3 Q 0 -4 1 -7" fill="none" stroke={dark} strokeWidth="1.6" strokeLinecap="round" />
    <path d="M 2 3 Q 5 -2 6 -5" fill="none" stroke={dark} strokeWidth="1.6" strokeLinecap="round" />
  </g>
);

export const PebbleClusterSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="-4" cy="1" rx="3.8" ry="2.2" fill="#94A3B8" />
    <ellipse cx="3" cy="2" rx="3.2" ry="1.9" fill="#CBD5E1" />
    <ellipse cx="0" cy="-2" rx="2.4" ry="1.5" fill="#94A3B8" />
  </g>
);

export const RoadLanternPostSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="11" rx="5" ry="2" fill="rgba(0,0,0,0.16)" />
    <rect x="-1.2" y="-10" width="2.4" height="21" fill="#5C3A1A" />
    <rect x="-1" y="-10" width="8" height="2" fill="#5C3A1A" />
    <circle cx="6" cy="-5.5" r="3.4" fill="#FDE047" stroke="#D97706" strokeWidth="1" />
  </g>
);

export const RoadSignpostSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="10" rx="5" ry="2" fill="rgba(0,0,0,0.15)" />
    <rect x="-1.4" y="-9" width="2.8" height="19" fill="#7D4B22" />
    <path d="M -7 -7 L 7 -7 L 10 -4.5 L 7 -2 L -7 -2 Z" fill="#D4A373" stroke="#7D4B22" strokeWidth="0.9" />
    <path d="M 6 -1 L -7 -1 L -10 1.5 L -7 4 L 6 4 Z" fill="#C48B57" stroke="#7D4B22" strokeWidth="0.9" />
  </g>
);

/** Additional Era 1-5 Landmarks */
export const RoundTreeSvg: React.FC<PropPos & { light: string; dark: string }> = ({
  x,
  y,
  scale = 1,
  light,
  dark,
}) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="12" rx="9" ry="3.2" fill="rgba(0,0,0,0.15)" />
    <rect x="-2" y="3" width="4" height="9" fill="#7D4B22" />
    <circle cx="-5" cy="-1" r="6.5" fill={dark} />
    <circle cx="5" cy="-1" r="6" fill={dark} />
    <circle cx="0" cy="-6" r="8" fill={light} />
  </g>
);

export const PalmTreeSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="13" rx="8" ry="3" fill="rgba(0,0,0,0.15)" />
    <path d="M 0 12 Q -3 0 2 -10" fill="none" stroke="#9C6644" strokeWidth="3.2" strokeLinecap="round" />
    <path d="M 2 -10 Q -8 -14 -12 -7" fill="none" stroke="#3E8E41" strokeWidth="2.8" strokeLinecap="round" />
    <path d="M 2 -10 Q 11 -15 14 -8" fill="none" stroke="#52B788" strokeWidth="2.8" strokeLinecap="round" />
    <path d="M 2 -10 Q -4 -19 4 -17" fill="none" stroke="#52B788" strokeWidth="2.6" strokeLinecap="round" />
  </g>
);

export const BambooGroveSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="11" rx="9" ry="3" fill="rgba(0,0,0,0.14)" />
    {[-5, 0, 5].map((bx, idx) => (
      <g key={bx}>
        <rect x={bx - 1.3} y={-12 + idx * 2} width="2.6" height={23 - idx * 2} rx="1" fill="#4CAF50" />
        <line x1={bx - 1.5} y1={-4 + idx} x2={bx + 1.5} y2={-4 + idx} stroke="#1B5E20" strokeWidth="1" />
        <line x1={bx - 1.5} y1={3 + idx} x2={bx + 1.5} y2={3 + idx} stroke="#1B5E20" strokeWidth="1" />
      </g>
    ))}
  </g>
);

export const WoodenPierSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <rect x="-12" y="-3" width="24" height="7" rx="1" fill="#A97142" stroke="#6F4518" strokeWidth="0.9" />
    {[-9, -3, 3, 9].map((px) => (
      <line key={px} x1={px} y1="-3" x2={px} y2="4" stroke="#6F4518" strokeWidth="1" />
    ))}
  </g>
);

export const CampfireSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="4" rx="7" ry="2.8" fill="rgba(0,0,0,0.18)" />
    <line x1="-6" y1="4" x2="6" y2="1" stroke="#6F4518" strokeWidth="2.4" strokeLinecap="round" />
    <line x1="-6" y1="1" x2="6" y2="4" stroke="#8C5828" strokeWidth="2.4" strokeLinecap="round" />
    <path d="M -4 2 Q 0 -9 4 2 Z" fill="#F97316" />
    <path d="M -2 2 Q 0 -5 2 2 Z" fill="#FDE047" />
  </g>
);

export const TotemPoleSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="14" rx="7" ry="2.5" fill="rgba(0,0,0,0.18)" />
    <rect x="-4" y="-14" width="8" height="28" rx="2" fill="#8D5524" />
    <rect x="-9" y="-9" width="18" height="3.5" rx="1" fill="#D97706" />
    <circle cx="-1.5" cy="-10" r="1.2" fill="#FEF08A" />
    <circle cx="1.5" cy="-10" r="1.2" fill="#FEF08A" />
    <rect x="-3" y="-2" width="6" height="3" fill="#EF4444" />
    <rect x="-3" y="4" width="6" height="3" fill="#38BDF8" />
  </g>
);

export const OasisPoolSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="0" rx="14" ry="7" fill="#E9C46A" />
    <ellipse cx="0" cy="0" rx="11" ry="5.2" fill="#38BDF8" />
    <ellipse cx="-2" cy="-1" rx="6" ry="2.2" fill="#BAE6FD" opacity="0.8" />
  </g>
);

export const CaravanTentSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="9" rx="13" ry="3.5" fill="rgba(0,0,0,0.16)" />
    <path d="M -12 8 L 0 -10 L 12 8 Z" fill="#FDE68A" stroke="#B45309" strokeWidth="1" />
    <path d="M -3 8 L 0 -1 L 3 8 Z" fill="#78350F" />
  </g>
);

export const PaifangGateSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <rect x="-11" y="-6" width="3" height="18" fill="#B91C1C" />
    <rect x="8" y="-6" width="3" height="18" fill="#B91C1C" />
    <path d="M -15 -6 Q 0 -14 15 -6 L 12 -3 L -12 -3 Z" fill="#DC2626" />
    <rect x="-8" y="-4" width="16" height="3.5" fill="#FBBF24" />
  </g>
);

export const GreatWallTowerSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="14" rx="14" ry="4" fill="rgba(0,0,0,0.16)" />
    <rect x="-10" y="-8" width="20" height="21" fill="#CBD5E1" stroke="#64748B" strokeWidth="1" />
    {[-10, -4, 2, 8].map((cx) => (
      <rect key={cx} x={cx} y="-12" width="3" height="4" fill="#94A3B8" />
    ))}
    <rect x="-3" y="4" width="6" height="9" rx="2" fill="#475569" />
  </g>
);

export const SteampunkWorkshopSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="14" rx="16" ry="4.5" fill="rgba(0,0,0,0.18)" />
    <rect x="-12" y="-4" width="24" height="17" rx="2" fill="#78350F" stroke="#D97706" strokeWidth="1.2" />
    <rect x="5" y="-14" width="4.5" height="11" fill="#475569" />
    <circle cx="7" cy="-17" r="3.2" fill="#E2E8F0" opacity="0.7" />
    <circle cx="-4" cy="4" r="4.5" fill="#F59E0B" />
    <circle cx="-4" cy="4" r="1.8" fill="#78350F" />
  </g>
);

export const NeonTowerSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="16" rx="12" ry="3.5" fill="rgba(56,189,248,0.3)" />
    <rect x="-7" y="-16" width="14" height="31" rx="2" fill="#0F172A" stroke="#38BDF8" strokeWidth="1.2" />
    <line x1="-4" y1="-10" x2="4" y2="-10" stroke="#22D3EE" strokeWidth="2" />
    <line x1="-4" y1="-3" x2="4" y2="-3" stroke="#E879F9" strokeWidth="2" />
    <line x1="-4" y1="4" x2="4" y2="4" stroke="#22D3EE" strokeWidth="2" />
  </g>
);

export const HologramTowerSvg: React.FC<PropPos> = ({ x, y, scale = 1 }) => (
  <g transform={`translate(${x}, ${y}) scale(${scale})`}>
    <ellipse cx="0" cy="12" rx="10" ry="3" fill="rgba(34,211,238,0.32)" />
    <rect x="-5" y="4" width="10" height="8" rx="2" fill="#1E293B" />
    <polygon points="0,-16 8,2 -8,2" fill="#22D3EE" opacity="0.65" />
    <circle cx="0" cy="-6" r="3" fill="#FFFFFF" opacity="0.9" />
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
  const leftX = cx - rx * 0.52;
  const rightX = cx + rx * 0.5;
  const topY = cy - ry * 0.24;
  const botY = cy + ry * 0.24;
  const variant = unitNumber % 4;

  return (
    <g>
      {/* Rich micro-terrain strictly inside 0.78 radius */}
      <BushSvg x={cx - rx * 0.34} y={cy + ry * 0.4} light={treeLight} dark={treeDark} scale={0.9} />
      <FlowerClusterSvg x={cx + rx * 0.3} y={cy - ry * 0.38} />
      <GrassTuftSvg x={cx - rx * 0.22} y={cy - ry * 0.36} dark={treeDark} />
      <PebbleClusterSvg x={cx + rx * 0.26} y={cy + ry * 0.38} />
      <RoadSignpostSvg x={cx + rx * 0.16} y={cy - ry * 0.12} scale={0.85} />

      {hskLevel === 1 && (
        <>
          {variant === 0 && <CabinSvg x={leftX} y={topY} scale={1.18} />}
          {variant === 1 && <WindmillSvg x={leftX} y={topY} scale={1.18} />}
          {variant === 2 && <LighthouseSvg x={leftX} y={topY} scale={1.16} />}
          {variant === 3 && <WaterfallCliffSvg x={leftX} y={topY} scale={1.12} />}
          {variant % 2 === 0 ? (
            <PineTreeSvg x={rightX} y={topY + 10} light={treeLight} dark={treeDark} scale={1.1} />
          ) : (
            <RoundTreeSvg x={rightX} y={topY + 10} light={treeLight} dark={treeDark} scale={1.1} />
          )}
          {variant === 1 ? (
            <BambooGroveSvg x={leftX + 10} y={botY} scale={1.0} />
          ) : variant === 2 ? (
            <PalmTreeSvg x={leftX + 10} y={botY} scale={1.0} />
          ) : (
            <CampfireSvg x={leftX + 10} y={botY} scale={1.0} />
          )}
          <WoodenFenceSvg x={rightX - 8} y={botY} scale={1.02} />
        </>
      )}

      {hskLevel === 2 && (
        <>
          {variant === 0 && <PyramidSvg x={leftX} y={topY} scale={1.18} />}
          {variant === 1 && <VolcanoSvg x={leftX} y={topY} scale={1.18} />}
          {variant === 2 && <TotemPoleSvg x={leftX} y={topY} scale={1.15} />}
          {variant === 3 && <CaravanTentSvg x={leftX} y={topY} scale={1.15} />}
          <OasisPoolSvg x={rightX - 4} y={botY} scale={0.95} />
          <PineTreeSvg x={rightX} y={topY + 8} light={treeLight} dark={treeDark} scale={1.05} />
        </>
      )}

      {hskLevel === 3 && (
        <>
          {variant % 2 === 0 ? (
            <PagodaSvg x={leftX} y={topY} scale={1.2} />
          ) : (
            <GreatWallTowerSvg x={leftX} y={topY} scale={1.15} />
          )}
          <PaifangGateSvg x={rightX - 6} y={botY} scale={1.0} />
          <SakuraTreeSvg x={rightX} y={topY + 10} scale={1.12} />
          <RoadLanternPostSvg x={leftX + 12} y={botY} scale={0.95} />
        </>
      )}

      {hskLevel === 4 && (
        <>
          {variant % 2 === 0 ? (
            <LighthouseSvg x={leftX} y={topY} scale={1.16} />
          ) : (
            <SteampunkWorkshopSvg x={leftX} y={topY} scale={1.15} />
          )}
          <BrassGearSvg x={rightX} y={botY} scale={1.12} />
          <ZeppelinSvg x={rightX - 4} y={topY - 10} scale={0.98} />
          <WoodenPierSvg x={leftX + 8} y={botY + 4} scale={0.95} />
        </>
      )}

      {hskLevel === 5 && (
        <>
          {variant % 2 === 0 ? (
            <FutureDomeSvg x={leftX} y={topY} scale={1.18} />
          ) : (
            <NeonTowerSvg x={leftX} y={topY} scale={1.15} />
          )}
          <HologramTowerSvg x={rightX} y={topY + 8} scale={1.05} />
          <RocketPadSvg x={rightX - 4} y={botY} scale={1.12} />
        </>
      )}

      {hskLevel === 6 && (
        <>
          <CrystalSpireSvg x={leftX} y={topY} scale={1.2} />
          <CrystalSpireSvg x={rightX} y={botY} scale={1.0} />
          <StarSparkleSvg x={rightX - 10} y={topY - 8} scale={1.15} />
          <MushroomPairSvg x={leftX + 10} y={botY} scale={1.0} />
        </>
      )}
    </g>
  );
};
