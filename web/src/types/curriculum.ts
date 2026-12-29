export type ExerciseType =
  | 'PICTURE_CHOICE'
  | 'MATCH_PAIRS'
  | 'PINYIN_KEYBOARD'
  | 'SENTENCE_CHOICE'
  | 'SENTENCE_BUILDER'
  | 'FILL_BLANK'
  | 'AUDIO_CHOICE'
  | 'CHARACTER_WRITING'
  | 'FLASHCARD';

export interface PictureOption {
  id: string;
  label: string;
  sublabel?: string;
  iconName: string; // e.g. "art_expr_hey_oh"
  isCorrect: boolean;
}

export interface MatchPairItem {
  id: string;
  hanzi: string;
  pinyin: string;
  translation: string;
}

export interface Exercise {
  id: string;
  type: ExerciseType;
  title: string;
  targetHanzi?: string;
  targetPinyin?: string;
  targetTranslation?: string;
  sentenceWithBlank?: string;
  correctAnswer: string;
  audioToSpeak?: string;
  options?: string[];
  wordChips?: string[];
  keyboardKeys?: string[];
  pictureOptions?: PictureOption[];
  matchPairs?: MatchPairItem[];
}

export interface VocabWord {
  hanzi: string;
  pinyin: string;
  translation: string;
  hskLevel?: number;
}

export interface Lesson {
  id: string;
  title: string;
  subtitle?: string;
  newWords: VocabWord[];
  exercises?: Exercise[];
  exercisesPart1?: Exercise[];
  exercisesPart2?: Exercise[];
  exercisesPart3?: Exercise[];
}

export interface UnitNode {
  id: string;
  title: string;
  lessonId?: string;
  isBoss?: boolean;
}

export interface CurriculumUnit {
  id: string;
  unitNumber: number;
  hskLevel: number;
  title: string;
  subtitle?: string;
  description?: string;
  nodes: UnitNode[];
  lessons: Lesson[];
}

export interface CurriculumIndex {
  version: string;
  totalUnits: number;
  units: Pick<CurriculumUnit, 'id' | 'unitNumber' | 'hskLevel' | 'title' | 'subtitle'>[];
}
