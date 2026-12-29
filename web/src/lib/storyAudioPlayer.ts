import type { PlaybackSpeed } from '../types/story';

const R2_BASE_URL = 'https://pub-621c0767a2494f3d8788c2845f633b7a.r2.dev/story_audio';

export interface PlaySentenceOptions {
  storyId: string;
  sentenceId: string;
  hanziFallback: string;
  speed?: PlaybackSpeed;
  onStart?: () => void;
  onEnd?: () => void;
  onError?: (err: unknown) => void;
}

/**
 * Web StoryAudioPlayer:
 * - Streams high-quality zh-CN-XiaoxiaoNeural (-30%) MP3 directly from Cloudflare R2
 * - Supports playbackRate (0.8X / 1.0X / 1.2X / 1.4X)
 * - Automatic fallback to Web Speech API (window.speechSynthesis, zh-CN) if offline/network fails
 */
class StoryAudioPlayer {
  private audio: HTMLAudioElement | null = null;
  private currentSpeed: PlaybackSpeed = 1.0;

  getAudioUrl(storyId: string, sentenceId: string): string {
    return `${R2_BASE_URL}/${encodeURIComponent(storyId)}/${encodeURIComponent(sentenceId)}.mp3`;
  }

  setSpeed(speed: PlaybackSpeed): void {
    this.currentSpeed = speed;
    if (this.audio) {
      this.audio.playbackRate = speed;
    }
  }

  getSpeed(): PlaybackSpeed {
    return this.currentSpeed;
  }

  stop(): void {
    if (this.audio) {
      this.audio.pause();
      this.audio.currentTime = 0;
      this.audio.onended = null;
      this.audio.onerror = null;
      this.audio = null;
    }
    if (typeof window !== 'undefined' && 'speechSynthesis' in window) {
      window.speechSynthesis.cancel();
    }
  }

  playSentence(opts: PlaySentenceOptions): void {
    this.stop();
    const speed = opts.speed ?? this.currentSpeed;
    this.currentSpeed = speed;

    const url = this.getAudioUrl(opts.storyId, opts.sentenceId);
    const audio = new Audio(url);
    audio.playbackRate = speed;
    audio.preload = 'auto';
    this.audio = audio;

    let fellBack = false;
    const triggerFallback = (err?: unknown) => {
      if (fellBack) return;
      fellBack = true;
      this.audio = null;
      this.speakFallback(opts.hanziFallback, speed, opts.onStart, opts.onEnd, () => opts.onError?.(err));
    };

    audio.onplay = () => opts.onStart?.();
    audio.onended = () => {
      this.audio = null;
      opts.onEnd?.();
    };
    audio.onerror = (e) => triggerFallback(e);

    audio.play().catch((err) => triggerFallback(err));
  }

  speakText(text: string, speed?: PlaybackSpeed, onEnd?: () => void): void {
    this.stop();
    this.speakFallback(text, speed ?? this.currentSpeed, undefined, onEnd);
  }

  private speakFallback(
    text: string,
    speed: PlaybackSpeed,
    onStart?: () => void,
    onEnd?: () => void,
    onError?: () => void,
  ): void {
    if (typeof window === 'undefined' || !('speechSynthesis' in window)) {
      onError?.();
      onEnd?.();
      return;
    }
    try {
      const utter = new SpeechSynthesisUtterance(text);
      utter.lang = 'zh-CN';
      utter.rate = Math.max(0.5, Math.min(2.0, speed * 0.85));
      utter.onstart = () => onStart?.();
      utter.onend = () => onEnd?.();
      utter.onerror = () => {
        onError?.();
        onEnd?.();
      };
      window.speechSynthesis.speak(utter);
    } catch {
      onError?.();
      onEnd?.();
    }
  }
}

export const storyAudioPlayer = new StoryAudioPlayer();
