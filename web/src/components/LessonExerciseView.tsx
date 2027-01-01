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
  wordChipPinyins?: string[];
  options?: string[];
  pinyinHint?: string;
  explanation?: string;
  imageRes?: string;
  dialoguePromptHanzi?: string;
  dialoguePromptPinyin?: string;
  dialoguePromptTranslation?: string;
  dialogueResponseTemplate?: string;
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

const CJK_REGEX = /[\u4e00-\u9fff]/;

/**
 * Splits a Pinyin string into individual syllables matching expectedCount Hanzi characters,
 * mirroring PinyinSyllableSplitter.alignPerCharacter in APK.
 */
function splitPinyinSyllables(pinyin: string): string[] {
  const cleaned = pinyin.trim();
  if (!cleaned) return [];
  const rawTokens = cleaned.split(/\s+/).filter(Boolean);
  const syllableRegex =
    /(?:zh|ch|sh|[bpmfdtnlgkhjqxrzcsyw])?[aāáǎàeēéěèiīíǐìoōóǒòuūúǔùüǖǘǚǜ]+(?:ng|n|r)?/gi;

  const out: string[] = [];
  for (const tok of rawTokens) {
    // Strip trailing punctuation
    const stripped = tok.replace(/[,.?!，。？！、；：""'']+$/g, '');
    if (!stripped) continue;
    const matches = stripped.match(syllableRegex);
    if (matches && matches.length > 0) {
      out.push(...matches);
    } else {
      out.push(stripped);
    }
  }
  return out;
}

function alignPerCharacter(
  hanzi: string,
  pinyin: string
): Array<{ char: string; pinyin: string }> {
  const chars = Array.from(hanzi);
  const syllables = splitPinyinSyllables(pinyin);
  let sylIdx = 0;

  return chars.map((ch) => {
    if (CJK_REGEX.test(ch)) {
      const syl = syllables[sylIdx] ?? '';
      sylIdx += 1;
      return { char: ch, pinyin: syl };
    }
    return { char: ch, pinyin: '' };
  });
}

