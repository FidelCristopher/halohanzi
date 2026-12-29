import React, { useState } from 'react';
import { Award, BookCheck, Flame, RotateCcw, Settings, Sparkles, User } from 'lucide-react';
import type { PlaybackSpeed } from '../types/story';
import { loadProgress, resetProgress, saveProgress, type UserProgress } from '../lib/progressStore';

const SPEEDS: PlaybackSpeed[] = [0.8, 1.0, 1.2, 1.4];

export const SayaTab: React.FC = () => {
  const [progress, setProgress] = useState<UserProgress>(() => loadProgress());

  const updatePref = <K extends keyof UserProgress>(key: K, value: UserProgress[K]) => {
    const next = { ...progress, [key]: value };
    setProgress(next);
    saveProgress(next);
  };

  return (
    <div className="max-w-3xl mx-auto space-y-6">
      <header className="bg-white rounded-3xl border border-slate-200/80 p-6 shadow-sm flex items-center gap-4">
        <div className="w-16 h-16 rounded-3xl bg-gradient-to-br from-brand-500 to-brand-600 text-white flex items-center justify-center shadow-sm shrink-0">
          <User className="w-8 h-8" />
        </div>
        <div>
          <h2 className="text-xl sm:text-2xl font-extrabold text-slate-900">Pelajar HaloHanzi</h2>
          <p className="text-sm text-slate-500">
            Progres tersimpan otomatis di perangkat ini (localStorage).
          </p>
        </div>
      </header>

      {/* Stats Grid */}
      <div className="grid grid-cols-2 sm:grid-cols-4 gap-3">
        {[
          { label: 'Total XP', value: `${progress.xp}`, icon: Sparkles, color: 'text-amber-600 bg-amber-50' },
          { label: 'Streak Harian', value: `${progress.streakDays} hari`, icon: Flame, color: 'text-orange-600 bg-orange-50' },
          { label: 'Cerita Selesai', value: `${progress.completedStoryIds.length}`, icon: BookCheck, color: 'text-jade-600 bg-jade-50' },
          { label: 'Stage Selesai', value: `${progress.completedStageIds.length}`, icon: Award, color: 'text-ocean-700 bg-ocean-50' },
        ].map(({ label, value, icon: Icon, color }) => (
          <div key={label} className="bg-white rounded-3xl border border-slate-200/80 p-4 shadow-sm">
            <div className={`w-9 h-9 rounded-2xl flex items-center justify-center ${color}`}>
              <Icon className="w-4 h-4" />
            </div>
            <p className="text-xl font-extrabold text-slate-900 mt-3">{value}</p>
            <p className="text-xs text-slate-500 font-medium">{label}</p>
          </div>
        ))}
      </div>

      {/* Settings */}
      <section className="bg-white rounded-3xl border border-slate-200/80 p-6 shadow-sm space-y-5">
        <h3 className="font-extrabold text-base text-slate-900 flex items-center gap-2">
          <Settings className="w-4 h-4 text-slate-500" /> Pengaturan Belajar
        </h3>

        <div className="flex items-center justify-between gap-4">
          <div>
            <p className="text-sm font-bold text-slate-800">Tampilkan Pinyin Otomatis</p>
            <p className="text-xs text-slate-500">Menampilkan Pinyin di atas karakter Hanzi saat membuka cerita.</p>
          </div>
          <button
            type="button"
            onClick={() => updatePref('showPinyinByDefault', !progress.showPinyinByDefault)}
            className={`px-4 py-1.5 rounded-full text-xs font-bold transition-all ${
              progress.showPinyinByDefault ? 'bg-jade-600 text-white' : 'bg-slate-200 text-slate-700'
            }`}
          >
            {progress.showPinyinByDefault ? 'AKTIF' : 'NONAKTIF'}
          </button>
        </div>

        <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-3 pt-4 border-t border-slate-100">
          <div>
            <p className="text-sm font-bold text-slate-800">Kecepatan Audio Default</p>
            <p className="text-xs text-slate-500">Kecepatan pemutaran suara native zh-CN-XiaoxiaoNeural.</p>
          </div>
          <div className="inline-flex items-center gap-1 bg-slate-100 rounded-2xl p-1 self-start">
            {SPEEDS.map((s) => (
              <button
                key={s}
                type="button"
                onClick={() => updatePref('defaultAudioSpeed', s)}
                className={`px-3 py-1 rounded-xl text-xs font-bold transition-all ${
                  progress.defaultAudioSpeed === s ? 'bg-brand-600 text-white' : 'text-slate-600 hover:bg-white'
                }`}
              >
                {s.toFixed(1)}X
              </button>
            ))}
          </div>
        </div>

        <div className="pt-4 border-t border-slate-100 flex justify-end">
          <button
            type="button"
            onClick={() => setProgress(resetProgress())}
            className="inline-flex items-center gap-1.5 px-4 py-2 rounded-2xl text-xs font-bold text-brand-600 bg-brand-50 hover:bg-brand-100"
          >
            <RotateCcw className="w-3.5 h-3.5" /> Reset Progres Lokal
          </button>
        </div>
      </section>
    </div>
  );
};
