import React, { useEffect, useMemo, useState } from 'react';
import { CheckCircle2, Dumbbell, Layers, Music, RotateCcw, Volume2, Zap } from 'lucide-react';
import type { CurriculumIndex, CurriculumUnit, VocabWord } from '../types/curriculum';
import { storyAudioPlayer } from '../lib/storyAudioPlayer';
import { addXp } from '../lib/progressStore';

type PracticeMode = 'flashcards' | 'tones' | 'quiz';

const FALLBACK_DECK: VocabWord[] = [
  { hanzi: '你好', pinyin: 'nǐ hǎo', translation: 'halo', hskLevel: 1 },
  { hanzi: '谢谢', pinyin: 'xièxie', translation: 'terima kasih', hskLevel: 1 },
  { hanzi: '学生', pinyin: 'xuéshēng', translation: 'pelajar / siswa', hskLevel: 1 },
  { hanzi: '老师', pinyin: 'lǎoshī', translation: 'guru', hskLevel: 1 },
  { hanzi: '朋友', pinyin: 'péngyou', translation: 'teman', hskLevel: 1 },
  { hanzi: '学习', pinyin: 'xuéxí', translation: 'belajar', hskLevel: 1 },
  { hanzi: '喜欢', pinyin: 'xǐhuan', translation: 'suka', hskLevel: 1 },
  { hanzi: '时间', pinyin: 'shíjiān', translation: 'waktu', hskLevel: 2 },
  { hanzi: '努力', pinyin: 'nǔlì', translation: 'berusaha keras', hskLevel: 3 },
  { hanzi: '决定', pinyin: 'juédìng', translation: 'memutuskan', hskLevel: 3 },
  { hanzi: '环境', pinyin: 'huánjìng', translation: 'lingkungan', hskLevel: 3 },
  { hanzi: '尊重', pinyin: 'zūnzhòng', translation: 'menghormati', hskLevel: 4 },
];

const TONE_ITEMS = [
  { char: '妈', pinyin: 'mā', tone: 1, meaning: 'ibu', hint: 'Nada 1: datar tinggi (55)' },
  { char: '麻', pinyin: 'má', tone: 2, meaning: 'rami / kebas', hint: 'Nada 2: naik (35)' },
  { char: '马', pinyin: 'mǎ', tone: 3, meaning: 'kuda', hint: 'Nada 3: turun lalu naik (214)' },
  { char: '骂', pinyin: 'mà', tone: 4, meaning: 'memarahi', hint: 'Nada 4: turun tajam (51)' },
  { char: '八', pinyin: 'bā', tone: 1, meaning: 'delapan', hint: 'Nada 1: datar tinggi (55)' },
  { char: '白', pinyin: 'bái', tone: 2, meaning: 'putih', hint: 'Nada 2: naik (35)' },
  { char: '百', pinyin: 'bǎi', tone: 3, meaning: 'seratus', hint: 'Nada 3: turun lalu naik (214)' },
  { char: '爸', pinyin: 'bà', tone: 4, meaning: 'ayah', hint: 'Nada 4: turun tajam (51)' },
];

