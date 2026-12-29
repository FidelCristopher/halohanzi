import type { PlaybackSpeed } from '../types/story';

export interface UserProgress {
  xp: number;
  streakDays: number;
  lastActiveDate: string; // YYYY-MM-DD
  completedStoryIds: string[];
  completedStageIds: string[];
  savedVocabCount: number;
  showPinyinByDefault: boolean;
  defaultAudioSpeed: PlaybackSpeed;
}

const STORAGE_KEY = 'halohanzi_web_progress_v1';

const todayKey = (): string => new Date().toISOString().slice(0, 10);

const DEFAULT_PROGRESS: UserProgress = {
  xp: 0,
  streakDays: 1,
  lastActiveDate: todayKey(),
  completedStoryIds: [],
  completedStageIds: [],
  savedVocabCount: 0,
  showPinyinByDefault: true,
  defaultAudioSpeed: 1.0,
};

export function loadProgress(): UserProgress {
  if (typeof window === 'undefined') return { ...DEFAULT_PROGRESS };
  try {
    const raw = window.localStorage.getItem(STORAGE_KEY);
    if (!raw) return { ...DEFAULT_PROGRESS };
    const parsed = JSON.parse(raw) as Partial<UserProgress>;
    return {
      ...DEFAULT_PROGRESS,
      ...parsed,
      completedStoryIds: Array.isArray(parsed.completedStoryIds) ? parsed.completedStoryIds : [],
      completedStageIds: Array.isArray(parsed.completedStageIds) ? parsed.completedStageIds : [],
    };
  } catch {
    return { ...DEFAULT_PROGRESS };
  }
}

export function saveProgress(next: UserProgress): void {
  if (typeof window === 'undefined') return;
  try {
    window.localStorage.setItem(STORAGE_KEY, JSON.stringify(next));
  } catch {
    // Ignore storage quota errors
  }
}

export function addXp(amount: number): UserProgress {
  const curr = loadProgress();
  const today = todayKey();
  const streakDays = curr.lastActiveDate === today ? curr.streakDays : curr.streakDays + 1;
  const updated: UserProgress = {
    ...curr,
    xp: curr.xp + amount,
    streakDays,
    lastActiveDate: today,
  };
  saveProgress(updated);
  return updated;
}

export function markStoryCompleted(storyId: string): UserProgress {
  const curr = loadProgress();
  if (curr.completedStoryIds.includes(storyId)) return curr;
  const updated = addXp(25);
  updated.completedStoryIds = [...updated.completedStoryIds, storyId];
  saveProgress(updated);
  return updated;
}

export function resetProgress(): UserProgress {
  const fresh = { ...DEFAULT_PROGRESS, lastActiveDate: todayKey() };
  saveProgress(fresh);
  return fresh;
}
