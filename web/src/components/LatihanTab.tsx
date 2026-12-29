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
    <div className="space-y-4">
      {/* BotanicalSkyBackdrop Header + Controls — 1-to-1 SavedVocabScreen.kt */}
      <div className="relative overflow-visible rounded-[24px] bg-gradient-to-b from-[#BAE6FD] via-[#E0F2FE] to-[#F8FBF5] border border-[#CCE7F5] px-4 sm:px-6 pt-5 pb-4 shadow-sm space-y-3">
        {/* 1. TOP HEADER WITH HSK LEVEL DROPDOWN SELECTOR */}
        <div className="flex items-center justify-between gap-3">
          <div>
            <h2 className="text-xl sm:text-2xl font-extrabold text-[#1E293B] tracking-tight">
              Kosakata New HSK
            </h2>
            <p className="text-xs text-slate-500 mt-0.5 font-medium">
              Standar Baru HSK 3.0 (5.400 Kata)
            </p>
          </div>

          {/* HSK Dropdown Button */}
          <div className="relative">
            <button
              type="button"
              onClick={() => setShowDropdown((v) => !v)}
              className="inline-flex items-center gap-1.5 px-3.5 py-2 rounded-2xl bg-white border border-[#0284C7]/40 shadow-sm text-xs sm:text-sm font-bold text-[#0284C7] hover:bg-sky-50/50 transition-all"
            >
              <span>HSK {selectedHskLevel}</span>
              <ChevronDown className="w-4 h-4" />
            </button>

            {showDropdown && (
              <>
                <div
                  className="fixed inset-0 z-40"
                  onClick={() => setShowDropdown(false)}
                />
                <div className="absolute right-0 mt-2 w-56 bg-white rounded-2xl border border-slate-200 shadow-xl py-1.5 z-50">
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
                        className={`w-full px-4 py-2.5 text-left text-xs sm:text-sm flex items-center justify-between hover:bg-sky-50/70 transition-colors ${
                          isCurrent ? 'font-bold text-[#0284C7] bg-sky-50/50' : 'text-slate-700'
                        }`}
                      >
                        <span>
                          {opt.label} ({opt.count} Kata)
                        </span>
                        {isCurrent && <Check className="w-4 h-4 text-[#0284C7]" />}
                      </button>
                    );
                  })}
                </div>
              </>
            )}
          </div>
        </div>

        {/* 2. SEARCH BAR & RESULT COUNTER PILL */}
        <div className="flex items-center gap-2.5">
          <div className="relative flex-1">
            <Search className="w-4 h-4 text-slate-400 absolute left-3.5 top-1/2 -translate-y-1/2" />
            <input
              type="text"
              value={searchQuery}
              onChange={(e) => setSearchQuery(e.target.value)}
              placeholder={`Cari di HSK ${selectedHskLevel}...`}
              className="w-full pl-10 pr-9 py-2.5 rounded-2xl bg-white border border-slate-200 text-sm text-slate-800 placeholder:text-slate-400 focus:outline-none focus:ring-2 focus:ring-sky-300 focus:border-[#0284C7]"
            />
            {searchQuery && (
              <button
                type="button"
                onClick={() => setSearchQuery('')}
                className="absolute right-3 top-1/2 -translate-y-1/2 text-slate-400 hover:text-slate-600"
                aria-label="Hapus pencarian"
              >
                <X className="w-4 h-4" />
              </button>
            )}
          </div>

          <div className="shrink-0 px-3 py-2.5 rounded-xl bg-[#E0F2FE] border border-[#0284C7]/25 text-xs font-bold text-[#0284C7]">
            {filteredList.length} Kata
          </div>
        </div>

        {/* 3. CATEGORY FILTER CHIPS */}
        <div className="flex items-center gap-2 overflow-x-auto pb-1">
          {categories.map((cat) => {
            const isSelected = selectedCategory === cat;
            return (
              <button
                key={cat}
                type="button"
                onClick={() => setSelectedCategory(cat)}
                className={`px-3.5 py-1.5 rounded-full text-xs whitespace-nowrap border transition-all ${
                  isSelected
                    ? 'bg-[#0284C7] text-white border-[#0284C7] font-bold shadow-sm'
                    : 'bg-white text-slate-700 border-slate-200 font-medium hover:bg-slate-50'
                }`}
              >
                {cat}
              </button>
            );
          })}
        </div>
      </div>

      {/* 4. KOTAK-KOTAK KECIL GRID (3 cols Mobile / 4 cols Tablet / 6 cols Laptop — exact APK HskWordSmallTile) */}
      {loading ? (
        <div className="grid grid-cols-3 sm:grid-cols-4 lg:grid-cols-6 gap-2.5">
          {Array.from({ length: 18 }).map((_, i) => (
            <div key={i} className="h-24 rounded-2xl bg-white border border-slate-200/70 animate-pulse" />
          ))}
        </div>
      ) : filteredList.length === 0 ? (
        <div className="bg-white rounded-3xl border border-slate-200/80 p-10 text-center">
          <p className="font-bold text-slate-800">Kata tidak ditemukan di HSK {selectedHskLevel}</p>
          <p className="text-xs text-slate-500 mt-1">
            Coba gunakan kata kunci lain atau pilih level HSK yang berbeda.
          </p>
        </div>
      ) : (
        <div className="grid grid-cols-3 sm:grid-cols-4 lg:grid-cols-6 gap-2.5">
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
                className="bg-white rounded-2xl border border-slate-200/90 shadow-sm hover:shadow-md hover:border-sky-300 active:scale-95 transition-all p-3 flex flex-col items-center justify-center text-center min-h-[96px]"
              >
                <span className="font-hanzi text-xl sm:text-2xl font-bold text-[#1E293B] leading-tight">
                  {word.hanzi}
                </span>
                <span className="text-[11px] font-semibold text-[#0284C7] mt-1 line-clamp-1">
                  {word.pinyin}
                </span>
                <span className="text-[11px] text-slate-500 mt-0.5 line-clamp-1">
                  {meaning}
                </span>
              </button>
            );
          })}
        </div>
      )}

      {/* 5. DETAIL POPUP DIALOG (HskWordDetailDialog) */}
      {detailWord && (
        <div className="fixed inset-0 z-50 bg-slate-900/50 backdrop-blur-sm flex items-center justify-center p-4">
          <div className="bg-white rounded-3xl max-w-sm w-full p-6 shadow-2xl space-y-4 relative">
            <button
              type="button"
              onClick={() => setDetailWord(null)}
              className="absolute top-4 right-4 w-8 h-8 rounded-full bg-slate-100 hover:bg-slate-200 flex items-center justify-center text-slate-600"
              aria-label="Tutup"
            >
              <X className="w-4 h-4" />
            </button>

            <div className="flex items-center gap-2">
              <span className="px-2.5 py-0.5 rounded-full bg-[#E0F2FE] text-[#0284C7] text-xs font-bold">
                HSK {selectedHskLevel}
              </span>
              {detailWord.category && (
                <span className="px-2.5 py-0.5 rounded-full bg-slate-100 text-slate-600 text-xs font-medium">
                  {detailWord.category}
                </span>
              )}
            </div>

            <div className="text-center py-3">
              <p className="font-hanzi text-5xl font-bold text-[#1E293B]">{detailWord.hanzi}</p>
              <p className="text-base font-bold text-[#0284C7] mt-2">{detailWord.pinyin}</p>
              <p className="text-base font-semibold text-slate-800 mt-1">
                {detailWord.id_meaning || detailWord.meaning}
              </p>
              {detailWord.en && (
                <p className="text-xs text-slate-400 mt-1">EN: {detailWord.en}</p>
              )}
            </div>

            <div className="grid grid-cols-2 gap-2.5 pt-2">
              <button
                type="button"
                onClick={() => storyAudioPlayer.speakText(detailWord.hanzi)}
                className="flex items-center justify-center gap-1.5 py-2.5 px-3 rounded-2xl bg-[#E0F2FE] text-[#0284C7] text-xs font-bold hover:bg-sky-200/70 transition-colors"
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
                className="flex items-center justify-center gap-1.5 py-2.5 px-3 rounded-2xl bg-[#0284C7] text-white text-xs font-bold hover:bg-sky-700 transition-colors shadow-sm"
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
    ctx.strokeStyle = '#0F172A';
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
    <div className="fixed inset-0 z-50 bg-slate-900/60 backdrop-blur-sm flex items-center justify-center p-4">
      <div className="bg-white rounded-3xl max-w-sm w-full p-6 shadow-2xl space-y-4">
        <div className="flex items-center justify-between">
          <div>
            <h3 className="font-extrabold text-base text-[#0C4A6E]">Latihan Menulis Hanzi</h3>
            <p className="text-xs text-[#0284C7] font-semibold">
              {word.hanzi} ({word.pinyin}) — {word.id_meaning || word.meaning}
            </p>
          </div>
          <button
            type="button"
            onClick={onClose}
            className="w-8 h-8 rounded-full bg-slate-100 hover:bg-slate-200 flex items-center justify-center text-slate-600"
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
                    ? 'bg-[#0284C7] text-white border-[#0284C7]'
                    : 'bg-slate-50 text-slate-700 border-slate-200'
                }`}
              >
                {ch}
              </button>
            ))}
          </div>
        )}

        {/* Tianzige (田字格) Writing Pad */}
        <div className="relative w-64 h-64 mx-auto rounded-2xl border-2 border-[#7DD3FC] bg-[#F8FBF5] overflow-hidden select-none touch-none">
          {/* Dashed Cross Guide */}
          <div className="pointer-events-none absolute inset-0">
            <div className="absolute top-1/2 inset-x-0 border-t border-dashed border-sky-200" />
            <div className="absolute left-1/2 inset-y-0 border-l border-dashed border-sky-200" />
            <span className="absolute inset-0 flex items-center justify-center font-hanzi text-[150px] text-slate-200/80 leading-none">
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
            className="flex-1 py-2.5 rounded-2xl bg-slate-100 hover:bg-slate-200 text-slate-700 text-xs font-bold inline-flex items-center justify-center gap-1.5"
          >
            <Eraser className="w-4 h-4" /> Hapus
          </button>
          <button
            type="button"
            onClick={() => storyAudioPlayer.speakText(word.hanzi)}
            className="py-2.5 px-4 rounded-2xl bg-[#E0F2FE] hover:bg-sky-200/70 text-[#0284C7] text-xs font-bold inline-flex items-center justify-center gap-1.5"
          >
            <Volume2 className="w-4 h-4" /> Audio
          </button>
          <button
            type="button"
            onClick={() => {
              addXp(5);
              onClose();
            }}
            className="flex-1 py-2.5 rounded-2xl bg-[#22C55E] hover:bg-[#16A34A] text-white text-xs font-bold"
          >
            Selesai (+5 XP)
          </button>
        </div>
      </div>
    </div>
  );
};
