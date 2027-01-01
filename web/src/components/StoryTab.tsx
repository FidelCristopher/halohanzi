import React, { useCallback, useEffect, useMemo, useRef, useState } from 'react';
import {
  ArrowLeft,
  BookOpen,
  CheckCircle2,
  Languages,
  Pause,
  Play,
  Repeat,
  Search,
  SkipBack,
  SkipForward,
  Volume2,
  X,
} from 'lucide-react';
import type { PlaybackSpeed, Sentence, Story, WordToken } from '../types/story';
import { storyAudioPlayer } from '../lib/storyAudioPlayer';
import { loadProgress, markStoryCompleted } from '../lib/progressStore';

const SPEEDS: PlaybackSpeed[] = [0.8, 1.0, 1.2, 1.4];

type StoryIndexItem = Omit<Story, 'sentences' | 'questions'> & {
  sentences?: Sentence[];
  questions?: Story['questions'];
  sentenceCount?: number;
};

interface HskFilterMeta {
  label: string;
  dotBg: string;
  badgeEmoji: string;
}

const HSK_FILTER_ITEMS: HskFilterMeta[] = [
  { label: 'Semua', dotBg: 'bg-[#FF7A1A]/15', badgeEmoji: '📚' },
  { label: 'HSK 1', dotBg: 'bg-[#25B5BD]/15', badgeEmoji: '🌱' },
  { label: 'HSK 2', dotBg: 'bg-[#FFC933]/20', badgeEmoji: '☀️' },
  { label: 'HSK 3', dotBg: 'bg-[#F25444]/15', badgeEmoji: '🔥' },
  { label: 'HSK 4', dotBg: 'bg-[#7E22CE]/15', badgeEmoji: '🚀' },
  { label: 'HSK 5', dotBg: 'bg-[#0284C7]/15', badgeEmoji: '⭐' },
  { label: 'HSK 6', dotBg: 'bg-[#15803D]/15', badgeEmoji: '👑' },
];

const isCjkChar = (ch: string): boolean => /[\u4e00-\u9fff]/.test(ch);

interface RubyCell {
  char: string;
  pinyin: string;
  token?: WordToken;
}

function getCoverSrc(story: { coverImage?: string; coverImageName?: string }): string | undefined {
  if (story.coverImage) return story.coverImage;
  if (story.coverImageName) return `/assets/drawable/${story.coverImageName}.jpg`;
  return undefined;
}

function getBookCoverGradient(level: string): string {
  switch (level.toUpperCase()) {
    case 'HSK 1':
      return 'linear-gradient(180deg, #25B5BD 0%, #0E7C86 100%)';
    case 'HSK 2':
      return 'linear-gradient(180deg, #FF7A1A 0%, #E05310 100%)';
    case 'HSK 3':
      return 'linear-gradient(180deg, #F25444 0%, #B91C1C 100%)';
    default:
      return 'linear-gradient(180deg, #7E22CE 0%, #4C1D95 100%)';
  }
}

