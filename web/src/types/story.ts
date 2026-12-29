export interface WordToken {
  hanzi: string;
  pinyin: string;
  translation: string;
  note?: string;
}

export interface Sentence {
  id: string;
  hanzi: string;
  pinyin: string;
  translation: string;
  tokens: WordToken[];
}

export interface StoryQuestion {
  id: string;
  questionText: string;
  options: string[];
  correctAnswerIndex: number;
  explanation?: string;
}

export interface Story {
  id: string;
  titleHanzi: string;
  titlePinyin: string;
  titleTranslation: string;
  level: string; // "HSK 1" .. "HSK 6"
  category: string;
  description: string;
  coverEmoji: string;
  coverImage?: string; // e.g. "/assets/drawable/cover_story_hsk3_two_letters.jpg"
  coverImageName?: string; // legacy fallback
  estimatedReadMinutes: number;
  sentences: Sentence[];
  questions: StoryQuestion[];
}

export type PlaybackSpeed = 0.8 | 1.0 | 1.2 | 1.4;
