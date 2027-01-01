import React, { useEffect, useMemo, useRef, useState } from 'react';
import {
  Check,
  ChevronDown,
  Eraser,
  PenTool,
  Search,
  Volume2,
  X,
} from 'lucide-react';
import { storyAudioPlayer } from '../lib/storyAudioPlayer';
import { addXp } from '../lib/progressStore';

interface HskWordItem {
  id: number;
  hanzi: string;
  pinyin: string;
  category: string;
  meaning: string;
  id_meaning?: string;
  en?: string;
}

interface HskLevelOption {
  level: number;
  label: string;
  count: number;
}

const LEVEL_OPTIONS: HskLevelOption[] = [
  { level: 1, label: 'New HSK 1', count: 300 },
  { level: 2, label: 'New HSK 2', count: 200 },
  { level: 3, label: 'New HSK 3', count: 500 },
  { level: 4, label: 'New HSK 4', count: 1000 },
  { level: 5, label: 'New HSK 5', count: 1600 },
  { level: 6, label: 'New HSK 6', count: 1800 },
];

export const LatihanTab: React.FC = () => {
  const [selectedHskLevel, setSelectedHskLevel] = useState<number>(1);
  const [showDropdown, setShowDropdown] = useState(false);
  const [searchQuery, setSearchQuery] = useState('');
  const [selectedCategory, setSelectedCategory] = useState('Semua');
  const [words, setWords] = useState<HskWordItem[]>([]);
  const [loading, setLoading] = useState(true);

  const [detailWord, setDetailWord] = useState<HskWordItem | null>(null);
  const [writingWord, setWritingWord] = useState<HskWordItem | null>(null);

  useEffect(() => {
    let cancelled = false;
    setLoading(true);
    fetch(`/data/hsk/new_hsk_${selectedHskLevel}.json`)
      .then((res) => (res.ok ? res.json() : []))
      .then((data: HskWordItem[]) => {
        if (!cancelled && Array.isArray(data)) {
          setWords(data);
        }
      })
      .catch(() => {
        if (!cancelled) setWords([]);
      })
      .finally(() => {
        if (!cancelled) setLoading(false);
      });
    return () => {
      cancelled = true;
    };
  }, [selectedHskLevel]);

  // Extract categories available in current HSK level (exact parity with SavedVocabScreen.kt)
  const categories = useMemo(() => {
    const list = ['Semua'];
    for (const w of words) {
      for (const rawCat of (w.category ?? '').split('/')) {
        const cat = rawCat.trim();
        if (cat && !list.includes(cat)) list.push(cat);
      }
    }
    return list;
  }, [words]);

  const filteredList = useMemo(() => {
    const q = searchQuery.trim().toLowerCase();
    return words.filter((word) => {
      const matchesCategory =
        selectedCategory === 'Semua' ||
        (word.category ?? '').toLowerCase().includes(selectedCategory.toLowerCase());
      const meaning = word.id_meaning || word.meaning || '';
      const matchesQuery =
        !q ||
        word.hanzi.includes(q) ||
        word.pinyin.toLowerCase().includes(q) ||
        meaning.toLowerCase().includes(q) ||
        (word.en ?? '').toLowerCase().includes(q) ||
        String(word.id) === q;
      return matchesCategory && matchesQuery;
    });
  }, [words, selectedCategory, searchQuery]);

  return (
    <div className="space-y-6 pb-8">
      {/* HaloHanzi Warm Header + Airy Controls — 1-to-1 SavedVocabScreen.kt */}
      <div className="relative overflow-visible rounded-[26px] bg-gradient-to-b from-[#FFEBD6] via-[#FFF5EA] to-white border border-[#F0E4D7] px-6 pt-6 pb-5 shadow-sm space-y-5">
        {/* 1. TOP HEADER WITH HSK LEVEL DROPDOWN SELECTOR */}
        <div className="flex items-center justify-between gap-3">
          <div>
            <h2 className="text-2xl font-extrabold text-[#2E140B] tracking-tight">
              Kosakata New HSK
            </h2>
            <p className="text-[13px] text-[#7A6E67] mt-0.5 font-medium">
              Standar Baru HSK 3.0 (5.400 Kata)
            </p>
          </div>

          {/* HSK Dropdown Button */}
          <div className="relative">
            <button
              type="button"
              onClick={() => setShowDropdown((v) => !v)}
              className="inline-flex items-center gap-1.5 px-4 py-2.5 rounded-2xl bg-white border border-[#FF7A1A]/40 shadow-sm text-xs sm:text-sm font-extrabold text-[#E06008] hover:bg-[#FFF5EA] transition-all"
            >
              <span>HSK {selectedHskLevel}</span>
              <ChevronDown className="w-4 h-4 text-[#FF7A1A]" />
            </button>

            {showDropdown && (
              <>
                <div
                  className="fixed inset-0 z-40"
                  onClick={() => setShowDropdown(false)}
                />
                <div className="absolute right-0 mt-2 w-60 bg-white rounded-2xl border border-[#F0E4D7] shadow-xl py-1.5 z-50">
                  {LEVEL_OPTIONS.map((opt) => {
                    const isCurrent = opt.level === selectedHskLevel;
                    return (
                      <button
                        key={opt.level}
                        type="button"
                        onClick={() => {
                          setSelectedHskLevel(opt.level);
                          setSelectedCategory('Semua');
                          setSearchQuery('');
                          setShowDropdown(false);
                        }}
                        className={`w-full px-4 py-2.5 text-left text-xs sm:text-sm flex items-center justify-between hover:bg-[#FFF5EA] transition-colors ${
                          isCurrent ? 'font-extrabold text-[#E06008] bg-[#FFF5EA]/80' : 'text-[#2E140B] font-semibold'
                        }`}
                      >
                        <span>
                          {opt.label} ({opt.count} Kata)
                        </span>
                        {isCurrent && <Check className="w-4 h-4 text-[#FF7A1A]" />}
                      </button>
                    );
                  })}
                </div>
              </>
            )}
          </div>
        </div>

        {/* 2. SEARCH BAR & RESULT COUNTER PILL */}
        <div className="flex items-center gap-3">
          <div className="relative flex-1">
            <Search className="w-4 h-4 text-[#2E140B] absolute left-4 top-1/2 -translate-y-1/2" />
            <input
              type="text"
              value={searchQuery}
              onChange={(e) => setSearchQuery(e.target.value)}
              placeholder={`Cari di HSK ${selectedHskLevel}...`}
              className="w-full pl-11 pr-10 py-3 rounded-full bg-white border border-[#F0E4D7] shadow-sm text-sm font-semibold text-[#2E140B] placeholder:text-[#7A6E67] placeholder:font-normal focus:outline-none focus:ring-2 focus:ring-[#FF7A1A]/35 focus:border-[#FF7A1A]"
            />
            {searchQuery && (
              <button
                type="button"
                onClick={() => setSearchQuery('')}
                className="absolute right-3.5 top-1/2 -translate-y-1/2 text-[#7A6E67] hover:text-[#2E140B]"
                aria-label="Hapus pencarian"
              >
                <X className="w-4 h-4" />
              </button>
            )}
          </div>

          <div className="shrink-0 px-3.5 py-2.5 rounded-2xl bg-[#FFEFB5] border border-[#FFD88A] text-xs font-extrabold text-[#2E140B]">
            {filteredList.length} Kata
          </div>
        </div>

        {/* 3. CATEGORY FILTER CHIPS (Airy 14x8 padding, 10px spacing) */}
        <div className="flex items-center gap-2.5 overflow-x-auto no-scrollbar pb-1">
          {categories.map((cat) => {
            const isSelected = selectedCategory === cat;
            return (
              <button
                key={cat}
                type="button"
                onClick={() => setSelectedCategory(cat)}
                className={`px-4 py-2 rounded-full text-xs whitespace-nowrap border transition-all ${
                  isSelected
                    ? 'bg-[#FF7A1A] text-white border-[#FF7A1A] font-extrabold shadow-sm'
                    : 'bg-white text-[#2E140B] border-[#F0E4D7] font-bold hover:bg-[#FFF5EA]'
                }`}
              >
                {cat}
              </button>
            );
          })}
        </div>
      </div>

      {/* 4. AIRY HANZI TILE GRID (Designer Spec: 24px outer, 20px card padding, 16px gap) */}
      <div className="px-6 sm:px-0">
        {loading ? (
          <div className="grid grid-cols-2 sm:grid-cols-3 lg:grid-cols-4 gap-4">
            {Array.from({ length: 12 }).map((_, i) => (
              <div key={i} className="h-32 rounded-2xl bg-[#FFF5EA]/60 border border-[#F0E4D7] animate-pulse" />
            ))}
          </div>
        ) : filteredList.length === 0 ? (
          <div className="bg-white rounded-3xl border border-[#F0E4D7] p-10 text-center shadow-sm">
            <p className="text-3xl mb-2">🔍</p>
            <p className="font-extrabold text-[#2E140B]">Kata tidak ditemukan di HSK {selectedHskLevel}</p>
            <p className="text-xs text-[#7A6E67] mt-1">
              Coba gunakan kata kunci lain atau pilih level HSK yang berbeda.
            </p>
          </div>
        ) : (
          <div className="grid grid-cols-2 sm:grid-cols-3 lg:grid-cols-4 gap-4">
            {filteredList.map((word) => {
              const meaning = word.id_meaning || word.meaning || '';
              return (
                <button
                  key={`${selectedHskLevel}_${word.id}`}
                  type="button"
                  onClick={() => {
                    storyAudioPlayer.speakText(word.hanzi);
                    setDetailWord(word);
                  }}
                  className="bg-white rounded-2xl border border-[#F0E4D7] shadow-sm hover:shadow-md hover:border-[#FF7A1A] hover:bg-[#FFF5EA]/40 active:scale-95 transition-all p-5 flex flex-col items-center justify-center text-center min-h-[116px]"
                >
                  <span className="font-hanzi text-xl sm:text-2xl font-bold text-[#2E140B] leading-tight">
                    {word.hanzi}
                  </span>
                  <span className="text-[11.5px] font-bold text-[#25B5BD] mt-1.5 line-clamp-1">
                    {word.pinyin}
                  </span>
                  <span className="text-[11px] font-medium text-[#7A6E67] mt-0.5 line-clamp-1">
                    {meaning}
                  </span>
                </button>
              );
            })}
          </div>
        )}
      </div>

      {/* 5. DETAIL POPUP DIALOG (HskWordDetailDialog) */}
      {detailWord && (
        <div className="fixed inset-0 z-50 bg-[#2E140B]/45 backdrop-blur-sm flex items-center justify-center p-4">
          <div className="bg-white rounded-3xl border border-[#F0E4D7] max-w-sm w-full p-6 shadow-2xl space-y-4 relative">
            <button
              type="button"
              onClick={() => setDetailWord(null)}
              className="absolute top-4 right-4 w-8 h-8 rounded-full bg-[#FFF5EA] hover:bg-[#FFEBD6] flex items-center justify-center text-[#7A6E67]"
              aria-label="Tutup"
            >
              <X className="w-4 h-4" />
            </button>

            <div className="flex items-center gap-2">
              <span className="px-3 py-1 rounded-full bg-[#FFEFB5] text-[#2E140B] text-xs font-extrabold">
                HSK {selectedHskLevel}
              </span>
              {detailWord.category && (
                <span className="px-3 py-1 rounded-full bg-[#FFF5EA] text-[#7A6E67] border border-[#F0E4D7] text-xs font-semibold">
                  {detailWord.category}
                </span>
              )}
            </div>

            <div className="text-center py-3">
              <p className="font-hanzi text-5xl font-bold text-[#2E140B]">{detailWord.hanzi}</p>
              <p className="text-base font-extrabold text-[#25B5BD] mt-2.5">{detailWord.pinyin}</p>
              <p className="text-base font-bold text-[#2E140B] mt-1">
                {detailWord.id_meaning || detailWord.meaning}
              </p>
              {detailWord.en && (
                <p className="text-xs text-[#7A6E67] mt-1">EN: {detailWord.en}</p>
              )}
            </div>

            <div className="grid grid-cols-2 gap-3 pt-2">
              <button
                type="button"
                onClick={() => storyAudioPlayer.speakText(detailWord.hanzi)}
                className="flex items-center justify-center gap-1.5 py-3 px-3 rounded-2xl bg-[#25B5BD]/15 text-[#0E7C86] border border-[#25B5BD]/30 text-xs font-extrabold hover:bg-[#25B5BD]/25 transition-colors"
              >
                <Volume2 className="w-4 h-4" /> Dengarkan
              </button>
              <button
                type="button"
                onClick={() => {
                  const target = detailWord;
                  setDetailWord(null);
                  setWritingWord(target);
                }}
                className="flex items-center justify-center gap-1.5 py-3 px-3 rounded-2xl bg-[#FF7A1A] text-white text-xs font-extrabold hover:bg-[#E06008] shadow-[0_4px_0_#E06008] active:translate-y-[2px] active:shadow-[0_2px_0_#E06008] transition-all"
              >
                <PenTool className="w-4 h-4" /> Latihan Tulis
              </button>
            </div>
          </div>
        </div>
      )}

      {/* 6. HANZI WRITING PRACTICE DIALOG */}
      {writingWord && (
        <HanziWritingModal
          word={writingWord}
          onClose={() => setWritingWord(null)}
        />
      )}
    </div>
  );
};