function buildRubyCells(sentence: Sentence): RubyCell[] {
  const chars = Array.from(sentence.hanzi);
  const rawSyllables = sentence.pinyin
    .replace(/[“”"'.,!?;:()（）【】《》，。！？；：、—…·\-]/g, ' ')
    .split(/\s+/)
    .filter(Boolean);

  const tokenMap = new Map<number, WordToken>();
  for (const tok of sentence.tokens ?? []) {
    if (!tok.hanzi) continue;
    let searchFrom = 0;
    while (searchFrom < sentence.hanzi.length) {
      const idx = sentence.hanzi.indexOf(tok.hanzi, searchFrom);
      if (idx === -1) break;
      for (let k = idx; k < idx + tok.hanzi.length; k++) {
        if (!tokenMap.has(k)) tokenMap.set(k, tok);
      }
      searchFrom = idx + tok.hanzi.length;
    }
  }

  let sylIdx = 0;
  return chars.map((ch, idx) => {
    if (isCjkChar(ch)) {
      const py = sylIdx < rawSyllables.length ? rawSyllables[sylIdx++] : '';
      return { char: ch, pinyin: py, token: tokenMap.get(idx) };
    }
    return { char: ch, pinyin: '', token: tokenMap.get(idx) };
  });
}

export const StoryTab: React.FC = () => {
  const [stories, setStories] = useState<StoryIndexItem[]>([]);
  const [loading, setLoading] = useState(true);
  const [selectedLevel, setSelectedLevel] = useState('Semua');
  const [query, setQuery] = useState('');
  const [activeStory, setActiveStory] = useState<Story | null>(null);
  const [loadingStory, setLoadingStory] = useState(false);

  useEffect(() => {
    let cancelled = false;
    async function loadStories() {
      try {
        const idxRes = await fetch('/data/stories_index.json');
        if (idxRes.ok) {
          const data = await idxRes.json();
          const list = Array.isArray(data) ? data : Array.isArray(data?.stories) ? data.stories : [];
          if (!cancelled) {
            setStories(list);
            setLoading(false);
            return;
          }
        }
      } catch {
        // fallback below
      }
      try {
        const res = await fetch('/data/stories.json');
        if (res.ok) {
          const data = await res.json();
          if (!cancelled && Array.isArray(data)) setStories(data);
        }
      } catch {
        // ignore
      } finally {
        if (!cancelled) setLoading(false);
      }
    }
    loadStories();
    return () => {
      cancelled = true;
    };
  }, []);

  const openStory = async (item: StoryIndexItem) => {
    if (item.sentences && item.sentences.length > 0) {
      setActiveStory(item as Story);
      return;
    }
    setLoadingStory(true);
    try {
      const res = await fetch(`/data/stories/${encodeURIComponent(item.id)}.json`);
      if (res.ok) {
        const full = (await res.json()) as Story;
        setActiveStory(full);
      }
    } finally {
      setLoadingStory(false);
    }
  };

  const levelCounts = useMemo(() => {
    const counts: Record<string, number> = { Semua: stories.length };
    for (const s of stories) {
      counts[s.level] = (counts[s.level] ?? 0) + 1;
    }
    return counts;
  }, [stories]);

  const visibleHskFilters = useMemo(() => {
    return HSK_FILTER_ITEMS.filter(
      (item) => item.label === 'Semua' || (levelCounts[item.label] ?? 0) > 0,
    );
  }, [levelCounts]);

  const filtered = useMemo(() => {
    const q = query.trim().toLowerCase();
    return stories.filter((s) => {
      if (selectedLevel !== 'Semua' && s.level.toLowerCase() !== selectedLevel.toLowerCase()) {
        return false;
      }
      if (!q) return true;
      return (
        s.titleHanzi.toLowerCase().includes(q) ||
        s.titlePinyin.toLowerCase().includes(q) ||
        s.titleTranslation.toLowerCase().includes(q) ||
        s.description.toLowerCase().includes(q) ||
        s.category.toLowerCase().includes(q)
      );
    });
  }, [stories, selectedLevel, query]);

  if (loadingStory) {
    return (
      <div className="max-w-3xl mx-auto py-16 text-center text-[#7A6E67] font-bold">
        Memuat cerita...
      </div>
    );
  }

  if (activeStory) {
    return (
      <StoryReaderView
        story={activeStory}
        onBack={() => {
          storyAudioPlayer.stop();
          setActiveStory(null);
        }}
      />
    );
  }

  return (
    <div className="space-y-6 pb-10">
      {/* Header Cerita — Morning Sky Gradient fading seamlessly to Pure White + Soft Clouds (1-to-1 StoryListScreen.kt) */}
      <div className="relative overflow-hidden rounded-[26px] bg-gradient-to-b from-[#C8E9FF] via-[#E6F5FF] to-white border border-[#F0E4D7] px-6 pt-7 pb-6 shadow-sm">
        {/* Soft Decorative Clouds */}
        <div className="pointer-events-none absolute -top-5 left-10 w-32 h-14 rounded-full bg-white/70 blur-lg" />
        <div className="pointer-events-none absolute top-4 right-10 w-40 h-16 rounded-full bg-white/65 blur-xl" />
        <div className="pointer-events-none absolute bottom-10 left-1/3 w-28 h-12 rounded-full bg-white/55 blur-lg" />

        <div className="relative z-10 space-y-5">
          <div className="flex items-end justify-between gap-4">
            <div className="max-w-[60%]">
              <h2 className="text-[30px] font-extrabold text-[#2E140B] tracking-tight leading-tight">
                Cerita
              </h2>
              <p className="text-[13.5px] font-medium text-[#7A6E67] mt-1">
                Temukan cerita Mandarin favoritmu dengan audio native &amp; Pinyin
              </p>
            </div>
            <img
              src="/assets/drawable/mascot_red_panda_branch.png"
              alt="Maskot Red Panda di Dahan Pohon"
              className="w-36 sm:w-44 h-auto object-contain -mr-4 -mb-3 select-none pointer-events-none drop-shadow-sm"
              onError={(e) => {
                (e.currentTarget as HTMLImageElement).style.display = 'none';
              }}
            />
          </div>

          {/* Solid White Pill Search Bar (HaloBorder + HaloEspresso icon + HaloOrange focus) */}
          <div className="relative">
            <Search className="w-5 h-5 text-[#2E140B] absolute left-4 top-1/2 -translate-y-1/2" />
            <input
              type="text"
              value={query}
              onChange={(e) => setQuery(e.target.value)}
              placeholder="Cari judul cerita & topik..."
              className="w-full pl-12 pr-10 py-3 rounded-full bg-white border border-[#F0E4D7] shadow-sm text-sm font-semibold text-[#2E140B] placeholder:text-[#7A6E67] placeholder:font-normal focus:outline-none focus:ring-2 focus:ring-[#FF7A1A]/35 focus:border-[#FF7A1A]"
            />
            {query && (
              <button
                type="button"
                onClick={() => setQuery('')}
                className="absolute right-3.5 top-1/2 -translate-y-1/2 text-[#7A6E67] hover:text-[#2E140B]"
                aria-label="Hapus pencarian"
              >
                <X className="w-4 h-4" />
              </button>
            )}
          </div>
        </div>
      </div>

      {/* Horizontal HSK Level Filter Pills — Exact StoryListScreen.kt (HaloSoftYellow + HaloOrange active) */}
      <div className="flex items-center gap-3 overflow-x-auto no-scrollbar pb-1 px-1">
        {visibleHskFilters.map((item) => {
          const isSelected = selectedLevel.toLowerCase() === item.label.toLowerCase();
          return (
            <button
              key={item.label}
              type="button"
              onClick={() => setSelectedLevel(item.label)}
              className={`inline-flex items-center gap-2 px-4 py-2 rounded-full text-[13px] whitespace-nowrap transition-all border ${
                isSelected
                  ? 'bg-[#FFEFB5] text-[#2E140B] border-[#FF7A1A] border-[1.5px] font-extrabold shadow-sm'
                  : 'bg-white text-[#2E140B] border-[#F0E4D7] font-bold hover:bg-[#FFF5EA]'
              }`}
            >
              <span
                className={`w-6 h-6 rounded-full flex items-center justify-center text-[13px] ${item.dotBg}`}
              >
                {item.badgeEmoji}
              </span>
              <span>{item.label}</span>
            </button>
          );
        })}
      </div>

      {/* Section Header */}
      <div className="flex items-center justify-between px-1">
        <h3 className="text-[18px] font-extrabold text-[#2E140B]">
          {selectedLevel === 'Semua'
            ? `Cerita Populer (${filtered.length})`
            : `Cerita ${selectedLevel} (${filtered.length})`}
        </h3>
        {(selectedLevel !== 'Semua' || query.trim() !== '') && (
          <button
            type="button"
            onClick={() => {
              setSelectedLevel('Semua');
              setQuery('');
            }}
            className="text-[13px] font-bold text-[#E06008] underline underline-offset-2 hover:text-[#FF7A1A]"
          >
            Lihat semua
          </button>
        )}
      </div>

      {/* Book Cover Library Grid (2 cols Mobile / 3 cols Tablet+ — 1-to-1 BookCoverStoryCard) */}
      {loading ? (
        <div className="grid grid-cols-2 sm:grid-cols-3 gap-x-5 gap-y-7 px-1">
          {Array.from({ length: 6 }).map((_, i) => (
            <div key={i} className="space-y-3">
              <div className="aspect-[3/4] rounded-tl-[6px] rounded-bl-[6px] rounded-tr-[16px] rounded-br-[16px] bg-[#FFF5EA] border border-[#F0E4D7] animate-pulse" />
              <div className="h-4 w-4/5 rounded bg-[#FFF5EA] animate-pulse" />
              <div className="h-3 w-1/2 rounded bg-[#FFF5EA] animate-pulse" />
            </div>
          ))}
        </div>
      ) : filtered.length === 0 ? (
        <div className="bg-white rounded-[22px] border border-[#F0E4D7] p-10 text-center shadow-sm">
          <p className="text-4xl mb-2">📚</p>
          <p className="font-extrabold text-[#2E140B]">Belum ada cerita di filter ini</p>
          <p className="text-sm text-[#7A6E67] mt-1">
            Coba pilih level HSK lain atau hapus kata pencarian.
          </p>
        </div>
      ) : (
        <div className="grid grid-cols-2 sm:grid-cols-3 gap-x-5 gap-y-7 px-1">
          {filtered.map((story) => {
            const coverSrc = getCoverSrc(story);
            const sentenceTotal = story.sentences?.length ?? story.sentenceCount ?? 0;
            return (
              <button
                key={story.id}
                type="button"
                onClick={() => openStory(story)}
                className="group text-left flex flex-col focus:outline-none"
              >
                {/* Vertical Book Cover with Spine Shadow + Top-Right Peach Ribbon Tag (aspect-[3/4]) */}
                <div
                  className="relative w-full aspect-[3/4] rounded-tl-[6px] rounded-bl-[6px] rounded-tr-[16px] rounded-br-[16px] overflow-hidden shadow-[0_6px_16px_rgba(46,20,11,0.16)] group-hover:shadow-[0_10px_24px_rgba(46,20,11,0.22)] group-hover:-translate-y-0.5 transition-all"
                  style={{ background: getBookCoverGradient(story.level) }}
                >
                  {coverSrc ? (
                    <>
                      <img
                        src={coverSrc}
                        alt={story.titleTranslation}
                        loading="lazy"
                        className="w-full h-full object-cover group-hover:scale-105 transition-transform duration-300"
                        onError={(e) => {
                          (e.currentTarget as HTMLImageElement).style.display = 'none';
                        }}
                      />
                      {/* Bottom scrim so Hanzi title is always crisp */}
                      <div
                        className="absolute inset-x-0 bottom-0 h-[48%]"
                        style={{
                          background:
                            'linear-gradient(180deg, rgba(30,16,8,0) 0%, rgba(30,16,8,0.82) 100%)',
                        }}
                      />
                    </>
                  ) : (
                    <div className="w-full h-full flex items-center justify-center -translate-y-3">
                      <span className="text-5xl">{story.coverEmoji || '📖'}</span>
                    </div>
                  )}

                  {/* Left Book Spine 3D Shadow Strip */}
                  <div
                    className="pointer-events-none absolute inset-y-0 left-0 w-3"
                    style={{
                      background:
                        'linear-gradient(90deg, rgba(0,0,0,0.24) 0%, rgba(255,255,255,0.16) 40%, rgba(0,0,0,0.10) 70%, rgba(0,0,0,0) 100%)',
                    }}
                  />

                  {/* Top-Right Peach Ribbon Tag (HSK Level) */}
                  <span className="absolute top-3 right-0 px-2.5 py-1 rounded-l-[8px] bg-[#FDE6C4] text-[#2E140B] text-[10.5px] font-extrabold shadow-sm">
                    {story.level}
                  </span>

                  {/* Large Hanzi Title on Book Cover Bottom */}
                  <div className="absolute inset-x-0 bottom-0 pl-3.5 pr-2.5 pb-2.5">
                    <p className="font-hanzi text-[16px] font-extrabold text-white leading-snug line-clamp-2 drop-shadow-sm">
                      {story.titleHanzi}
                    </p>
                  </div>
                </div>

                {/* Indonesian Title Below Cover */}
                <p className="mt-3 text-[13.5px] font-extrabold text-[#2E140B] leading-snug line-clamp-2 group-hover:text-[#E06008] transition-colors">
                  {story.titleTranslation}
                </p>

                {/* Small Icon + Duration / Sentences Subtitle */}
                <div className="mt-1.5 flex items-center gap-1.5">
                  <span className="w-[18px] h-[18px] rounded-full bg-[#FFEFB5] flex items-center justify-center shrink-0">
                    <BookOpen className="w-2.5 h-2.5 text-[#FF7A1A]" />
                  </span>
                  <span className="text-[11.5px] font-semibold text-[#7A6E67] truncate">
                    {story.estimatedReadMinutes} mnt
                    {sentenceTotal > 0 ? ` · ${sentenceTotal} kalimat` : ''}
                  </span>
                </div>
              </button>
            );
          })}
        </div>
      )}
    </div>
  );
};

interface StoryReaderViewProps {
  story: Story;
  onBack: () => void;
}

const StoryReaderView: React.FC<StoryReaderViewProps> = ({ story, onBack }) => {
  const initialPrefs = useMemo(() => loadProgress(), []);
  const [speedIdx, setSpeedIdx] = useState<number>(() => {
    const found = SPEEDS.indexOf(initialPrefs.defaultAudioSpeed);
    return found >= 0 ? found : 1;
  });
  const [playingIdx, setPlayingIdx] = useState<number | null>(null);
  const [isPlayingAll, setIsPlayingAll] = useState(false);
  const [isLooping, setIsLooping] = useState(false);
  const [showPinyin, setShowPinyin] = useState(initialPrefs.showPinyinByDefault);
  const [showTranslation, setShowTranslation] = useState(true);
  const [selectedToken, setSelectedToken] = useState<WordToken | null>(null);
  const [answers, setAnswers] = useState<Record<string, number>>({});
  const [completedBanner, setCompletedBanner] = useState(false);

  const speed = SPEEDS[speedIdx];
  const autoPlayRef = useRef(false);
  const loopRef = useRef(false);
  const speedRef = useRef(speed);
  speedRef.current = speed;
  loopRef.current = isLooping;

  useEffect(() => {
    return () => {
      autoPlayRef.current = false;
      storyAudioPlayer.stop();
    };
  }, []);

  const playAtIndex = useCallback(
    (idx: number, continuous: boolean) => {
      if (story.sentences.length === 0) return;
      if (idx < 0 || idx >= story.sentences.length) {
        if (continuous && loopRef.current) {
          playAtIndex(0, true);
        } else {
          autoPlayRef.current = false;
          setIsPlayingAll(false);
          setPlayingIdx(null);
        }
        return;
      }
      const sent = story.sentences[idx];
      autoPlayRef.current = continuous;
      setIsPlayingAll(continuous);
      setPlayingIdx(idx);

      storyAudioPlayer.playSentence({
        storyId: story.id,
        sentenceId: sent.id,
        hanziFallback: sent.hanzi,
        speed: speedRef.current,
        onEnd: () => {
          if (autoPlayRef.current) {
            playAtIndex(idx + 1, true);
          } else {
            setPlayingIdx((curr) => (curr === idx ? null : curr));
          }
        },
      });
    },
    [story],
  );

  const stopAll = () => {
    autoPlayRef.current = false;
    setIsPlayingAll(false);
    setPlayingIdx(null);
    storyAudioPlayer.stop();
  };

  const cycleSpeed = () => {
    const nextIdx = (speedIdx + 1) % SPEEDS.length;
    setSpeedIdx(nextIdx);
    storyAudioPlayer.setSpeed(SPEEDS[nextIdx]);
  };

  const handleSelectAnswer = (questionId: string, optionIdx: number) => {
    const next = { ...answers, [questionId]: optionIdx };
    setAnswers(next);
    if (Object.keys(next).length === story.questions.length) {
      markStoryCompleted(story.id);
      setCompletedBanner(true);
    }
  };

  const coverSrc = getCoverSrc(story);
  const progressRatio =
    playingIdx !== null && story.sentences.length > 0
      ? ((playingIdx + 1) / story.sentences.length) * 100
      : 0;

  return (
    <div className="max-w-3xl mx-auto space-y-5 pb-36">
      {/* Sticky Reader Header — Exact APK Parity (Back + 拼 Pinyin + Translate icon) */}
      <div className="sticky top-0 z-30 bg-white/95 backdrop-blur-md py-3 -mx-2 px-2 flex items-center justify-between gap-2 border-b border-[#F0E4D7]">
        <button
          type="button"
          onClick={onBack}
          className="inline-flex items-center gap-1.5 px-3.5 py-2 rounded-full bg-white border border-[#F0E4D7] text-xs sm:text-sm font-extrabold text-[#2E140B] hover:bg-[#FFF5EA] shadow-sm transition-colors"
        >
          <ArrowLeft className="w-4 h-4" /> Kembali
        </button>

        <div className="flex items-center gap-2">
          <button
            type="button"
            onClick={() => setShowPinyin((v) => !v)}
            className={`px-3.5 py-1.5 rounded-full text-xs font-extrabold border transition-all ${
              showPinyin
                ? 'bg-[#FFEFB5] text-[#2E140B] border-[#FF7A1A]'
                : 'bg-white text-[#7A6E67] border-[#F0E4D7]'
            }`}
          >
            拼 Pinyin
          </button>
          <button
            type="button"
            onClick={() => setShowTranslation((v) => !v)}
            aria-label="Toggle Terjemahan"
            className={`w-9 h-9 rounded-full flex items-center justify-center border transition-all ${
              showTranslation
                ? 'bg-[#25B5BD]/15 text-[#0E7C86] border-[#25B5BD]'
                : 'bg-white text-[#7A6E67] border-[#F0E4D7]'
            }`}
          >
            <Languages className="w-4 h-4" />
          </button>
        </div>
      </div>

      {/* Cover Banner + Story Title Card */}
      <div className="bg-white rounded-3xl border border-[#F0E4D7] overflow-hidden shadow-sm">
        {coverSrc && (
          <div className="h-44 sm:h-52 w-full bg-[#FFF5EA] overflow-hidden">
            <img
              src={coverSrc}
              alt={story.titleTranslation}
              className="w-full h-full object-cover"
              onError={(e) => {
                (e.currentTarget as HTMLImageElement).style.display = 'none';
              }}
            />
          </div>
        )}
        <div className="p-5 sm:p-6">
          <div className="flex items-center gap-2 text-xs font-extrabold">
            <span className="px-2.5 py-0.5 rounded-full bg-[#FFEFB5] text-[#2E140B]">
              {story.level}
            </span>
            <span className="text-[#F0E4D7]">•</span>
            <span className="text-[#7A6E67]">{story.category}</span>
          </div>
          <h2 className="font-hanzi text-2xl sm:text-3xl font-extrabold text-[#2E140B] mt-2">
            {story.titleHanzi}
          </h2>
          <p className="text-sm font-bold text-[#25B5BD] mt-1">{story.titlePinyin}</p>
          <p className="text-base font-bold text-[#2E140B]/80 mt-1">{story.titleTranslation}</p>
        </div>
      </div>

      {/* Numbered KaraokeSentenceCard List */}
      <div className="space-y-3.5">
        {story.sentences.map((sent, idx) => {
          const isPlaying = playingIdx === idx;
          const cells = buildRubyCells(sent);
          return (
            <div
              key={sent.id}
              className={`bg-white rounded-3xl border p-5 transition-all ${
                isPlaying
                  ? 'border-[#25B5BD] ring-2 ring-[#25B5BD]/20 shadow-md bg-[#25B5BD]/[0.04]'
                  : 'border-[#F0E4D7] shadow-sm'
              }`}
            >
              <div className="flex items-start justify-between gap-3">
                <div className="space-y-3 flex-1">
                  <div className="flex items-center gap-2">
                    <span
                      className={`w-6 h-6 rounded-full text-xs font-extrabold flex items-center justify-center ${
                        isPlaying
                          ? 'bg-[#25B5BD] text-white'
                          : 'bg-[#FFF5EA] text-[#7A6E67] border border-[#F0E4D7]'
                      }`}
                    >
                      {idx + 1}
                    </span>
                  </div>

                  {/* Full Pinyin Above 100% Hanzi */}
                  <div className="flex flex-wrap items-end gap-x-1 gap-y-2 leading-none">
                    {cells.map((cell, ci) => {
                      const clickable = Boolean(cell.token);
                      return (
                        <span
                          key={`${sent.id}_c_${ci}`}
                          onClick={
                            cell.token
                              ? () => {
                                  setSelectedToken(cell.token!);
                                  storyAudioPlayer.speakText(cell.token!.hanzi, speed);
                                }
                              : undefined
                          }
                          className={`inline-flex flex-col items-center px-0.5 rounded-lg transition-colors ${
                            clickable ? 'cursor-pointer hover:bg-[#FFEFB5]/70' : ''
                          } ${isPlaying ? 'text-[#0E7C86]' : 'text-[#2E140B]'}`}
                        >
                          {showPinyin && (
                            <span className="text-[11px] font-bold text-[#25B5BD] h-3.5 leading-none mb-1">
                              {cell.pinyin}
                            </span>
                          )}
                          <span
                            className={`font-hanzi text-xl sm:text-2xl ${
                              clickable
                                ? 'underline decoration-[#FF7A1A]/50 decoration-dotted underline-offset-4'
                                : ''
                            }`}
                          >
                            {cell.char}
                          </span>
                        </span>
                      );
                    })}
                  </div>

                  {showTranslation && (
                    <p className="text-sm text-[#7A6E67] font-medium leading-relaxed pt-2 border-t border-[#F0E4D7]/70">
                      {sent.translation}
                    </p>
                  )}
                </div>

                {/* Per-Sentence Teal #25B5BD Speaker Button */}
                <button
                  type="button"
                  onClick={() => (isPlaying ? stopAll() : playAtIndex(idx, false))}
                  aria-label={isPlaying ? 'Hentikan audio' : 'Putar audio kalimat'}
                  className={`w-10 h-10 rounded-full shrink-0 flex items-center justify-center transition-all ${
                    isPlaying
                      ? 'bg-[#25B5BD] text-white shadow-md shadow-[#25B5BD]/30'
                      : 'bg-[#25B5BD]/15 text-[#0E7C86] hover:bg-[#25B5BD]/25'
                  }`}
                >
                  <Volume2 className="w-4 h-4" />
                </button>
              </div>
            </div>
          );
        })}
      </div>

      {/* Selected Vocab Popup */}
      {selectedToken && (
        <div className="fixed bottom-44 md:bottom-28 right-4 left-4 md:left-auto md:w-96 z-50 bg-[#2E140B] text-white rounded-3xl p-4 shadow-xl flex items-center justify-between gap-3">
          <div>
            <p className="font-hanzi text-xl font-bold">{selectedToken.hanzi}</p>
            <p className="text-xs text-[#FFC933] font-bold">{selectedToken.pinyin}</p>
            <p className="text-sm text-[#FFF5EA] mt-0.5">{selectedToken.translation}</p>
          </div>
          <div className="flex items-center gap-2">
            <button
              type="button"
              onClick={() => storyAudioPlayer.speakText(selectedToken.hanzi, speed)}
              className="w-9 h-9 rounded-xl bg-[#25B5BD] hover:bg-[#0E7C86] text-white flex items-center justify-center"
              aria-label="Ucapkan kata"
            >
              <Volume2 className="w-4 h-4" />
            </button>
            <button
              type="button"
              onClick={() => setSelectedToken(null)}
              className="px-3 py-1.5 rounded-xl bg-white/15 hover:bg-white/25 text-xs font-bold"
            >
              Tutup
            </button>
          </div>
        </div>
      )}

      {/* Comprehension Questions */}
      {story.questions.length > 0 && (
        <section className="bg-white rounded-3xl border border-[#F0E4D7] p-6 space-y-5 shadow-sm">
          <div className="flex items-center justify-between">
            <h3 className="font-extrabold text-lg text-[#2E140B] flex items-center gap-2">
              <CheckCircle2 className="w-5 h-5 text-[#25B5BD]" /> Kuis Pemahaman
            </h3>
            {completedBanner && (
              <span className="text-xs font-extrabold text-[#0E7C86] bg-[#25B5BD]/15 px-3 py-1 rounded-full">
                +25 XP Selesai!
              </span>
            )}
          </div>
          {story.questions.map((q, qi) => {
            const chosen = answers[q.id];
            return (
              <div key={q.id} className="space-y-2.5">
                <p className="font-bold text-sm text-[#2E140B]">
                  {qi + 1}. {q.questionText}
                </p>
                <div className="grid grid-cols-1 gap-2">
                  {q.options.map((opt, oi) => {
                    const isSelected = chosen === oi;
                    const isCorrect = oi === q.correctAnswerIndex;
                    let cls =
                      'bg-[#FFF5EA]/50 border-[#F0E4D7] text-[#2E140B] hover:bg-[#FFF5EA]';
                    if (chosen !== undefined) {
                      if (isCorrect)
                        cls =
                          'bg-[#25B5BD]/15 border-[#25B5BD] text-[#0E7C86] font-bold';
                      else if (isSelected)
                        cls =
                          'bg-[#FFE4E6] border-[#F25444] text-[#BE123C] font-semibold';
                    }
                    return (
                      <button
                        key={oi}
                        type="button"
                        onClick={() => handleSelectAnswer(q.id, oi)}
                        className={`text-left px-4 py-2.5 rounded-2xl border text-sm transition-all ${cls}`}
                      >
                        {opt}
                      </button>
                    );
                  })}
                </div>
                {chosen !== undefined && q.explanation && (
                  <p className="text-xs text-[#7A6E67] bg-[#FFF5EA] px-3.5 py-2 rounded-xl border border-[#F0E4D7]">
                    {q.explanation}
                  </p>
                )}
              </div>
            );
          })}
        </section>
      )}

      {/* Fixed Bottom Audio Player Bar — Teal #25B5BD Play Button + Warm HaloHanzi Styling */}
      <div className="fixed bottom-20 lg:bottom-6 inset-x-0 z-30 px-3 sm:px-6 pointer-events-none">
        <div className="pointer-events-auto max-w-2xl mx-auto bg-white/95 backdrop-blur-md border border-[#F0E4D7] shadow-[0_8px_24px_rgba(46,20,11,0.14)] rounded-[24px] px-4 sm:px-6 py-3 space-y-2.5">
          {/* Teal Progress Bar */}
          <div className="flex items-center gap-3">
            <span className="text-[11px] font-bold text-[#7A6E67] w-9 text-right">
              {playingIdx !== null ? playingIdx + 1 : 0}/{story.sentences.length}
            </span>
            <div className="flex-1 h-2 bg-[#FFF5EA] rounded-full overflow-hidden">
              <div
                className="h-full bg-[#25B5BD] rounded-full transition-all duration-300"
                style={{ width: `${progressRatio}%` }}
              />
            </div>
          </div>

          {/* Controls: Repeat | Prev | Large Teal #25B5BD Play/Pause | Next | Soft Yellow Speed Pill */}
          <div className="flex items-center justify-between">
            <button
              type="button"
              onClick={() => setIsLooping((v) => !v)}
              aria-label="Ulangi cerita"
              className={`w-9 h-9 rounded-full flex items-center justify-center transition-all ${
                isLooping
                  ? 'bg-[#25B5BD]/15 text-[#25B5BD]'
                  : 'text-[#7A6E67] hover:bg-[#FFF5EA]'
              }`}
            >
              <Repeat className="w-4 h-4" />
            </button>

            <div className="flex items-center gap-4">
              <button
                type="button"
                onClick={() => playAtIndex(Math.max(0, (playingIdx ?? 0) - 1), isPlayingAll)}
                aria-label="Kalimat sebelumnya"
                className="w-9 h-9 rounded-full text-[#2E140B] hover:bg-[#FFF5EA] flex items-center justify-center"
              >
                <SkipBack className="w-5 h-5" />
              </button>

              <button
                type="button"
                onClick={() =>
                  isPlayingAll || playingIdx !== null ? stopAll() : playAtIndex(0, true)
                }
                aria-label={isPlayingAll || playingIdx !== null ? 'Jeda' : 'Putar semua'}
                className="w-12 h-12 rounded-full bg-[#25B5BD] hover:bg-[#0E7C86] text-white shadow-md shadow-[#25B5BD]/35 flex items-center justify-center transition-transform active:scale-95"
              >
                {isPlayingAll || playingIdx !== null ? (
                  <Pause className="w-5 h-5" />
                ) : (
                  <Play className="w-5 h-5 ml-0.5" />
                )}
              </button>

              <button
                type="button"
                onClick={() =>
                  playAtIndex(
                    Math.min(story.sentences.length - 1, (playingIdx ?? -1) + 1),
                    isPlayingAll,
                  )
                }
                aria-label="Kalimat berikutnya"
                className="w-9 h-9 rounded-full text-[#2E140B] hover:bg-[#FFF5EA] flex items-center justify-center"
              >
                <SkipForward className="w-5 h-5" />
              </button>
            </div>

            <button
              type="button"
              onClick={cycleSpeed}
              className="px-3 py-1.5 rounded-full bg-[#FFEFB5] text-[#2E140B] border border-[#FFD88A] text-xs font-extrabold hover:bg-[#FFE48A] transition-colors"
            >
              {speed.toFixed(1)}X
            </button>
          </div>
        </div>
      </div>
    </div>
  );
};
