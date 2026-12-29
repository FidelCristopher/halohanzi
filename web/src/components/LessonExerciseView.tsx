import React, { useEffect, useMemo, useState } from 'react';
import { CheckCircle2, Flame, RotateCcw, Target, Trophy, Volume2, X, XCircle } from 'lucide-react';

export interface WebPictureOption {
  id: string;
  label: string;
  emoji?: string;
  imageRes: string;
  isCorrect: boolean;
}

export interface WebMatchPair {
  id: string;
  hanzi: string;
  pinyin: string;
  translation: string;
}

export interface WebExercise {
  id: string;
  type: string;
  instruction: string;
  targetHanzi: string;
  targetPinyin: string;
  targetTranslation: string;
  correctAnswer: string;
  audioToSpeak: string;
  pictureOptions?: WebPictureOption[];
  matchPairs?: WebMatchPair[];
  wordChips?: string[];
  options?: string[];
  pinyinHint?: string;
  explanation?: string;
}

interface LessonExerciseViewProps {
  unitNumber: number;
  stageTitle: string;
  partLabel: string;
  exercises: WebExercise[];
  onClose: () => void;
  onComplete: (xpEarned: number) => void;
}

function hashSeed(str: string): number {
  let h = 2166136261;
  for (let i = 0; i < str.length; i++) {
    h ^= str.charCodeAt(i);
    h = Math.imul(h, 16777619);
  }
  return h >>> 0;
}

function seededShuffle<T>(arr: T[], seedStr: string): T[] {
  const out = [...arr];
  let s = hashSeed(seedStr) || 1;
  for (let i = out.length - 1; i > 0; i--) {
    s = (Math.imul(s, 1664525) + 1013904223) >>> 0;
    const j = s % (i + 1);
    [out[i], out[j]] = [out[j], out[i]];
  }
  return out;
}

function normalizePinyin(s: string): string {
  return s
    .normalize('NFD')
    .replace(/[\u0300-\u036f]/g, '')
    .replace(/[^a-z0-9]/gi, '')
    .toLowerCase();
}

function speakChinese(text: string) {
  if (!text || typeof window === 'undefined' || !('speechSynthesis' in window)) return;
  try {
    window.speechSynthesis.cancel();
    const utter = new SpeechSynthesisUtterance(text);
    utter.lang = 'zh-CN';
    utter.rate = 0.85;
    window.speechSynthesis.speak(utter);
  } catch {
    // ignore speech synthesis errors
  }
}

