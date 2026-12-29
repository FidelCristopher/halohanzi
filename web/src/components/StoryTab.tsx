import React, { useCallback, useEffect, useMemo, useRef, useState } from 'react';
import {
  ArrowLeft,
  CheckCircle2,
  Clock,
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
};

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
  const [selectedCategory, setSelectedCategory] = useState('Semua Topik');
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

  // Level counts matching APK StoryListScreen.kt
  const levelCounts = useMemo(() => {
    const counts: Record<string, number> = { Semua: stories.length };
    for (const s of stories) {
      counts[s.level] = (counts[s.level] ?? 0) + 1;
    }
    return counts;
  }, [stories]);

  const hskLevels = useMemo(() => {
    const base = ['Semua', 'HSK 1', 'HSK 2', 'HSK 3'];
    for (const lvl of ['HSK 4', 'HSK 5', 'HSK 6']) {
      if ((levelCounts[lvl] ?? 0) > 0) base.push(lvl);
    }
    return base;
  }, [levelCounts]);

  const categories = useMemo(() => {
    const list = ['Semua Topik'];
    for (const s of stories) {
      const primary = (s.category.split('&')[0] ?? s.category).trim();
      if (primary && !list.includes(primary)) list.push(primary);
    }
    return list;
  }, [stories]);

  const filtered = useMemo(() => {
    const q = query.trim().toLowerCase();
    return stories.filter((s) => {
      if (selectedLevel !== 'Semua' && s.level.toLowerCase() !== selectedLevel.toLowerCase()) return false;
      if (selectedCategory !== 'Semua Topik' && !s.category.toLowerCase().includes(selectedCategory.toLowerCase())) {
        return false;
      }
      if (!q) return true;
      return (
        s.titleHanzi.toLowerCase().includes(q) ||
        s.titlePinyin.toLowerCase().includes(q) ||
        s.titleTranslation.toLowerCase().includes(q) ||
        s.description.toLowerCase().includes(q)
      );
    });
  }, [stories, selectedLevel, selectedCategory, query]);

  if (loadingStory) {
    return (
      <div className="max-w-3xl mx-auto py-16 text-center text-slate-500 font-medium">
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
    <div className="space-y-6">
      {/* Header Pustaka Cerita Mandarin — Sky-Blue Gradient to Cream-White + Soft Clouds (1-to-1 APK) */}
      <div className="relative overflow-hidden rounded-[24px] bg-gradient-to-b from-[#BAE6FD] via-[#E0F2FE] to-[#F8FBF5] border border-[#CCE7F5] px-5 sm:px-8 pt-7 pb-6 shadow-sm">
        {/* Soft Decorative Clouds */}
        <div className="pointer-events-none absolute -top-6 right-8 w-36 h-16 rounded-full bg-white/60 blur-xl" />
        <div className="pointer-events-none absolute top-10 left-12 w-28 h-12 rounded-full bg-white/50 blur-lg" />

        <div className="relative z-10 space-y-4">
          <div>
            <h2 className="text-2xl sm:text-3xl font-extrabold text-[#0C4A6E] tracking-tight">
              Pustaka Cerita Mandarin
            </h2>
            <p className="text-sm text-slate-600 mt-1">
              Baca cerita seru dengan audio native, Pinyin penuh, dan kuis pemahaman.
            </p>
          </div>

          {/* White Pill Search Bar */}
          <div className="relative max-w-xl">
            <Search className="w-4 h-4 text-slate-400 absolute left-4 top-1/2 -translate-y-1/2" />
            <input
              type="text"
              value={query}
              onChange={(e) => setQuery(e.target.value)}
              placeholder="Cari judul cerita, Hanzi, atau Pinyin..."
              className="w-full pl-11 pr-10 py-3 rounded-full bg-white border border-sky-100 shadow-sm text-sm text-slate-800 placeholder:text-slate-400 focus:outline-none focus:ring-2 focus:ring-sky-300"
            />
            {query && (
              <button
                type="button"
                onClick={() => setQuery('')}
                className="absolute right-3.5 top-1/2 -translate-y-1/2 text-slate-400 hover:text-slate-600"
                aria-label="Hapus pencarian"
              >
                <X className="w-4 h-4" />
              </button>
            )}
          </div>

          {/* HSK Level Filter Pills with Count Badges */}
          <div className="flex items-center gap-2 overflow-x-auto pb-1">
            {hskLevels.map((lvl) => {
              const active = selectedLevel === lvl;
              const count = levelCounts[lvl] ?? 0;
              return (
                <button
                  key={lvl}
                  type="button"
                  onClick={() => setSelectedLevel(lvl)}
                  className={`px-4 py-1.5 rounded-full text-xs font-bold whitespace-nowrap transition-all border ${
                    active
                      ? 'bg-[#0284C7] text-white border-[#0284C7] shadow-sm'
                      : 'bg-white/90 text-slate-700 border-sky-100 hover:bg-white'
                  }`}
                >
                  {lvl} ({count})
                </button>
              );
            })}
          </div>

          {/* Topic Chips with Rose-Pink Active Pill (1-to-1 APK) */}
          <div className="flex items-center gap-2 overflow-x-auto pb-1">
            {categories.map((cat) => {
              const active = selectedCategory === cat;
              return (
                <button
                  key={cat}
                  type="button"
                  onClick={() => setSelectedCategory(cat)}
                  className={`px-3.5 py-1.5 rounded-full text-xs font-semibold whitespace-nowrap transition-all border ${
                    active
                      ? 'bg-[#FCE7F3] text-[#BE185D] border-[#F9A8D4] shadow-sm'
                      : 'bg-white/80 text-slate-600 border-slate-200/80 hover:bg-white'
                  }`}
                >
                  {cat}
                </button>
              );
            })}
          </div>
        </div>
      </div>

      {/* ModernStoryCard Grid (1 col Mobile / 2 col Tablet / 3 col Laptop) */}
      {loading ? (
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
          {Array.from({ length: 6 }).map((_, i) => (
            <div key={i} className="h-64 rounded-3xl bg-white border border-slate-200/70 animate-pulse" />
          ))}
        </div>
      ) : filtered.length === 0 ? (
        <div className="bg-white rounded-3xl border border-slate-200/80 p-10 text-center">
          <p className="text-4xl mb-3">📚</p>
          <p className="font-bold text-slate-800">Belum ada cerita yang cocok</p>
          <p className="text-sm text-slate-500 mt-1">
            Coba ubah filter level HSK, topik, atau kata kunci pencarian.
          </p>
        </div>
      ) : (
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
          {filtered.map((story) => {
            const coverSrc = getCoverSrc(story);
            return (
              <button
                key={story.id}
                type="button"
                onClick={() => openStory(story)}
                className="group text-left bg-white rounded-3xl border border-slate-200/80 overflow-hidden shadow-sm hover:shadow-md hover:border-sky-200 transition-all flex flex-col"
              >
                <div className="h-40 w-full bg-gradient-to-br from-sky-50 to-slate-100 relative overflow-hidden flex items-center justify-center">
                  {coverSrc ? (
                    <img
                      src={coverSrc}
                      alt={story.titleTranslation}
                      loading="lazy"
                      className="w-full h-full object-cover group-hover:scale-105 transition-transform duration-300"
                      onError={(e) => {
                        (e.currentTarget as HTMLImageElement).style.display = 'none';
                      }}
                    />
                  ) : (
                    <span className="text-5xl">{story.coverEmoji || '📖'}</span>
                  )}
                  <span className="absolute top-3 left-3 px-2.5 py-0.5 rounded-full text-[11px] font-bold bg-white/95 text-[#0284C7] shadow-sm">
                    {story.level}
                  </span>
                  <span className="absolute top-3 right-3 px-2.5 py-0.5 rounded-full text-[11px] font-semibold bg-slate-900/75 text-white flex items-center gap-1">
                    <Clock className="w-3 h-3" /> {story.estimatedReadMinutes} mnt
                  </span>
                </div>
                <div className="p-4 flex-1 flex flex-col">
                  <p className="font-hanzi font-bold text-lg text-slate-900 line-clamp-1">
                    {story.titleHanzi}
                  </p>
                  <p className="text-xs font-medium text-[#0284C7] mt-0.5 line-clamp-1">
                    {story.titlePinyin}
                  </p>
                  <p className="text-sm font-semibold text-slate-700 mt-1 line-clamp-1">
                    {story.titleTranslation}
                  </p>
                  <p className="text-xs text-slate-500 mt-2 line-clamp-2 flex-1">{story.description}</p>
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
      <div className="sticky top-0 z-30 bg-[#F8FBF5]/95 backdrop-blur-md py-3 -mx-2 px-2 flex items-center justify-between gap-2 border-b border-[#CCE7F5]">
        <button
          type="button"
          onClick={onBack}
          className="inline-flex items-center gap-1.5 px-3 py-2 rounded-full bg-white border border-slate-200 text-xs sm:text-sm font-bold text-slate-700 hover:bg-slate-50 shadow-sm"
        >
          <ArrowLeft className="w-4 h-4" /> Kembali
        </button>

        <div className="flex items-center gap-2">
          <button
            type="button"
            onClick={() => setShowPinyin((v) => !v)}
            className={`px-3.5 py-1.5 rounded-full text-xs font-bold border transition-all ${
              showPinyin
                ? 'bg-[#E0F2FE] text-[#0284C7] border-sky-200'
                : 'bg-white text-slate-500 border-slate-200'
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
                ? 'bg-[#E0F2FE] text-[#0284C7] border-sky-200'
                : 'bg-white text-slate-500 border-slate-200'
            }`}
          >
            <Languages className="w-4 h-4" />
          </button>
        </div>
      </div>

      {/* Cover Banner + Story Title Card */}
      <div className="bg-white rounded-3xl border border-slate-200/80 overflow-hidden shadow-sm">
        {coverSrc && (
          <div className="h-44 sm:h-52 w-full bg-slate-100 overflow-hidden">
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
          <div className="flex items-center gap-2 text-xs font-bold text-[#0284C7]">
            <span className="px-2.5 py-0.5 rounded-full bg-[#E0F2FE]">{story.level}</span>
            <span className="text-slate-300">•</span>
            <span className="text-slate-500">{story.category}</span>
          </div>
          <h2 className="font-hanzi text-2xl sm:text-3xl font-bold text-slate-900 mt-2">
            {story.titleHanzi}
          </h2>
          <p className="text-sm font-medium text-[#0284C7] mt-1">{story.titlePinyin}</p>
          <p className="text-base font-semibold text-slate-700 mt-1">{story.titleTranslation}</p>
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
                  ? 'border-sky-400 ring-2 ring-sky-100 shadow-md bg-sky-50/20'
                  : 'border-slate-200/80 shadow-sm'
              }`}
            >
              <div className="flex items-start justify-between gap-3">
                <div className="space-y-3 flex-1">
                  <div className="flex items-center gap-2">
                    <span
                      className={`w-6 h-6 rounded-full text-xs font-extrabold flex items-center justify-center ${
                        isPlaying ? 'bg-[#0284C7] text-white' : 'bg-slate-100 text-slate-500'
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
                            clickable ? 'cursor-pointer hover:bg-sky-100/70' : ''
                          } ${isPlaying ? 'text-[#0284C7]' : 'text-slate-900'}`}
                        >
                          {showPinyin && (
                            <span className="text-[11px] font-medium text-[#0284C7]/90 h-3.5 leading-none mb-1">
                              {cell.pinyin}
                            </span>
                          )}
                          <span
                            className={`font-hanzi text-xl sm:text-2xl ${
                              clickable
                                ? 'underline decoration-sky-300 decoration-dotted underline-offset-4'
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
                    <p className="text-sm text-slate-600 leading-relaxed pt-2 border-t border-slate-100">
                      {sent.translation}
                    </p>
                  )}
                </div>

                {/* Per-Sentence Speaker Button */}
                <button
                  type="button"
                  onClick={() => (isPlaying ? stopAll() : playAtIndex(idx, false))}
                  aria-label={isPlaying ? 'Hentikan audio' : 'Putar audio kalimat'}
                  className={`w-10 h-10 rounded-full shrink-0 flex items-center justify-center transition-all ${
                    isPlaying
                      ? 'bg-[#22C55E] text-white shadow-sm'
                      : 'bg-sky-50 text-[#0284C7] hover:bg-sky-100'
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
        <div className="fixed bottom-44 md:bottom-28 right-4 left-4 md:left-auto md:w-96 z-50 bg-slate-900 text-white rounded-3xl p-4 shadow-xl flex items-center justify-between gap-3">
          <div>
            <p className="font-hanzi text-xl font-bold">{selectedToken.hanzi}</p>
            <p className="text-xs text-amber-300 font-medium">{selectedToken.pinyin}</p>
            <p className="text-sm text-slate-200 mt-0.5">{selectedToken.translation}</p>
          </div>
          <div className="flex items-center gap-2">
            <button
              type="button"
              onClick={() => storyAudioPlayer.speakText(selectedToken.hanzi, speed)}
              className="w-9 h-9 rounded-xl bg-white/15 hover:bg-white/25 flex items-center justify-center"
              aria-label="Ucapkan kata"
            >
              <Volume2 className="w-4 h-4" />
            </button>
            <button
              type="button"
              onClick={() => setSelectedToken(null)}
              className="px-3 py-1.5 rounded-xl bg-white/10 hover:bg-white/20 text-xs font-bold"
            >
              Tutup
            </button>
          </div>
        </div>
      )}

      {/* Comprehension Questions */}
      {story.questions.length > 0 && (
        <section className="bg-white rounded-3xl border border-slate-200/80 p-6 space-y-5 shadow-sm">
          <div className="flex items-center justify-between">
            <h3 className="font-extrabold text-lg text-slate-900 flex items-center gap-2">
              <CheckCircle2 className="w-5 h-5 text-jade-600" /> Kuis Pemahaman
            </h3>
            {completedBanner && (
              <span className="text-xs font-bold text-jade-600 bg-jade-50 px-3 py-1 rounded-full">
                +25 XP Selesai!
              </span>
            )}
          </div>
          {story.questions.map((q, qi) => {
            const chosen = answers[q.id];
            return (
              <div key={q.id} className="space-y-2.5">
                <p className="font-semibold text-sm text-slate-800">
                  {qi + 1}. {q.questionText}
                </p>
                <div className="grid grid-cols-1 gap-2">
                  {q.options.map((opt, oi) => {
                    const isSelected = chosen === oi;
                    const isCorrect = oi === q.correctAnswerIndex;
                    let cls = 'bg-slate-50 border-slate-200 text-slate-700 hover:bg-slate-100';
                    if (chosen !== undefined) {
                      if (isCorrect) cls = 'bg-jade-50 border-jade-500 text-jade-700 font-semibold';
                      else if (isSelected) cls = 'bg-[#FFE4E6] border-[#F43F5E] text-[#BE123C]';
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
                  <p className="text-xs text-slate-500 bg-slate-50 px-3.5 py-2 rounded-xl">
                    {q.explanation}
                  </p>
                )}
              </div>
            );
          })}
        </section>
      )}

      {/* Fixed Bottom Audio Player Bar — Exact APK Parity (Centered Full-Width) */}
      <div className="fixed bottom-20 inset-x-0 z-30 px-3 sm:px-6 pointer-events-none">
        <div className="pointer-events-auto max-w-2xl mx-auto bg-white/95 backdrop-blur-md border border-[#CCE7F5] shadow-[0_8px_24px_rgba(12,74,110,0.14)] rounded-[24px] px-4 sm:px-6 py-3 space-y-2.5">
          {/* Light-Blue Progress Bar */}
          <div className="flex items-center gap-3">
            <span className="text-[11px] font-bold text-slate-400 w-9 text-right">
              {playingIdx !== null ? playingIdx + 1 : 0}/{story.sentences.length}
            </span>
            <div className="flex-1 h-2 bg-sky-100 rounded-full overflow-hidden">
              <div
                className="h-full bg-[#38BDF8] rounded-full transition-all duration-300"
                style={{ width: `${progressRatio}%` }}
              />
            </div>
          </div>

          {/* Controls: Repeat | Prev | Large Green Play/Pause | Next | Cream-Yellow Speed Pill */}
          <div className="flex items-center justify-between">
            <button
              type="button"
              onClick={() => setIsLooping((v) => !v)}
              aria-label="Ulangi cerita"
              className={`w-9 h-9 rounded-full flex items-center justify-center transition-all ${
                isLooping ? 'bg-[#E0F2FE] text-[#0284C7]' : 'text-slate-400 hover:bg-slate-100'
              }`}
            >
              <Repeat className="w-4 h-4" />
            </button>

            <div className="flex items-center gap-4">
              <button
                type="button"
                onClick={() => playAtIndex(Math.max(0, (playingIdx ?? 0) - 1), isPlayingAll)}
                aria-label="Kalimat sebelumnya"
                className="w-9 h-9 rounded-full text-slate-600 hover:bg-slate-100 flex items-center justify-center"
              >
                <SkipBack className="w-5 h-5" />
              </button>

              <button
                type="button"
                onClick={() => (isPlayingAll || playingIdx !== null ? stopAll() : playAtIndex(0, true))}
                aria-label={isPlayingAll || playingIdx !== null ? 'Jeda' : 'Putar semua'}
                className="w-12 h-12 rounded-full bg-[#22C55E] hover:bg-[#16A34A] text-white shadow-md shadow-emerald-500/30 flex items-center justify-center transition-transform active:scale-95"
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
                  playAtIndex(Math.min(story.sentences.length - 1, (playingIdx ?? -1) + 1), isPlayingAll)
                }
                aria-label="Kalimat berikutnya"
                className="w-9 h-9 rounded-full text-slate-600 hover:bg-slate-100 flex items-center justify-center"
              >
                <SkipForward className="w-5 h-5" />
              </button>
            </div>

            <button
              type="button"
              onClick={cycleSpeed}
              className="px-3 py-1.5 rounded-full bg-[#FEF3C7] text-[#B45309] border border-[#FDE68A] text-xs font-extrabold hover:bg-amber-200/70 transition-colors"
            >
              {speed.toFixed(1)}X
            </button>
          </div>
        </div>
      </div>
    </div>
  );
};