export const LatihanTab: React.FC = () => {
  const [mode, setMode] = useState<PracticeMode>('flashcards');
  const [hskFilter, setHskFilter] = useState<number>(1);
  const [deck, setDeck] = useState<VocabWord[]>(FALLBACK_DECK);
  const [cardIdx, setCardIdx] = useState(0);
  const [flipped, setFlipped] = useState(false);

  // Tone drill state
  const [toneIdx, setToneIdx] = useState(0);
  const [toneChosen, setToneChosen] = useState<number | null>(null);

  // Quick quiz state
  const [quizIdx, setQuizIdx] = useState(0);
  const [quizChosen, setQuizChosen] = useState<string | null>(null);
  const [quizScore, setQuizScore] = useState(0);

  useEffect(() => {
    let cancelled = false;
    async function loadDeckForHsk(level: number) {
      try {
        const idxRes = await fetch('/data/curriculum_index.json');
        if (!idxRes.ok) return;
        const idx = (await idxRes.json()) as CurriculumIndex;
        const matchingUnits = (idx.units ?? []).filter((u) => u.hskLevel === level).slice(0, 3);
        const words: VocabWord[] = [];
        for (const u of matchingUnits) {
          const uRes = await fetch(`/data/curriculum/bab_${u.unitNumber}.json`);
          if (!uRes.ok) continue;
          const unitData = (await uRes.json()) as CurriculumUnit;
          for (const lesson of unitData.lessons ?? []) {
            for (const w of lesson.newWords ?? []) {
              words.push({ ...w, hskLevel: level });
            }
          }
        }
        if (!cancelled && words.length >= 4) {
          setDeck(words);
          setCardIdx(0);
          setFlipped(false);
          setQuizIdx(0);
          setQuizChosen(null);
        }
      } catch {
        // keep fallback deck
      }
    }
    loadDeckForHsk(hskFilter);
    return () => {
      cancelled = true;
    };
  }, [hskFilter]);

  const currentCard = deck[cardIdx % deck.length] ?? FALLBACK_DECK[0];
  const currentTone = TONE_ITEMS[toneIdx % TONE_ITEMS.length];
  const currentQuizWord = deck[quizIdx % deck.length] ?? FALLBACK_DECK[0];

  const quizOptions = useMemo(() => {
    const others = deck
      .filter((w) => w.translation !== currentQuizWord.translation)
      .slice(0, 3)
      .map((w) => w.translation);
    const list = [currentQuizWord.translation, ...others];
    return list.sort((a, b) => a.localeCompare(b));
  }, [deck, currentQuizWord]);

  return (
    <div className="space-y-6">
      <header>
        <span className="inline-flex items-center gap-1.5 text-xs font-bold uppercase tracking-wider text-brand-600 bg-brand-50 px-3 py-1 rounded-full">
          <Dumbbell className="w-3.5 h-3.5" /> Pusat Latihan
        </span>
        <h2 className="text-2xl sm:text-3xl font-extrabold text-slate-900 mt-2">
          Latihan Kosakata, Nada & Kuis Cepat
        </h2>
        <p className="text-sm text-slate-500 mt-1">
          Perkuat ingatan HSK 1–6 setiap hari dengan flashcard audio, latihan 4 nada Mandarin, dan kuis kilat.
        </p>
      </header>

      {/* Mode Selector */}
      <div className="grid grid-cols-3 gap-2.5">
        {[
          { id: 'flashcards' as const, label: 'Flashcard', icon: Layers },
          { id: 'tones' as const, label: 'Latihan Nada', icon: Music },
          { id: 'quiz' as const, label: 'Kuis Cepat', icon: Zap },
        ].map(({ id, label, icon: Icon }) => {
          const active = mode === id;
          return (
            <button
              key={id}
              type="button"
              onClick={() => setMode(id)}
              className={`flex items-center justify-center gap-2 py-3 px-3 rounded-2xl text-xs sm:text-sm font-bold border transition-all ${
                active
                  ? 'bg-brand-600 text-white border-brand-600 shadow-sm'
                  : 'bg-white text-slate-700 border-slate-200 hover:bg-slate-50'
              }`}
            >
              <Icon className="w-4 h-4" />
              <span>{label}</span>
            </button>
          );
        })}
      </div>

      {/* HSK Filter for Flashcards & Quiz */}
      {mode !== 'tones' && (
        <div className="flex items-center gap-2 overflow-x-auto pb-1">
          {[1, 2, 3, 4, 5, 6].map((lvl) => (
            <button
              key={lvl}
              type="button"
              onClick={() => setHskFilter(lvl)}
              className={`px-3.5 py-1.5 rounded-full text-xs font-bold whitespace-nowrap transition-all ${
                hskFilter === lvl
                  ? 'bg-slate-900 text-white'
                  : 'bg-white text-slate-600 border border-slate-200 hover:border-slate-300'
              }`}
            >
              HSK {lvl}
            </button>
          ))}
        </div>
      )}

      {/* FLASHCARDS */}
      {mode === 'flashcards' && (
        <div className="max-w-lg mx-auto space-y-4">
          <div
            onClick={() => setFlipped((f) => !f)}
            role="button"
            tabIndex={0}
            onKeyDown={(e) => e.key === 'Enter' && setFlipped((f) => !f)}
            className="cursor-pointer bg-white rounded-3xl border border-slate-200/80 shadow-md p-8 min-h-[260px] flex flex-col items-center justify-center text-center select-none hover:border-brand-200 transition-all"
          >
            <span className="text-xs font-bold text-slate-400 mb-3">
              Kartu {(cardIdx % deck.length) + 1} / {deck.length} • Ketuk untuk balik
            </span>
            <p className="font-hanzi text-5xl sm:text-6xl font-bold text-slate-900">{currentCard.hanzi}</p>
            {flipped ? (
              <div className="mt-5 space-y-1">
                <p className="text-lg font-bold text-brand-600">{currentCard.pinyin}</p>
                <p className="text-base font-semibold text-slate-700">{currentCard.translation}</p>
              </div>
            ) : (
              <p className="text-xs text-slate-400 mt-5">Ketuk kartu untuk melihat Pinyin & arti</p>
            )}
            <button
              type="button"
              onClick={(e) => {
                e.stopPropagation();
                storyAudioPlayer.speakText(currentCard.hanzi);
              }}
              className="mt-6 inline-flex items-center gap-1.5 px-4 py-2 rounded-2xl bg-brand-50 text-brand-600 text-xs font-bold hover:bg-brand-100"
            >
              <Volume2 className="w-4 h-4" /> Dengarkan Audio
            </button>
          </div>

          <div className="flex items-center justify-between gap-3">
            <button
              type="button"
              onClick={() => {
                setFlipped(false);
                setCardIdx((i) => (i - 1 + deck.length) % deck.length);
              }}
              className="flex-1 py-3 rounded-2xl bg-white border border-slate-200 text-sm font-bold text-slate-700 hover:bg-slate-50"
            >
              Sebelumnya
            </button>
            <button
              type="button"
              onClick={() => {
                addXp(5);
                setFlipped(false);
                setCardIdx((i) => (i + 1) % deck.length);
              }}
              className="flex-1 py-3 rounded-2xl bg-jade-600 text-white text-sm font-bold hover:bg-jade-500 shadow-sm"
            >
              Hafal (+5 XP)
            </button>
          </div>
        </div>
      )}

      {/* TONE DRILL */}
      {mode === 'tones' && (
        <div className="max-w-lg mx-auto bg-white rounded-3xl border border-slate-200/80 shadow-sm p-6 sm:p-8 space-y-6 text-center">
          <p className="text-xs font-bold uppercase tracking-wider text-slate-400">
            Tebak Nada Mandarin (1–4)
          </p>
          <div>
            <p className="font-hanzi text-6xl font-bold text-slate-900">{currentTone.char}</p>
            <p className="text-sm text-slate-500 mt-2">Arti: {currentTone.meaning}</p>
          </div>
          <button
            type="button"
            onClick={() => storyAudioPlayer.speakText(currentTone.char)}
            className="inline-flex items-center gap-2 px-5 py-2.5 rounded-2xl bg-brand-50 text-brand-600 text-sm font-bold hover:bg-brand-100"
          >
            <Volume2 className="w-4 h-4" /> Putar Suara
          </button>

          <div className="grid grid-cols-2 gap-2.5">
            {[1, 2, 3, 4].map((t) => {
              const isSelected = toneChosen === t;
              const isCorrect = t === currentTone.tone;
              let cls = 'bg-slate-50 border-slate-200 text-slate-700 hover:bg-slate-100';
              if (toneChosen !== null) {
                if (isCorrect) cls = 'bg-jade-50 border-jade-500 text-jade-700';
                else if (isSelected) cls = 'bg-brand-50 border-brand-500 text-brand-700';
              }
              return (
                <button
                  key={t}
                  type="button"
                  onClick={() => {
                    setToneChosen(t);
                    if (t === currentTone.tone) addXp(10);
                  }}
                  className={`py-3 rounded-2xl border text-sm font-bold transition-all ${cls}`}
                >
                  Nada {t}
                </button>
              );
            })}
          </div>

          {toneChosen !== null && (
            <div className="space-y-3 pt-2">
              <p className="text-sm font-semibold text-slate-700">
                {currentTone.pinyin} — {currentTone.hint}
              </p>
              <button
                type="button"
                onClick={() => {
                  setToneChosen(null);
                  setToneIdx((i) => (i + 1) % TONE_ITEMS.length);
                }}
                className="px-6 py-2.5 rounded-2xl bg-slate-900 text-white text-sm font-bold hover:bg-slate-800"
              >
                Lanjut Soal Berikutnya
              </button>
            </div>
          )}
        </div>
      )}

      {/* QUICK QUIZ */}
      {mode === 'quiz' && (
        <div className="max-w-lg mx-auto bg-white rounded-3xl border border-slate-200/80 shadow-sm p-6 sm:p-8 space-y-5">
          <div className="flex items-center justify-between text-xs font-bold text-slate-500">
            <span>Kuis Cepat HSK {hskFilter}</span>
            <span className="inline-flex items-center gap-1 text-jade-600">
              <CheckCircle2 className="w-4 h-4" /> Skor: {quizScore}
            </span>
          </div>

          <div className="text-center py-4">
            <p className="font-hanzi text-5xl font-bold text-slate-900">{currentQuizWord.hanzi}</p>
            <p className="text-sm font-semibold text-brand-600 mt-1">{currentQuizWord.pinyin}</p>
            <button
              type="button"
              onClick={() => storyAudioPlayer.speakText(currentQuizWord.hanzi)}
              className="mt-3 inline-flex items-center gap-1.5 px-3.5 py-1.5 rounded-xl bg-slate-100 text-slate-700 text-xs font-bold hover:bg-slate-200"
            >
              <Volume2 className="w-3.5 h-3.5" /> Dengarkan
            </button>
          </div>

          <div className="grid grid-cols-1 gap-2.5">
            {quizOptions.map((opt) => {
              const isSelected = quizChosen === opt;
              const isCorrect = opt === currentQuizWord.translation;
              let cls = 'bg-slate-50 border-slate-200 text-slate-800 hover:bg-slate-100';
              if (quizChosen !== null) {
                if (isCorrect) cls = 'bg-jade-50 border-jade-500 text-jade-700 font-bold';
                else if (isSelected) cls = 'bg-brand-50 border-brand-500 text-brand-700';
              }
              return (
                <button
                  key={opt}
                  type="button"
                  disabled={quizChosen !== null}
                  onClick={() => {
                    setQuizChosen(opt);
                    if (isCorrect) {
                      setQuizScore((s) => s + 1);
                      addXp(10);
                    }
                  }}
                  className={`text-left px-4 py-3 rounded-2xl border text-sm font-medium transition-all ${cls}`}
                >
                  {opt}
                </button>
              );
            })}
          </div>

          {quizChosen !== null && (
            <div className="flex justify-end pt-2">
              <button
                type="button"
                onClick={() => {
                  setQuizChosen(null);
                  setQuizIdx((i) => (i + 1) % deck.length);
                }}
                className="inline-flex items-center gap-1.5 px-5 py-2.5 rounded-2xl bg-brand-600 text-white text-sm font-bold hover:bg-brand-700"
              >
                <RotateCcw className="w-4 h-4" /> Soal Berikutnya
              </button>
            </div>
          )}
        </div>
      )}
    </div>
  );
};