interface HanziWritingModalProps {
  word: HskWordItem;
  onClose: () => void;
}

const HanziWritingModal: React.FC<HanziWritingModalProps> = ({ word, onClose }) => {
  const chars = Array.from(word.hanzi).filter((c) => /[\u4e00-\u9fff]/.test(c));
  const [charIdx, setCharIdx] = useState(0);
  const canvasRef = useRef<HTMLCanvasElement | null>(null);
  const drawingRef = useRef(false);

  const activeChar = chars[charIdx] ?? word.hanzi[0] ?? '';

  const clearCanvas = () => {
    const canvas = canvasRef.current;
    if (!canvas) return;
    const ctx = canvas.getContext('2d');
    if (ctx) ctx.clearRect(0, 0, canvas.width, canvas.height);
  };

  useEffect(() => {
    clearCanvas();
  }, [charIdx, word.hanzi]);

  const getPos = (e: React.PointerEvent<HTMLCanvasElement>) => {
    const rect = e.currentTarget.getBoundingClientRect();
    return {
      x: ((e.clientX - rect.left) / rect.width) * e.currentTarget.width,
      y: ((e.clientY - rect.top) / rect.height) * e.currentTarget.height,
    };
  };

  const handlePointerDown = (e: React.PointerEvent<HTMLCanvasElement>) => {
    const canvas = canvasRef.current;
    if (!canvas) return;
    canvas.setPointerCapture(e.pointerId);
    drawingRef.current = true;
    const ctx = canvas.getContext('2d');
    if (!ctx) return;
    const { x, y } = getPos(e);
    ctx.strokeStyle = '#2E140B';
    ctx.lineWidth = 10;
    ctx.lineCap = 'round';
    ctx.lineJoin = 'round';
    ctx.beginPath();
    ctx.moveTo(x, y);
  };

  const handlePointerMove = (e: React.PointerEvent<HTMLCanvasElement>) => {
    if (!drawingRef.current || !canvasRef.current) return;
    const ctx = canvasRef.current.getContext('2d');
    if (!ctx) return;
    const { x, y } = getPos(e);
    ctx.lineTo(x, y);
    ctx.stroke();
  };

  const handlePointerUp = () => {
    drawingRef.current = false;
  };

  return (
    <div className="fixed inset-0 z-50 bg-[#2E140B]/55 backdrop-blur-sm flex items-center justify-center p-4">
      <div className="bg-white rounded-3xl border border-[#F0E4D7] max-w-sm w-full p-6 shadow-2xl space-y-4">
        <div className="flex items-center justify-between">
          <div>
            <h3 className="font-extrabold text-base text-[#2E140B]">Latihan Menulis Hanzi</h3>
            <p className="text-xs text-[#25B5BD] font-bold">
              {word.hanzi} ({word.pinyin}) — {word.id_meaning || word.meaning}
            </p>
          </div>
          <button
            type="button"
            onClick={onClose}
            className="w-8 h-8 rounded-full bg-[#FFF5EA] hover:bg-[#FFEBD6] flex items-center justify-center text-[#7A6E67]"
            aria-label="Tutup"
          >
            <X className="w-4 h-4" />
          </button>
        </div>

        {chars.length > 1 && (
          <div className="flex items-center justify-center gap-2">
            {chars.map((ch, idx) => (
              <button
                key={idx}
                type="button"
                onClick={() => setCharIdx(idx)}
                className={`w-10 h-10 rounded-xl font-hanzi text-xl font-bold border transition-all ${
                  idx === charIdx
                    ? 'bg-[#FF7A1A] text-white border-[#FF7A1A] shadow-sm'
                    : 'bg-[#FFF5EA] text-[#2E140B] border-[#F0E4D7]'
                }`}
              >
                {ch}
              </button>
            ))}
          </div>
        )}

        {/* Tianzige (田字格) Writing Pad */}
        <div className="relative w-64 h-64 mx-auto rounded-2xl border-2 border-[#FF7A1A]/50 bg-[#FFF5EA]/40 overflow-hidden select-none touch-none">
          {/* Dashed Cross Guide */}
          <div className="pointer-events-none absolute inset-0">
            <div className="absolute top-1/2 inset-x-0 border-t border-dashed border-[#FF7A1A]/35" />
            <div className="absolute left-1/2 inset-y-0 border-l border-dashed border-[#FF7A1A]/35" />
            <span className="absolute inset-0 flex items-center justify-center font-hanzi text-[150px] text-[#2E140B]/10 leading-none">
              {activeChar}
            </span>
          </div>
          <canvas
            ref={canvasRef}
            width={256}
            height={256}
            onPointerDown={handlePointerDown}
            onPointerMove={handlePointerMove}
            onPointerUp={handlePointerUp}
            onPointerLeave={handlePointerUp}
            className="relative z-10 w-full h-full cursor-crosshair"
          />
        </div>

        <div className="flex items-center justify-between gap-2.5">
          <button
            type="button"
            onClick={clearCanvas}
            className="flex-1 py-2.5 rounded-2xl bg-[#FFF5EA] hover:bg-[#FFEBD6] text-[#2E140B] border border-[#F0E4D7] text-xs font-extrabold inline-flex items-center justify-center gap-1.5"
          >
            <Eraser className="w-4 h-4" /> Hapus
          </button>
          <button
            type="button"
            onClick={() => storyAudioPlayer.speakText(word.hanzi)}
            className="py-2.5 px-4 rounded-2xl bg-[#25B5BD]/15 hover:bg-[#25B5BD]/25 text-[#0E7C86] text-xs font-extrabold inline-flex items-center justify-center gap-1.5"
          >
            <Volume2 className="w-4 h-4" /> Audio
          </button>
          <button
            type="button"
            onClick={() => {
              addXp(5);
              onClose();
            }}
            className="flex-1 py-2.5 rounded-2xl bg-[#FF7A1A] hover:bg-[#E06008] text-white text-xs font-extrabold shadow-[0_4px_0_#E06008] active:translate-y-[2px] active:shadow-[0_2px_0_#E06008] transition-all"
          >
            Selesai (+5 XP)
          </button>
        </div>
      </div>
    </div>
  );
};