/** Per-character aligned Pinyin-over-Hanzi renderer (100% parity with DialogueStaticPromptBubble in APK) */
const AlignedPinyinHanzi: React.FC<{
  hanzi: string;
  pinyin?: string;
  hanziClassName?: string;
  pinyinClassName?: string;
}> = ({
  hanzi,
  pinyin = '',
  hanziClassName = 'text-xl sm:text-2xl font-bold text-[#2E140B] leading-tight',
  pinyinClassName = 'text-[12px] font-semibold text-[#6B7280] leading-tight',
}) => {
  const pairs = useMemo(() => alignPerCharacter(hanzi, pinyin), [hanzi, pinyin]);

  return (
    <div className="flex flex-wrap items-end gap-x-1.5 gap-y-1">
      {pairs.map((item, i) => (
        <span key={`${item.char}-${i}`} className="inline-flex flex-col items-center">
          <span className={`${pinyinClassName} min-h-[15px]`}>{item.pinyin || '\u00A0'}</span>
          <span className={hanziClassName}>{item.char}</span>
        </span>
      ))}
    </div>
  );
};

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
    const base = exercise.wordChips.map((text, idx) => ({
      text,
      pinyin: exercise.wordChipPinyins?.[idx] || '',
    }));
    if (base.length <= 1) return base;
    const normAns = exercise.correctAnswer.replace(/[\s，。？！、,.?!]/g, '').toLowerCase();
    for (let attempt = 0; attempt < 8; attempt++) {
      const cand = seededShuffle(base, `${exercise.id}_${attempt}`);
      const joined = cand
        .map((c) => c.text)
        .join('')
        .replace(/[\s，。？！、,.?!]/g, '')
        .toLowerCase();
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
      <div className="fixed inset-0 z-50 bg-[#FAFBF7] flex items-center justify-center p-6">
        <div className="bg-white rounded-3xl border-2 border-[#E5E7EB] shadow-2xl max-w-md w-full p-8 text-center">
          <div className="w-20 h-20 mx-auto rounded-full bg-[#FFF3E8] flex items-center justify-center mb-4">
            <Trophy className="w-10 h-10 text-[#FF7A1A]" />
          </div>
          <h2 className="text-2xl font-extrabold text-[#2E140B]">Latihan Selesai!</h2>
          <p className="text-sm text-[#6B7280] mt-1">
            Bab {unitNumber} · {stageTitle} ({partLabel})
          </p>
          <div className="mt-6 grid grid-cols-2 gap-3">
            <div className="bg-[#FFF3E8] rounded-2xl p-4">
              <p className="text-xs font-bold text-[#D95B00]">Akurasi</p>
              <p className="text-2xl font-extrabold text-[#2E140B] mt-1">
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
            className="mt-6 w-full py-3.5 rounded-2xl bg-[#FF7A1A] hover:bg-[#F06D0D] text-white font-extrabold shadow-[0_4px_0_#D95B00] active:translate-y-0.5 transition-all"
          >
            Kembali ke Peta Belajar
          </button>
        </div>
      </div>
    );
  }

  const usesChipBuilder =
    exercise.type === 'SENTENCE_BUILDER' ||
    ((exercise.type === 'DIALOGUE_COMPLETE' || exercise.type === 'IMAGE_SENTENCE_COMPLETE') &&
      Boolean(exercise.wordChips && exercise.wordChips.length > 0) &&
      !(exercise.options && exercise.options.length > 0));

  const canCheck = (() => {
    if (usesChipBuilder) return builtChips.length > 0;
    switch (exercise.type) {
      case 'PICTURE_CHOICE':
        return selectedPictureId !== null;
      case 'MATCH_PAIRS':
        return matchedIds.size === (exercise.matchPairs?.length || 0);
      case 'PINYIN_KEYBOARD':
        return pinyinInput.trim().length > 0;
      default:
        return selectedOption !== null;
    }
  })();

  const handleCheck = () => {
    let ok = false;
    if (usesChipBuilder) {
      const assembled = builtChips.map((i) => shuffledChips[i]?.text || '').join('');
      const normUser = assembled.replace(/[\s，。？！、,.?!]/g, '').toLowerCase();
      const normAns = exercise.correctAnswer.replace(/[\s，。？！、,.?!]/g, '').toLowerCase();
      ok = normUser === normAns;
    } else {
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
        default:
          ok = selectedOption === exercise.correctAnswer;
          break;
      }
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
      case 'DIALOGUE_COMPLETE':
        return 'Lengkapi percakapan berikut';
      case 'IMAGE_SENTENCE_COMPLETE':
        return 'Lengkapi kalimat sesuai gambar';
      default:
        return 'Jawab pertanyaan berikut';
    }
  })();

  const shouldShowTargetTranslation =
    Boolean(exercise.targetTranslation) &&
    exercise.type !== 'PICTURE_CHOICE' &&
    exercise.type !== 'SENTENCE_CHOICE';

  return (
    <div className="fixed inset-0 z-50 bg-[#FAFBF7] overflow-y-auto flex flex-col">
      {/* Sticky Top Bar */}
      <header className="sticky top-0 z-20 bg-white border-b border-[#E5E7EB] px-4 py-3">
        <div className="max-w-xl mx-auto flex items-center gap-3">
          <button
            type="button"
            onClick={onClose}
            className="p-2 rounded-xl text-[#6B7280] hover:bg-[#F3F4F6]"
            aria-label="Tutup"
          >
            <X className="w-5 h-5" />
          </button>
          <div className="flex-1 flex flex-col gap-1">
            {combo >= 2 && (
              <div className="flex justify-center">
                <span className="inline-flex items-center gap-1 text-xs font-extrabold text-[#D95B00] bg-[#FFF3E8] border border-[#FF7A1A]/30 px-2.5 py-0.5 rounded-full">
                  <Flame className="w-3.5 h-3.5 fill-[#FF7A1A] text-[#FF7A1A]" />
                  Combo x{combo}!
                </span>
              </div>
            )}
            <div className="h-3.5 bg-[#E5E7EB] rounded-full overflow-hidden">
              <div
                className="h-full bg-[#FF7A1A] rounded-full transition-all duration-300"
                style={{ width: `${progressPct}%` }}
              />
            </div>
          </div>
          <div className="flex items-center gap-1.5 text-[#FF7A1A]">
            <Target className="w-5 h-5" />
            <span className="text-xs font-extrabold text-[#6B7280]">
              {idx + 1}/{exercises.length}
            </span>
          </div>
        </div>
      </header>

      {/* Main Exercise Area */}
      <main className="flex-1 px-4 py-6 max-w-xl w-full mx-auto">
        <h2 className="text-lg sm:text-xl font-extrabold text-[#2E140B]">{friendlyTitle}</h2>

        {/* DIALOGUE_COMPLETE Prompt Bubble with Per-Character Pinyin-Hanzi Alignment */}
        {exercise.type === 'DIALOGUE_COMPLETE' && (
          <div className="mt-4 space-y-3">
            <div className="flex items-start gap-3">
              <div className="w-10 h-10 rounded-full bg-[#FFF3E8] border border-[#FF7A1A]/30 flex items-center justify-center shrink-0 overflow-hidden">
                <img
                  src="/images/mascot_red_panda.png"
                  alt="Pembicara"
                  className="w-9 h-9 object-contain"
                />
              </div>
              <div className="flex-1 bg-white rounded-2xl rounded-tl-sm border-2 border-[#E5E7EB] p-4 shadow-xs">
                <div className="flex items-start gap-3">
                  {exercise.audioToSpeak && (
                    <button
                      type="button"
                      onClick={() => speakChinese(exercise.audioToSpeak)}
                      className="shrink-0 w-10 h-10 rounded-xl bg-[#25B5BD] hover:bg-[#1E9BA2] text-white flex items-center justify-center shadow-sm transition-colors"
                      aria-label="Dengarkan"
                    >
                      <Volume2 className="w-5 h-5" />
                    </button>
                  )}
                  <div className="min-w-0">
                    <AlignedPinyinHanzi
                      hanzi={exercise.dialoguePromptHanzi || exercise.targetHanzi}
                      pinyin={exercise.dialoguePromptPinyin || exercise.targetPinyin}
                    />
                    {(exercise.dialoguePromptTranslation || exercise.targetTranslation) && (
                      <p className="text-xs font-medium text-[#6B7280] mt-1.5">
                        {exercise.dialoguePromptTranslation || exercise.targetTranslation}
                      </p>
                    )}
                  </div>
                </div>
              </div>
            </div>

            {/* Speaker B response underline slot (HaloHanzi Orange #FF7A1A) */}
            <div className="flex justify-end">
              <div className="w-[88%] bg-white rounded-2xl rounded-tr-sm border-2 border-[#E5E7EB] p-4">
                <p className="text-[11px] font-bold uppercase tracking-wider text-[#6B7280] mb-1.5">
                  Jawabanmu
                </p>
                <div className="min-h-[34px] border-b-2 border-[#FF7A1A] pb-1 flex items-center">
                  <span className="text-lg font-bold text-[#2E140B]">
                    {usesChipBuilder
                      ? builtChips.map((i) => shuffledChips[i]?.text).join(' ')
                      : selectedOption || ''}
                  </span>
                </div>
              </div>
            </div>
          </div>
        )}

        {/* IMAGE_SENTENCE_COMPLETE Prompt Card (16:10 scene card) */}
        {exercise.type === 'IMAGE_SENTENCE_COMPLETE' && (
          <div className="mt-4 bg-white rounded-2xl border-2 border-[#E5E7EB] p-4 shadow-xs space-y-3">
            {exercise.imageRes && (
              <div className="w-full aspect-[16/10] rounded-xl bg-[#FFFDF6] border border-[#FFEBD6] flex items-center justify-center overflow-hidden">
                <img
                  src={`/assets/drawable/${exercise.imageRes}.webp`}
                  alt={exercise.targetTranslation || 'Gambar soal'}
                  className="w-full h-full object-cover"
                />
              </div>
            )}
            <div className="flex items-start gap-3">
              {exercise.audioToSpeak && (
                <button
                  type="button"
                  onClick={() => speakChinese(exercise.audioToSpeak)}
                  className="shrink-0 w-10 h-10 rounded-xl bg-[#25B5BD] hover:bg-[#1E9BA2] text-white flex items-center justify-center shadow-sm transition-colors"
                  aria-label="Dengarkan"
                >
                  <Volume2 className="w-5 h-5" />
                </button>
              )}
              <div className="min-w-0 flex-1">
                {exercise.targetHanzi && (
                  <AlignedPinyinHanzi
                    hanzi={exercise.targetHanzi}
                    pinyin={exercise.targetPinyin}
                  />
                )}
                {exercise.targetTranslation && (
                  <p className="text-sm text-[#6B7280] mt-1">{exercise.targetTranslation}</p>
                )}
                <div className="mt-2.5 min-h-[30px] border-b-2 border-[#FF7A1A] pb-1">
                  <span className="text-base font-bold text-[#2E140B]">
                    {usesChipBuilder
                      ? builtChips.map((i) => shuffledChips[i]?.text).join(' ')
                      : selectedOption || ''}
                  </span>
                </div>
              </div>
            </div>
          </div>
        )}

        {/* Standard Prompt Header (for non-dialogue / non-image-sentence types) */}
        {exercise.type !== 'DIALOGUE_COMPLETE' &&
          exercise.type !== 'IMAGE_SENTENCE_COMPLETE' &&
          (exercise.targetHanzi || shouldShowTargetTranslation) && (
            <div className="mt-3 flex items-start gap-3 bg-white rounded-2xl border-2 border-[#E5E7EB] p-4 shadow-xs">
              {exercise.audioToSpeak && (
                <button
                  type="button"
                  onClick={() => speakChinese(exercise.audioToSpeak)}
                  className="shrink-0 w-11 h-11 rounded-xl bg-[#25B5BD] hover:bg-[#1E9BA2] text-white flex items-center justify-center shadow-sm transition-colors"
                  aria-label="Dengarkan"
                >
                  <Volume2 className="w-5 h-5" />
                </button>
              )}
              <div className="min-w-0">
                {exercise.targetHanzi && exercise.type !== 'PINYIN_KEYBOARD' ? (
                  <AlignedPinyinHanzi
                    hanzi={exercise.targetHanzi}
                    pinyin={exercise.targetPinyin}
                  />
                ) : (
                  exercise.targetHanzi && (
                    <p className="text-2xl sm:text-3xl font-bold text-[#2E140B] leading-snug">
                      {exercise.targetHanzi}
                    </p>
                  )
                )}
                {shouldShowTargetTranslation && (
                  <p className="text-sm text-[#6B7280] mt-1.5">{exercise.targetTranslation}</p>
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
                  : 'border-[#E5E7EB] bg-white opacity-70'
                : selected
                ? 'border-[#FF7A1A] bg-[#FFF4E6] ring-2 ring-[#FF7A1A]/20'
                : 'border-[#E5E7EB] bg-white hover:border-[#FF7A1A]/60';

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
                  <span className="mt-2 text-sm font-bold text-[#2E140B] text-center leading-tight">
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
                        ? 'border-[#FF7A1A] bg-[#FFF4E6] ring-2 ring-[#FF7A1A]/20'
                        : 'border-[#E5E7EB] bg-white hover:border-[#FF7A1A]/60'
                    }`}
                  >
                    <p className="text-xs font-semibold text-[#6B7280]">{pair.pinyin}</p>
                    <p className="text-lg font-bold text-[#2E140B]">{pair.hanzi}</p>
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
                        : 'border-[#E5E7EB] bg-white hover:border-[#FF7A1A] text-[#2E140B]'
                    }`}
                  >
                    {pair.translation}
                  </button>
                );
              })}
            </div>
          </div>
        )}

        {/* Type 3: PINYIN_KEYBOARD (HaloHanzi Orange #FF7A1A underline) */}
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
              className="w-full rounded-2xl border-2 border-[#E5E7EB] border-b-4 border-b-[#FF7A1A] focus:border-[#FF7A1A] focus:outline-none px-4 py-3.5 text-lg font-bold text-[#2E140B] bg-white"
            />
            {exercise.pinyinHint && (
              <p className="text-xs font-medium text-[#6B7280]">Petunjuk: {exercise.pinyinHint}</p>
            )}
          </div>
        )}

        {/* Type 4: SENTENCE_BUILDER (and chip-based DIALOGUE_COMPLETE / IMAGE_SENTENCE_COMPLETE) */}
        {usesChipBuilder && (
          <div className="mt-5 space-y-4">
            {/* Selected Answer Area with HaloHanzi Orange #FF7A1A underline */}
            <div className="min-h-[76px] rounded-2xl border-b-2 border-[#FF7A1A] bg-white px-3 py-3 flex flex-wrap gap-2 items-center shadow-xs">
              {builtChips.length === 0 ? (
                <span className="text-sm text-[#9CA3AF]">
                  Ketuk kata di bawah untuk menyusun kalimat...
                </span>
              ) : (
                builtChips.map((chipIdx, pos) => {
                  const chip = shuffledChips[chipIdx];
                  if (!chip) return null;
                  return (
                    <button
                      key={`${chipIdx}-${pos}`}
                      type="button"
                      disabled={submitted}
                      onClick={() => setBuiltChips((prev) => prev.filter((_, i) => i !== pos))}
                      className="px-3.5 py-2 rounded-xl bg-white border-2 border-[#FF7A1A] shadow-[0_2px_0_#FF7A1A] flex flex-col items-center leading-tight"
                    >
                      {chip.pinyin && (
                        <span className="text-[11px] font-semibold text-[#6B7280]">
                          {chip.pinyin}
                        </span>
                      )}
                      <span className="text-base font-bold text-[#2E140B]">{chip.text}</span>
                    </button>
                  );
                })
              )}
            </div>

            {/* Word Bank */}
            <div className="flex flex-wrap gap-2">
              {shuffledChips.map((chip, i) => {
                const used = builtChips.includes(i);
                return (
                  <button
                    key={`${chip.text}-${i}`}
                    type="button"
                    disabled={submitted || used}
                    onClick={() => setBuiltChips((prev) => [...prev, i])}
                    className={`px-3.5 py-2 rounded-xl border-2 border-b-4 flex flex-col items-center leading-tight transition-all ${
                      used
                        ? 'border-[#E5E7EB] bg-[#F3F4F6] text-transparent select-none'
                        : 'border-[#E5E7EB] bg-white hover:border-[#FF7A1A] text-[#2E140B] active:translate-y-0.5'
                    }`}
                  >
                    {chip.pinyin && (
                      <span
                        className={`text-[11px] font-semibold ${
                          used ? 'text-transparent' : 'text-[#6B7280]'
                        }`}
                      >
                        {chip.pinyin}
                      </span>
                    )}
                    <span className="text-base font-bold">{chip.text}</span>
                  </button>
                );
              })}
            </div>

            {builtChips.length > 0 && !submitted && (
              <button
                type="button"
                onClick={() => setBuiltChips([])}
                className="inline-flex items-center gap-1.5 text-xs font-bold text-[#6B7280] hover:text-[#2E140B]"
              >
                <RotateCcw className="w-3.5 h-3.5" /> Ulangi susunan
              </button>
            )}
          </div>
        )}

        {/* Option-based types: SENTENCE_CHOICE / FILL_BLANK / option-based DIALOGUE_COMPLETE / IMAGE_SENTENCE_COMPLETE */}
        {!usesChipBuilder &&
          exercise.type !== 'PICTURE_CHOICE' &&
          exercise.type !== 'MATCH_PAIRS' &&
          exercise.type !== 'PINYIN_KEYBOARD' && (
            <div className="mt-5 space-y-2.5">
              {shuffledOptions.map((opt) => {
                const sel = selectedOption === opt;
                const isRight = opt === exercise.correctAnswer;
                const cls = submitted
                  ? isRight
                    ? 'border-emerald-500 bg-emerald-50 text-emerald-900'
                    : sel
                    ? 'border-rose-500 bg-rose-50 text-rose-900'
                    : 'border-[#E5E7EB] bg-white text-[#9CA3AF]'
                  : sel
                  ? 'border-[#FF7A1A] bg-[#FFF4E6] text-[#2E140B] ring-2 ring-[#FF7A1A]/20'
                  : 'border-[#E5E7EB] bg-white hover:border-[#FF7A1A]/60 text-[#2E140B]';
                return (
                  <button
                    key={opt}
                    type="button"
                    disabled={submitted}
                    onClick={() => setSelectedOption(opt)}
                    className={`w-full text-left rounded-2xl border-2 border-b-4 px-4 py-3.5 font-bold text-base active:translate-y-0.5 transition-all ${cls}`}
                  >
                    {opt}
                  </button>
                );
              })}
            </div>
          )}
      </main>

      {/* Sticky Bottom Action & Feedback Bar */}
      <footer
        className={`sticky bottom-0 z-20 border-t px-4 py-4 ${
          submitted
            ? isCorrect
              ? 'bg-emerald-50 border-emerald-200'
              : 'bg-rose-50 border-rose-200'
            : 'bg-white border-[#E5E7EB]'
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
                ? 'bg-[#FF7A1A] hover:bg-[#F06D0D] border-[#D95B00]'
                : 'bg-[#D1D5DB] border-[#9CA3AF] cursor-not-allowed'
            }`}
          >
            {submitted ? (idx + 1 >= exercises.length ? 'SELESAI' : 'LANJUTKAN') : 'PERIKSA'}
          </button>
        </div>
      </footer>
    </div>
  );
};
