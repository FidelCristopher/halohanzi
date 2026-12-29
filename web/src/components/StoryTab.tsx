import React, { useCallback, useEffect, useMemo, useRef, useState } from 'react';
import {
  ArrowLeft,
  BookOpen,
  CheckCircle2,
  Clock,
  Pause,
  Play,
  Search,
  Square,
  Volume2,
} from 'lucide-react';
import type { PlaybackSpeed, Sentence, Story, WordToken } from '../types/story';
import { storyAudioPlayer } from '../lib/storyAudioPlayer';
import { loadProgress, markStoryCompleted } from '../lib/progressStore';

const SPEEDS: PlaybackSpeed[] = [0.8, 1.0, 1.2, 1.4];
const LEVELS = ['Semua', 'HSK 1', 'HSK 2', 'HSK 3', 'HSK 4', 'HSK 5', 'HSK 6'];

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

/**
 * Aligns 100% of Hanzi characters in a sentence with their corresponding Pinyin syllables
 * (mirroring KaraokeSentenceCard.kt in the Android APK) and attaches matching WordTokens.
 */
function buildRubyCells(sentence: Sentence): RubyCell[] {
  const chars = Array.from(sentence.hanzi);
  // Extract pinyin syllables by splitting on whitespace/punctuation
  const rawSyllables = sentence.pinyin
    .replace(/[“”"'.,!?;:()（）【】《》，。！？；：、—…·\-]/g, ' ')
    .split(/\s+/)
    .filter(Boolean);

  // Build char-index -> WordToken map for tap-to-translate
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
        // Prefer stories_index.json (Dev 1 chunked export), fallback to stories.json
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

  const filtered = useMemo(() => {
    const q = query.trim().toLowerCase();
    return stories.filter((s) => {
      if (selectedLevel !== 'Semua' && s.level !== selectedLevel) return false;
      if (!q) return true;
      return (
        s.titleHanzi.toLowerCase().includes(q) ||
        s.titlePinyin.toLowerCase().includes(q) ||
        s.titleTranslation.toLowerCase().includes(q) ||
        s.category.toLowerCase().includes(q)
      );
    });
  }, [stories, selectedLevel, query]);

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
      <header className="flex flex-col sm:flex-row sm:items-end sm:justify-between gap-4">
        <div>
          <span className="inline-flex items-center gap-1.5 text-xs font-bold uppercase tracking-wider text-brand-600 bg-brand-50 px-3 py-1 rounded-full">
            <BookOpen className="w-3.5 h-3.5" /> Perpustakaan Cerita
          </span>
          <h2 className="text-2xl sm:text-3xl font-extrabold text-slate-900 mt-2">
            Cerita Mandarin Ber-Audio
          </h2>
          <p className="text-sm text-slate-500 mt-1">
            {stories.length > 0
              ? `${stories.length} cerita HSK 1–6 dengan audio native zh-CN-XiaoxiaoNeural.`
              : 'Menunggu ekspor data /data/stories_index.json dari pipeline data.'}
          </p>
        </div>

        <div className="relative w-full sm:w-72">
          <Search className="w-4 h-4 text-slate-400 absolute left-3.5 top-1/2 -translate-y-1/2" />
          <input
            type="search"
            value={query}
            onChange={(e) => setQuery(e.target.value)}
            placeholder="Cari judul, hanzi, topik..."
            className="w-full pl-10 pr-4 py-2.5 rounded-2xl bg-white border border-slate-200 text-sm focus:outline-none focus:ring-2 focus:ring-brand-400/50 focus:border-brand-400"
          />
        </div>
      </header>

      <div className="flex items-center gap-2 overflow-x-auto pb-1">
        {LEVELS.map((lvl) => {
          const active = selectedLevel === lvl;
          return (
            <button
              key={lvl}
              type="button"
              onClick={() => setSelectedLevel(lvl)}
              className={`px-4 py-1.5 rounded-full text-xs font-bold whitespace-nowrap transition-all ${
                active
                  ? 'bg-brand-600 text-white shadow-sm'
                  : 'bg-white text-slate-600 border border-slate-200 hover:border-slate-300'
              }`}
            >
              {lvl}
            </button>
          );
        })}
      </div>

      {loading ? (
        <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-4">
          {Array.from({ length: 6 }).map((_, i) => (
            <div key={i} className="h-56 rounded-3xl bg-white border border-slate-200/70 animate-pulse" />
          ))}
        </div>
      ) : filtered.length === 0 ? (
        <div className="bg-white rounded-3xl border border-slate-200/80 p-10 text-center">
          <p className="text-4xl mb-3">📚</p>
          <p className="font-bold text-slate-800">Belum ada cerita yang cocok</p>
          <p className="text-sm text-slate-500 mt-1">
            {stories.length === 0
              ? 'Jalankan tools/export_web_data.py untuk mengisi web/public/data/stories_index.json.'
              : 'Coba ubah filter level HSK atau kata kunci pencarian.'}
          </p>
        </div>
      ) : (
        <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-4">
          {filtered.map((story) => (
            <button
              key={story.id}
              type="button"
              onClick={() => openStory(story)}
              className="group text-left bg-white rounded-3xl border border-slate-200/80 overflow-hidden shadow-sm hover:shadow-md hover:border-brand-200 transition-all flex flex-col"
            >
              <div className="h-36 w-full bg-gradient-to-br from-slate-100 to-slate-200 relative overflow-hidden flex items-center justify-center">
                {story.coverImageName ? (
                  <img
                    src={`/covers/${story.coverImageName}.jpg`}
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
                <span className="absolute top-3 left-3 px-2.5 py-0.5 rounded-full text-[11px] font-bold bg-white/95 text-brand-600 shadow-sm">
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
                <p className="text-xs font-medium text-brand-600 mt-0.5 line-clamp-1">
                  {story.titlePinyin}
                </p>
                <p className="text-sm font-semibold text-slate-700 mt-1 line-clamp-1">
                  {story.titleTranslation}
                </p>
                <p className="text-xs text-slate-500 mt-2 line-clamp-2 flex-1">{story.description}</p>
              </div>
            </button>
          ))}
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
  const [speed, setSpeed] = useState<PlaybackSpeed>(initialPrefs.defaultAudioSpeed);
  const [playingIdx, setPlayingIdx] = useState<number | null>(null);
  const [autoPlaying, setAutoPlaying] = useState(false);
  const [showPinyin, setShowPinyin] = useState(initialPrefs.showPinyinByDefault);
  const [showTranslation, setShowTranslation] = useState(true);
  const [selectedToken, setSelectedToken] = useState<WordToken | null>(null);
  const [answers, setAnswers] = useState<Record<string, number>>({});
  const [completedBanner, setCompletedBanner] = useState(false);

  const autoPlayRef = useRef(false);
  const speedRef = useRef(speed);
  speedRef.current = speed;

  useEffect(() => {
    return () => {
      autoPlayRef.current = false;
      storyAudioPlayer.stop();
    };
  }, []);

  const playAtIndex = useCallback(
    (idx: number, continuous: boolean) => {
      if (idx < 0 || idx >= story.sentences.length) {
        autoPlayRef.current = false;
        setAutoPlaying(false);
        setPlayingIdx(null);
        return;
      }
      const sent = story.sentences[idx];
      autoPlayRef.current = continuous;
      setAutoPlaying(continuous);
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
    setAutoPlaying(false);
    setPlayingIdx(null);
    storyAudioPlayer.stop();
  };

  const handleSpeedChange = (next: PlaybackSpeed) => {
    setSpeed(next);
    storyAudioPlayer.setSpeed(next);
  };

  const handleSelectAnswer = (questionId: string, optionIdx: number) => {
    const next = { ...answers, [questionId]: optionIdx };
    setAnswers(next);
    if (Object.keys(next).length === story.questions.length) {
      markStoryCompleted(story.id);
      setCompletedBanner(true);
    }
  };

  return (
    <div className="max-w-3xl mx-auto space-y-6">
      {/* Top Bar */}
      <div className="flex flex-wrap items-center justify-between gap-3">
        <button
          type="button"
          onClick={onBack}
          className="inline-flex items-center gap-2 px-3.5 py-2 rounded-2xl bg-white border border-slate-200 text-sm font-semibold text-slate-700 hover:bg-slate-50"
        >
          <ArrowLeft className="w-4 h-4" /> Kembali
        </button>

        <div className="flex items-center gap-2">
          <button
            type="button"
            onClick={() => (autoPlaying ? stopAll() : playAtIndex(playingIdx ?? 0, true))}
            className={`inline-flex items-center gap-1.5 px-3.5 py-2 rounded-2xl text-xs font-bold transition-all ${
              autoPlaying
                ? 'bg-slate-900 text-white'
                : 'bg-brand-600 text-white hover:bg-brand-700 shadow-sm'
            }`}
          >
            {autoPlaying ? (
              <>
                <Square className="w-3.5 h-3.5" /> Stop Karaoke
              </>
            ) : (
              <>
                <Play className="w-3.5 h-3.5" /> Putar Semua
              </>
            )}
          </button>

          <div className="inline-flex items-center gap-1 bg-white border border-slate-200 rounded-2xl p-1">
            {SPEEDS.map((s) => (
              <button
                key={s}
                type="button"
                onClick={() => handleSpeedChange(s)}
                className={`px-2.5 py-1 rounded-xl text-xs font-bold transition-all ${
                  speed === s ? 'bg-brand-600 text-white' : 'text-slate-600 hover:bg-slate-100'
                }`}
              >
                {s.toFixed(1)}X
              </button>
            ))}
          </div>
        </div>
      </div>

      {/* Story Header */}
      <div className="bg-white rounded-3xl border border-slate-200/80 p-6 shadow-sm">
        <div className="flex items-center gap-2 text-xs font-bold text-brand-600">
          <span className="px-2.5 py-0.5 rounded-full bg-brand-50">{story.level}</span>
          <span className="text-slate-400">•</span>
          <span className="text-slate-500">{story.category}</span>
        </div>
        <h2 className="font-hanzi text-2xl sm:text-3xl font-bold text-slate-900 mt-2">
          {story.titleHanzi}
        </h2>
        <p className="text-sm font-medium text-brand-600 mt-1">{story.titlePinyin}</p>
        <p className="text-base font-semibold text-slate-700 mt-1">{story.titleTranslation}</p>

        <div className="flex items-center gap-2 mt-4">
          <button
            type="button"
            onClick={() => setShowPinyin((v) => !v)}
            className={`px-3 py-1.5 rounded-xl text-xs font-bold border ${
              showPinyin ? 'bg-slate-900 text-white border-slate-900' : 'bg-white text-slate-600 border-slate-200'
            }`}
          >
            Pinyin: {showPinyin ? 'ON' : 'OFF'}
          </button>
          <button
            type="button"
            onClick={() => setShowTranslation((v) => !v)}
            className={`px-3 py-1.5 rounded-xl text-xs font-bold border ${
              showTranslation ? 'bg-slate-900 text-white border-slate-900' : 'bg-white text-slate-600 border-slate-200'
            }`}
          >
            Terjemahan: {showTranslation ? 'ON' : 'OFF'}
          </button>
        </div>
      </div>

      {/* Karaoke Sentences with Full Pinyin Above 100% Hanzi */}
      <div className="space-y-4">
        {story.sentences.map((sent, idx) => {
          const isPlaying = playingIdx === idx;
          const cells = buildRubyCells(sent);
          return (
            <div
              key={sent.id}
              className={`bg-white rounded-3xl border p-5 transition-all ${
                isPlaying
                  ? 'border-brand-400 ring-2 ring-brand-100 shadow-md bg-brand-50/20'
                  : 'border-slate-200/80 shadow-sm'
              }`}
            >
              <div className="flex items-start justify-between gap-3">
                <div className="space-y-3 flex-1">
                  <span className="text-[11px] font-bold text-slate-400">Kalimat {idx + 1}</span>

                  {/* Full Ruby Hanzi + Pinyin */}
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
                            clickable ? 'cursor-pointer hover:bg-brand-100/70' : ''
                          } ${isPlaying ? 'text-brand-700' : 'text-slate-900'}`}
                        >
                          {showPinyin && (
                            <span className="text-[11px] font-medium text-brand-600/90 h-3.5 leading-none mb-1">
                              {cell.pinyin}
                            </span>
                          )}
                          <span
                            className={`font-hanzi text-xl sm:text-2xl ${
                              clickable ? 'underline decoration-brand-300/80 decoration-dotted underline-offset-4' : ''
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

                <button
                  type="button"
                  onClick={() => (isPlaying ? stopAll() : playAtIndex(idx, false))}
                  aria-label={isPlaying ? 'Hentikan audio' : 'Putar audio kalimat'}
                  className={`w-11 h-11 rounded-2xl shrink-0 flex items-center justify-center transition-all ${
                    isPlaying
                      ? 'bg-brand-600 text-white shadow-sm'
                      : 'bg-brand-50 text-brand-600 hover:bg-brand-100'
                  }`}
                >
                  {isPlaying ? <Pause className="w-5 h-5" /> : <Play className="w-5 h-5 ml-0.5" />}
                </button>
              </div>
            </div>
          );
        })}
      </div>

      {/* Selected Vocab Popup Banner */}
      {selectedToken && (
        <div className="fixed bottom-20 md:bottom-6 right-4 left-4 md:left-auto md:w-96 z-50 bg-slate-900 text-white rounded-3xl p-4 shadow-xl flex items-center justify-between gap-3">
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
                      else if (isSelected) cls = 'bg-brand-50 border-brand-500 text-brand-700';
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
    </div>
  );
};