export const LessonExerciseView: React.FC<LessonExerciseViewProps> = ({
  unitNumber,
  stageTitle,
  partLabel,
  exercises,
  onClose,
  onComplete,
}) => {
  const [idx, setIdx] = useState(0);
  const [combo, setCombo] = useState(0);
  const [correctCount, setCorrectCount] = useState(0);
  const [submitted, setSubmitted] = useState(false);
  const [isCorrect, setIsCorrect] = useState(false);
  const [finished, setFinished] = useState(false);

  // Per-type answer states
  const [selectedPictureId, setSelectedPictureId] = useState<string | null>(null);
  const [selectedOption, setSelectedOption] = useState<string | null>(null);
  const [pinyinInput, setPinyinInput] = useState('');
  const [builtChips, setBuiltChips] = useState<number[]>([]);

  // MATCH_PAIRS states
  const [selectedLeft, setSelectedLeft] = useState<string | null>(null);
  const [matchedIds, setMatchedIds] = useState<Set<string>>(new Set());
  const [wrongPairFlash, setWrongPairFlash] = useState(false);

  const exercise = exercises[idx];

  // Reset per-question state
  useEffect(() => {
    setSubmitted(false);
    setIsCorrect(false);
    setSelectedPictureId(null);
    setSelectedOption(null);
    setPinyinInput('');
    setBuiltChips([]);
    setSelectedLeft(null);
    setMatchedIds(new Set());
    setWrongPairFlash(false);
    if (exercise?.audioToSpeak) {
      speakChinese(exercise.audioToSpeak);
    }
  }, [idx, exercise?.id]);

  // Deterministic shuffled options
  const shuffledPictures = useMemo(() => {
    if (!exercise?.pictureOptions) return [];
    return seededShuffle(exercise.pictureOptions, exercise.id);
  }, [exercise]);

  const shuffledOptions = useMemo(() => {
    if (!exercise?.options) return [];
    const base = exercise.options;
    if (base.length <= 1) return base;
    const sh = seededShuffle(base, exercise.id);
    return sh.every((v, i) => v === base[i]) ? [...base.slice(1), base[0]] : sh;
  }, [exercise]);

  const shuffledChips = useMemo(() => {
    if (!exercise?.wordChips) return [];
    const base = exercise.wordChips;
    if (base.length <= 1) return base;
    const normAns = exercise.correctAnswer.replace(/[\s，。？！、,.?!]/g, '').toLowerCase();
    for (let attempt = 0; attempt < 8; attempt++) {
      const cand = seededShuffle(base, `${exercise.id}_${attempt}`);
      const joined = cand.join('').replace(/[\s，。？！、,.?!]/g, '').toLowerCase();
      if (joined !== normAns) return cand;
    }
    return [...base].reverse();
  }, [exercise]);

  const shuffledMatchRight = useMemo(() => {
    if (!exercise?.matchPairs) return [];
    return seededShuffle(exercise.matchPairs, `${exercise.id}_right`);
  }, [exercise]);

  if (!exercise || finished) {
    const xp = 20 + correctCount * 5;
    return (
      <div className="fixed inset-0 z-50 bg-gradient-to-b from-emerald-50 to-white flex items-center justify-center p-6">
        <div className="bg-white rounded-3xl border border-emerald-200 shadow-2xl max-w-md w-full p-8 text-center">
          <div className="w-20 h-20 mx-auto rounded-full bg-amber-100 flex items-center justify-center mb-4">
            <Trophy className="w-10 h-10 text-amber-500" />
          </div>
          <h2 className="text-2xl font-extrabold text-slate-900">Latihan Selesai!</h2>
          <p className="text-sm text-slate-500 mt-1">
            Bab {unitNumber} · {stageTitle} ({partLabel})
          </p>
          <div className="mt-6 grid grid-cols-2 gap-3">
            <div className="bg-emerald-50 rounded-2xl p-4">
              <p className="text-xs font-bold text-emerald-700">Akurasi</p>
              <p className="text-2xl font-extrabold text-emerald-900 mt-1">
                {exercises.length ? Math.round((correctCount / exercises.length) * 100) : 100}%
              </p>
            </div>
            <div className="bg-amber-50 rounded-2xl p-4">
              <p className="text-xs font-bold text-amber-700">XP Didapat</p>
              <p className="text-2xl font-extrabold text-amber-900 mt-1">+{xp}</p>
            </div>
          </div>
          <button
            type="button"
            onClick={() => onComplete(xp)}
            className="mt-6 w-full py-3.5 rounded-2xl bg-emerald-600 hover:bg-emerald-700 text-white font-extrabold shadow-md"
          >
            Kembali ke Peta Pulau
          </button>
        </div>
      </div>
    );
  }

  const canCheck = (() => {
    switch (exercise.type) {
      case 'PICTURE_CHOICE':
        return selectedPictureId !== null;
      case 'MATCH_PAIRS':
        return matchedIds.size === (exercise.matchPairs?.length || 0);
      case 'PINYIN_KEYBOARD':
        return pinyinInput.trim().length > 0;
      case 'SENTENCE_BUILDER':
        return builtChips.length > 0;
      default:
        return selectedOption !== null;
    }
  })();

  const handleCheck = () => {
    let ok = false;
    switch (exercise.type) {
      case 'PICTURE_CHOICE': {
        const chosen = shuffledPictures.find((p) => p.id === selectedPictureId);
        ok = Boolean(chosen?.isCorrect);
        break;
      }
      case 'MATCH_PAIRS':
        ok = matchedIds.size === (exercise.matchPairs?.length || 0);
        break;
      case 'PINYIN_KEYBOARD': {
        const normUser = normalizePinyin(pinyinInput);
        const normTarget = normalizePinyin(exercise.correctAnswer || exercise.targetPinyin);
        ok = normUser.length > 0 && normUser === normTarget;
        break;
      }
      case 'SENTENCE_BUILDER': {
        const assembled = builtChips.map((i) => shuffledChips[i]).join('');
        const normUser = assembled.replace(/[\s，。？！、,.?!]/g, '').toLowerCase();
        const normAns = exercise.correctAnswer.replace(/[\s，。？！、,.?!]/g, '').toLowerCase();
        ok = normUser === normAns;
        break;
      }
      default:
        ok = selectedOption === exercise.correctAnswer;
        break;
    }

    setSubmitted(true);
    setIsCorrect(ok);
    if (ok) {
      setCorrectCount((c) => c + 1);
      setCombo((c) => c + 1);
    } else {
      setCombo(0);
    }
  };

  const handleNext = () => {
    if (idx + 1 >= exercises.length) {
      setFinished(true);
    } else {
      setIdx((i) => i + 1);
    }
  };

  const progressPct = ((idx + (submitted ? 1 : 0)) / exercises.length) * 100;

  const friendlyTitle = (() => {
    if (exercise.instruction && exercise.instruction.trim().length > 0) {
      return exercise.instruction;
    }
    switch (exercise.type) {
      case 'PICTURE_CHOICE':
        return 'Pilih gambar yang benar';
      case 'MATCH_PAIRS':
        return 'Ketuk pasangan yang sesuai';
      case 'PINYIN_KEYBOARD':
        return 'Ketik pinyin yang tepat';
      case 'SENTENCE_CHOICE':
        return 'Pilih terjemahan yang tepat';
      case 'SENTENCE_BUILDER':
        return 'Susun kalimat berikut';
      case 'FILL_BLANK':
        return 'Lengkapi kalimat berikut';
      default:
        return 'Jawab pertanyaan berikut';
    }
  })();

  const shouldShowTargetTranslation =
    Boolean(exercise.targetTranslation) &&
    exercise.type !== 'PICTURE_CHOICE' &&
    exercise.type !== 'SENTENCE_CHOICE';

  return (
    <div className="fixed inset-0 z-50 bg-slate-50 overflow-y-auto flex flex-col">
      {/* Sticky Top Bar matching APK LessonExerciseScreen */}
      <header className="sticky top-0 z-20 bg-white border-b border-slate-200 px-4 py-3">
        <div className="max-w-xl mx-auto flex items-center gap-3">
          <button
            type="button"
            onClick={onClose}
            className="p-2 rounded-xl text-slate-500 hover:bg-slate-100"
            aria-label="Tutup"
          >
            <X className="w-5 h-5" />
          </button>
          <div className="flex-1 flex flex-col gap-1">
            {combo >= 2 && (
              <div className="flex justify-center">
                <span className="inline-flex items-center gap-1 text-xs font-extrabold text-orange-600 bg-orange-50 border border-orange-200 px-2.5 py-0.5 rounded-full">
                  <Flame className="w-3.5 h-3.5 fill-orange-500" />
                  Combo x{combo}!
                </span>
              </div>
            )}
            <div className="h-3.5 bg-slate-200 rounded-full overflow-hidden">
              <div
                className="h-full bg-[#58CC02] rounded-full transition-all duration-300"
                style={{ width: `${progressPct}%` }}
              />
            </div>
          </div>
          <div className="flex items-center gap-1.5 text-rose-500">
            <Target className="w-5 h-5" />
            <span className="text-xs font-extrabold text-slate-500">
              {idx + 1}/{exercises.length}
            </span>
          </div>
        </div>
      </header>

      {/* Main Exercise Area (single scroll container — zero double scrollbar) */}
      <main className="flex-1 px-4 py-6 max-w-xl w-full mx-auto">
        <h2 className="text-lg sm:text-xl font-extrabold text-slate-900">
          {friendlyTitle}
        </h2>

        {/* Prompt Header */}
        {(exercise.targetHanzi || shouldShowTargetTranslation) && (
          <div className="mt-3 flex items-start gap-3 bg-white rounded-2xl border border-slate-200 p-4 shadow-xs">
            {exercise.audioToSpeak && (
              <button
                type="button"
                onClick={() => speakChinese(exercise.audioToSpeak)}
                className="shrink-0 w-11 h-11 rounded-xl bg-[#58CC02] hover:bg-[#4DB800] text-white flex items-center justify-center shadow"
                aria-label="Dengarkan"
              >
                <Volume2 className="w-5 h-5" />
              </button>
            )}
            <div className="min-w-0">
              {exercise.targetPinyin && exercise.type !== 'PINYIN_KEYBOARD' && (
                <p className="text-sm font-semibold text-emerald-700 tracking-wide">
                  {exercise.targetPinyin}
                </p>
              )}
              {exercise.targetHanzi && (
                <p className="text-2xl sm:text-3xl font-extrabold text-slate-900 leading-snug">
                  {exercise.targetHanzi}
                </p>
              )}
              {shouldShowTargetTranslation && (
                <p className="text-sm text-slate-500 mt-1">{exercise.targetTranslation}</p>
              )}
            </div>
          </div>
        )}

        {/* Type 1: PICTURE_CHOICE */}
        {exercise.type === 'PICTURE_CHOICE' && (
          <div className="mt-5 grid grid-cols-2 gap-3.5">
            {shuffledPictures.map((opt) => {
              const selected = selectedPictureId === opt.id;
              const borderClass = submitted
                ? opt.isCorrect
                  ? 'border-emerald-500 bg-emerald-50'
                  : selected
                  ? 'border-rose-500 bg-rose-50'
                  : 'border-slate-200 bg-white opacity-70'
                : selected
                ? 'border-emerald-500 bg-emerald-50/60 ring-2 ring-emerald-200'
                : 'border-slate-200 bg-white hover:border-emerald-300';

              return (
                <button
                  key={opt.id}
                  type="button"
                  disabled={submitted}
                  onClick={() => setSelectedPictureId(opt.id)}
                  className={`rounded-2xl border-2 border-b-4 p-3 flex flex-col items-center justify-between active:translate-y-0.5 transition-all ${borderClass}`}
                >
                  <div className="w-24 h-24 sm:w-28 sm:h-28 flex items-center justify-center">
                    {opt.imageRes ? (
                      <img
                        src={`/assets/drawable/${opt.imageRes}.webp`}
                        alt={opt.label}
                        className="max-w-full max-h-full object-contain"
                        loading="lazy"
                      />
                    ) : (
                      <span className="text-4xl">{opt.emoji || '🖼️'}</span>
                    )}
                  </div>
                  <span className="mt-2 text-sm font-bold text-slate-800 text-center leading-tight">
                    {opt.label}
                  </span>
                </button>
              );
            })}
          </div>
        )}

        {/* Type 2: MATCH_PAIRS */}
        {exercise.type === 'MATCH_PAIRS' && exercise.matchPairs && (
          <div className="mt-5 grid grid-cols-2 gap-3">
            <div className="space-y-2.5">
              {exercise.matchPairs.map((pair) => {
                const isMatched = matchedIds.has(pair.id);
                const isSel = selectedLeft === pair.id;
                return (
                  <button
                    key={pair.id}
                    type="button"
                    disabled={isMatched}
                    onClick={() => {
                      setSelectedLeft(pair.id);
                      speakChinese(pair.hanzi);
                    }}
                    className={`w-full rounded-2xl border-2 border-b-4 px-3 py-3 text-left active:translate-y-0.5 transition-all ${
                      isMatched
                        ? 'border-emerald-300 bg-emerald-50 text-emerald-700 opacity-60'
                        : isSel
                        ? 'border-[#2563EB] bg-blue-50 ring-2 ring-blue-200'
                        : 'border-slate-200 bg-white hover:border-blue-300'
                    }`}
                  >
                    <p className="text-xs font-semibold text-emerald-700">{pair.pinyin}</p>
                    <p className="text-lg font-extrabold text-slate-900">{pair.hanzi}</p>
                  </button>
                );
              })}
            </div>
            <div className="space-y-2.5">
              {shuffledMatchRight.map((pair) => {
                const isMatched = matchedIds.has(pair.id);
                return (
                  <button
                    key={pair.id}
                    type="button"
                    disabled={isMatched || !selectedLeft}
                    onClick={() => {
                      if (!selectedLeft) return;
                      if (selectedLeft === pair.id) {
                        const next = new Set(matchedIds);
                        next.add(pair.id);
                        setMatchedIds(next);
                        setSelectedLeft(null);
                        if (next.size === exercise.matchPairs!.length) {
                          setSubmitted(true);
                          setIsCorrect(true);
                          setCorrectCount((c) => c + 1);
                          setCombo((c) => c + 1);
                        }
                      } else {
                        setWrongPairFlash(true);
                        setTimeout(() => setWrongPairFlash(false), 400);
                        setSelectedLeft(null);
                      }
                    }}
                    className={`w-full rounded-2xl border-2 border-b-4 px-3 py-4 text-sm font-bold text-center active:translate-y-0.5 transition-all ${
                      isMatched
                        ? 'border-emerald-300 bg-emerald-50 text-emerald-700 opacity-60'
                        : wrongPairFlash
                        ? 'border-rose-400 bg-rose-50'
                        : 'border-slate-200 bg-white hover:border-[#2563EB] text-slate-800'
                    }`}
                  >
                    {pair.translation}
                  </button>
                );
              })}
            </div>
          </div>
        )}

        {/* Type 3: PINYIN_KEYBOARD */}
        {exercise.type === 'PINYIN_KEYBOARD' && (
          <div className="mt-5 space-y-3">
            <input
              type="text"
              value={pinyinInput}
              disabled={submitted}
              onChange={(e) => setPinyinInput(e.target.value)}
              onKeyDown={(e) => {
                if (e.key === 'Enter' && canCheck && !submitted) handleCheck();
              }}
              placeholder="Ketik pinyin di sini (tanpa nada juga boleh)..."
              className="w-full rounded-2xl border-2 border-slate-300 focus:border-emerald-500 focus:outline-none px-4 py-3.5 text-lg font-bold text-slate-900 bg-white"
            />
            {exercise.pinyinHint && (
              <p className="text-xs text-slate-500">Petunjuk: {exercise.pinyinHint}</p>
            )}
          </div>
        )}

        {/* Type 4: SENTENCE_BUILDER */}
        {exercise.type === 'SENTENCE_BUILDER' && (
          <div className="mt-5 space-y-4">
            <div className="min-h-[72px] rounded-2xl border-2 border-dashed border-slate-300 bg-white p-3 flex flex-wrap gap-2 items-center">
              {builtChips.length === 0 ? (
                <span className="text-sm text-slate-400">Ketuk kata di bawah untuk menyusun kalimat...</span>
              ) : (
                builtChips.map((chipIdx, pos) => (
                  <button
                    key={`${chipIdx}-${pos}`}
                    type="button"
                    disabled={submitted}
                    onClick={() => setBuiltChips((prev) => prev.filter((_, i) => i !== pos))}
                    className="px-3.5 py-2 rounded-xl bg-emerald-100 border border-emerald-300 text-emerald-950 font-bold text-base"
                  >
                    {shuffledChips[chipIdx]}
                  </button>
                ))
              )}
            </div>
            <div className="flex flex-wrap gap-2">
              {shuffledChips.map((chip, i) => {
                const used = builtChips.includes(i);
                return (
                  <button
                    key={`${chip}-${i}`}
                    type="button"
                    disabled={submitted || used}
                    onClick={() => setBuiltChips((prev) => [...prev, i])}
                    className={`px-3.5 py-2 rounded-xl border-2 font-bold text-base transition-all ${
                      used
                        ? 'border-slate-200 bg-slate-100 text-slate-300'
                        : 'border-slate-200 bg-white hover:border-emerald-400 text-slate-800 shadow-xs'
                    }`}
                  >
                    {chip}
                  </button>
                );
              })}
            </div>
            {builtChips.length > 0 && !submitted && (
              <button
                type="button"
                onClick={() => setBuiltChips([])}
                className="inline-flex items-center gap-1.5 text-xs font-bold text-slate-500 hover:text-slate-700"
              >
                <RotateCcw className="w-3.5 h-3.5" /> Ulangi susunan
              </button>
            )}
          </div>
        )}

        {/* Type 5 & 6: SENTENCE_CHOICE / FILL_BLANK / fallback */}
        {exercise.type !== 'PICTURE_CHOICE' &&
          exercise.type !== 'MATCH_PAIRS' &&
          exercise.type !== 'PINYIN_KEYBOARD' &&
          exercise.type !== 'SENTENCE_BUILDER' && (
            <div className="mt-5 space-y-2.5">
              {shuffledOptions.map((opt) => {
                const sel = selectedOption === opt;
                const isRight = opt === exercise.correctAnswer;
                const cls = submitted
                  ? isRight
                    ? 'border-emerald-500 bg-emerald-50 text-emerald-900'
                    : sel
                    ? 'border-rose-500 bg-rose-50 text-rose-900'
                    : 'border-slate-200 bg-white text-slate-500'
                  : sel
                  ? 'border-emerald-500 bg-emerald-50 text-emerald-950 ring-2 ring-emerald-200'
                  : 'border-slate-200 bg-white hover:border-emerald-300 text-slate-800';
                return (
                  <button
                    key={opt}
                    type="button"
                    disabled={submitted}
                    onClick={() => setSelectedOption(opt)}
                    className={`w-full text-left rounded-2xl border-2 px-4 py-3.5 font-bold text-base transition-all ${cls}`}
                  >
                    {opt}
                  </button>
                );
              })}
            </div>
          )}
      </main>

      {/* Sticky Bottom Action & Feedback Bar (Full-Width 3D Button matching APK) */}
      <footer
        className={`sticky bottom-0 z-20 border-t px-4 py-4 ${
          submitted
            ? isCorrect
              ? 'bg-emerald-50 border-emerald-200'
              : 'bg-rose-50 border-rose-200'
            : 'bg-white border-slate-200'
        }`}
      >
        <div className="max-w-xl mx-auto flex flex-col gap-3">
          {submitted && (
            <div className="flex items-start gap-2.5">
              {isCorrect ? (
                <CheckCircle2 className="w-6 h-6 text-emerald-600 shrink-0 mt-0.5" />
              ) : (
                <XCircle className="w-6 h-6 text-rose-600 shrink-0 mt-0.5" />
              )}
              <div>
                <p
                  className={`font-extrabold text-base ${
                    isCorrect ? 'text-emerald-800' : 'text-rose-800'
                  }`}
                >
                  {isCorrect ? 'Benar sekali!' : 'Kurang tepat'}
                </p>
                {!isCorrect && exercise.correctAnswer && (
                  <p className="text-sm text-rose-700 mt-0.5">
                    Jawaban benar: <span className="font-bold">{exercise.correctAnswer}</span>
                  </p>
                )}
              </div>
            </div>
          )}

          <button
            type="button"
            disabled={!submitted && !canCheck}
            onClick={submitted ? handleNext : handleCheck}
            className={`w-full py-3.5 rounded-2xl border-b-4 font-extrabold uppercase tracking-wide text-white active:translate-y-0.5 transition-all ${
              submitted
                ? isCorrect
                  ? 'bg-[#58CC02] hover:bg-[#4DB800] border-[#3E9A00]'
                  : 'bg-rose-500 hover:bg-rose-600 border-rose-700'
                : canCheck
                ? 'bg-[#58CC02] hover:bg-[#4DB800] border-[#3E9A00]'
                : 'bg-slate-300 border-slate-400 cursor-not-allowed'
            }`}
          >
            {submitted ? (idx + 1 >= exercises.length ? 'SELESAI' : 'LANJUTKAN') : 'PERIKSA'}
          </button>
        </div>
      </footer>
    </div>
  );
};
