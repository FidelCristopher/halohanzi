import React, { useState } from 'react';
import {
  Award,
  Bell,
  BookOpen,
  Edit3,
  Flame,
  GraduationCap,
  Rocket,
  SlidersHorizontal,
  Volume2,
  X,
  Zap,
} from 'lucide-react';
import { loadProgress, saveProgress, type UserProgress } from '../lib/progressStore';

interface AvatarOption {
  label: string;
  src: string;
}

const PROFILE_AVATARS: AvatarOption[] = [
  { label: 'Santai', src: '/assets/drawable/art_person_single.webp' },
  { label: 'Profesional', src: '/assets/drawable/art_work_gentleman.webp' },
  { label: 'Pelajar', src: '/assets/drawable/art_person_murid.webp' },
  { label: 'Pengajar', src: '/assets/drawable/art_person_guru.webp' },
  { label: 'Medis', src: '/assets/drawable/art_person_dokter.webp' },
];

const DAILY_GOALS = [
  { minutes: 5, label: 'Ringan' },
  { minutes: 10, label: 'Santai' },
  { minutes: 15, label: 'Fokus' },
  { minutes: 20, label: 'Intensif' },
];

const STORAGE_PROFILE_KEY = 'halohanzi_profile_prefs_v1';

interface ProfilePrefs {
  userName: string;
  avatarIndex: number;
  dailyGoalMinutes: number;
  soundAudioEnabled: boolean;
  dailyReminderEnabled: boolean;
}

function loadProfilePrefs(): ProfilePrefs {
  try {
    const raw = localStorage.getItem(STORAGE_PROFILE_KEY);
    if (raw) {
      const parsed = JSON.parse(raw);
      return {
        userName: parsed.userName || 'Pelajar HaloHanzi',
        avatarIndex: Number.isInteger(parsed.avatarIndex)
          ? Math.max(0, Math.min(PROFILE_AVATARS.length - 1, parsed.avatarIndex))
          : 0,
        dailyGoalMinutes: parsed.dailyGoalMinutes || 10,
        soundAudioEnabled: parsed.soundAudioEnabled ?? true,
        dailyReminderEnabled: parsed.dailyReminderEnabled ?? true,
      };
    }
  } catch {
    // ignore
  }
  return {
    userName: 'Pelajar HaloHanzi',
    avatarIndex: 0,
    dailyGoalMinutes: 10,
    soundAudioEnabled: true,
    dailyReminderEnabled: true,
  };
}

export const SayaTab: React.FC = () => {
  const [progress, setProgress] = useState<UserProgress>(() => loadProgress());
  const [prefs, setPrefs] = useState<ProfilePrefs>(() => loadProfilePrefs());
  const [showEditModal, setShowEditModal] = useState(false);
  const [draftName, setDraftName] = useState(prefs.userName);
  const [draftAvatar, setDraftAvatar] = useState(prefs.avatarIndex);

  const updatePrefs = (patch: Partial<ProfilePrefs>) => {
    const next = { ...prefs, ...patch };
    setPrefs(next);
    try {
      localStorage.setItem(STORAGE_PROFILE_KEY, JSON.stringify(next));
    } catch {
      // ignore
    }
  };

  const toggleAutoPinyin = () => {
    const next: UserProgress = {
      ...progress,
      showPinyinByDefault: !progress.showPinyinByDefault,
    };
    setProgress(next);
    saveProgress(next);
  };

  const completedStages = progress.completedStageIds.length;
  const hsk1Completed = Math.min(16, Math.floor(completedStages / 4));
  const hsk2Completed = Math.min(14, Math.max(0, Math.floor((completedStages - 64) / 4)));
  const hsk3Completed = Math.min(25, Math.max(0, Math.floor((completedStages - 120) / 4)));
  const hsk4Completed = Math.min(50, Math.max(0, Math.floor((completedStages - 220) / 4)));

  const masteredWordsCount = Math.max(
    completedStages * 6,
    progress.completedStoryIds.length * 12
  );
  const streakDays = Math.max(1, progress.streakDays);
  const totalXp = progress.xp;

  const currentLevelLabel =
    hsk4Completed > 0 || hsk3Completed >= 25
      ? 'HSK 4 · Mahir'
      : hsk3Completed > 0 || hsk2Completed >= 14
      ? 'HSK 3 · Menengah'
      : hsk2Completed > 0 || hsk1Completed >= 16
      ? 'HSK 2 · Dasar'
      : 'HSK 1 · Pemula';

  const levelProgressList = [
    {
      level: 1,
      title: 'New HSK 1',
      completedUnits: hsk1Completed,
      totalUnits: 16,
      officialWords: 300,
      accentColor: '#4CAF17',
      softBgColor: '#EAF7DF',
    },
    {
      level: 2,
      title: 'New HSK 2',
      completedUnits: hsk2Completed,
      totalUnits: 14,
      officialWords: 200,
      accentColor: '#0369A1',
      softBgColor: '#E0F2FE',
    },
    {
      level: 3,
      title: 'New HSK 3',
      completedUnits: hsk3Completed,
      totalUnits: 25,
      officialWords: 500,
      accentColor: '#F59E0B',
      softBgColor: '#FEF3C7',
    },
    {
      level: 4,
      title: 'New HSK 4',
      completedUnits: hsk4Completed,
      totalUnits: 50,
      officialWords: 1000,
      accentColor: '#7E22CE',
      softBgColor: '#F3E8FF',
    },
  ];

  const achievements = [
    {
      title: 'Pemula HSK 1',
      subtitle: 'Tuntaskan 1 bab HSK 1',
      unlocked: hsk1Completed >= 1,
      progressText: hsk1Completed >= 1 ? 'Tercapai' : `${hsk1Completed}/1 bab`,
      artSrc: '/assets/drawable/art_edu_book_chinese.webp',
      accentColor: '#4CAF17',
      softBg: '#EAF7DF',
    },
    {
      title: 'Penjelajah HSK 2',
      subtitle: 'Tuntaskan 1 bab HSK 2',
      unlocked: hsk2Completed >= 1,
      progressText: hsk2Completed >= 1 ? 'Tercapai' : `${hsk2Completed}/1 bab`,
      artSrc: '/assets/drawable/art_edu_notebook.webp',
      accentColor: '#0369A1',
      softBg: '#E0F2FE',
    },
    {
      title: 'Pejuang HSK 3',
      subtitle: 'Tuntaskan 1 bab HSK 3',
      unlocked: hsk3Completed >= 1,
      progressText: hsk3Completed >= 1 ? 'Tercapai' : `${hsk3Completed}/1 bab`,
      artSrc: '/assets/drawable/art_eval_trophy.webp',
      accentColor: '#F59E0B',
      softBg: '#FEF3C7',
    },
    {
      title: 'Master HSK 4',
      subtitle: 'Tuntaskan 1 bab HSK 4',
      unlocked: hsk4Completed >= 1,
      progressText: hsk4Completed >= 1 ? 'Tercapai' : `${hsk4Completed}/1 bab`,
      artSrc: '/assets/drawable/art_trophy_celebration.webp',
      accentColor: '#7E22CE',
      softBg: '#F3E8FF',
    },
    {
      title: 'Streak 7 Hari',
      subtitle: 'Belajar 7 hari beruntun',
      unlocked: streakDays >= 7,
      progressText: streakDays >= 7 ? 'Tercapai' : `${streakDays}/7 hari`,
      icon: Flame,
      accentColor: '#C2410C',
      softBg: '#FFEDD5',
    },
    {
      title: 'Kolektor 100 Kata',
      subtitle: 'Kuasai 100 kosakata',
      unlocked: masteredWordsCount >= 100,
      progressText: masteredWordsCount >= 100 ? 'Tercapai' : `${masteredWordsCount}/100 kata`,
      icon: Award,
      accentColor: '#1B3E13',
      softBg: '#EAF7DF',
    },
  ];

  const goalIntensity =
    DAILY_GOALS.find((g) => g.minutes === prefs.dailyGoalMinutes)?.label || 'Santai';

  return (
    <div className="relative space-y-4">
      {/* BotanicalSkyBackdrop subtle top glow */}
      <div
        className="pointer-events-none fixed inset-x-0 top-0 h-[300px] -z-10"
        style={{
          background:
            'linear-gradient(180deg, rgba(186,230,253,0.45) 0%, rgba(224,242,254,0.35) 55%, rgba(248,251,245,0) 100%)',
        }}
      />

      {/* 1. Top Page Title */}
      <div className="flex items-center justify-between gap-3">
        <div>
          <h1 className="text-[24px] font-extrabold text-[#0C4A6E] leading-tight">
            Profil Saya
          </h1>
          <p className="text-[13px] text-[#5D6E5B]">
            Pantau progres & preferensi belajar Mandarinmu
          </p>
        </div>
        <button
          type="button"
          onClick={() => {
            setDraftName(prefs.userName);
            setDraftAvatar(prefs.avatarIndex);
            setShowEditModal(true);
          }}
          className="inline-flex items-center gap-1.5 px-3 py-2 rounded-[14px] bg-white border border-[#CCE7F5] shadow-sm text-[13px] font-bold text-[#0C4A6E] hover:bg-[#F0F9FF] active:scale-95 transition-all"
        >
          <Edit3 className="w-4 h-4" />
          Ubah
        </button>
      </div>

      {/* 2. Hero Profile Card */}
      <div className="rounded-[24px] bg-[#11280B] pb-[5px] shadow-[0_6px_18px_rgba(12,74,110,0.22)]">
        <div
          className="rounded-[24px] px-5 py-4 flex items-center gap-4"
          style={{
            background: 'linear-gradient(90deg, #0A3854 0%, #0C4A6E 50%, #0284C7 100%)',
          }}
        >
          <button
            type="button"
            onClick={() => {
              setDraftName(prefs.userName);
              setDraftAvatar(prefs.avatarIndex);
              setShowEditModal(true);
            }}
            className="w-[72px] h-[72px] shrink-0 rounded-full bg-[#E0F2FE] border-2 border-[#D9F3A8] p-1 overflow-hidden shadow-md"
          >
            <img
              src={PROFILE_AVATARS[prefs.avatarIndex].src}
              alt={prefs.userName}
              className="w-full h-full object-contain"
            />
          </button>

          <div className="flex-1 min-w-0">
            <h2 className="text-[20px] font-extrabold text-white truncate">
              {prefs.userName}
            </h2>
            <div className="flex flex-wrap items-center gap-1.5 mt-1.5">
              <span className="px-2.5 py-0.5 rounded-full bg-white/15 border border-white/25 text-[11.5px] font-bold text-[#D9F3A8]">
                {currentLevelLabel}
              </span>
              <span className="px-2.5 py-0.5 rounded-full bg-white/15 border border-white/25 text-[11.5px] font-bold text-white">
                Target {prefs.dailyGoalMinutes} mnt/hari
              </span>
            </div>
          </div>
        </div>
      </div>

      {/* 3. Daily Stats Grid (3 Metric Cards) */}
      <div className="grid grid-cols-3 gap-2.5">
        <div className="rounded-[20px] bg-white border border-[#CCE7F5] p-3.5 shadow-sm flex flex-col items-center text-center">
          <div className="w-10 h-10 rounded-[14px] bg-[#FFEDD5] text-[#C2410C] flex items-center justify-center">
            <Flame className="w-5 h-5" />
          </div>
          <p className="text-[16px] font-extrabold text-[#142812] mt-2 leading-tight">
            {streakDays} Hari
          </p>
          <p className="text-[11.5px] font-semibold text-[#5D6E5B] mt-0.5">Streak</p>
        </div>

        <div className="rounded-[20px] bg-white border border-[#CCE7F5] p-3.5 shadow-sm flex flex-col items-center text-center">
          <div className="w-10 h-10 rounded-[14px] bg-[#EAF7DF] text-[#4CAF17] flex items-center justify-center">
            <Zap className="w-5 h-5" />
          </div>
          <p className="text-[16px] font-extrabold text-[#142812] mt-2 leading-tight">
            {totalXp} XP
          </p>
          <p className="text-[11.5px] font-semibold text-[#5D6E5B] mt-0.5">Total XP</p>
        </div>

        <div className="rounded-[20px] bg-white border border-[#CCE7F5] p-3.5 shadow-sm flex flex-col items-center text-center">
          <div className="w-10 h-10 rounded-[14px] bg-[#E0F2FE] text-[#0369A1] flex items-center justify-center">
            <BookOpen className="w-5 h-5" />
          </div>
          <p className="text-[16px] font-extrabold text-[#142812] mt-2 leading-tight">
            {masteredWordsCount}
          </p>
          <p className="text-[11.5px] font-semibold text-[#5D6E5B] mt-0.5">Kosakata</p>
        </div>
      </div>

      {/* 4. Progres Kurikulum HSK */}
      <section className="rounded-[22px] bg-white border border-[#CCE7F5] p-4 shadow-sm space-y-3.5">
        <div className="flex items-center gap-2.5">
          <div className="w-9 h-9 rounded-[12px] bg-[#E0F2FE] text-[#0C4A6E] flex items-center justify-center">
            <GraduationCap className="w-5 h-5" />
          </div>
          <div>
            <h3 className="text-[16px] font-extrabold text-[#142812] leading-tight">
              Progres Kurikulum HSK
            </h3>
            <p className="text-[12px] text-[#5D6E5B]">Data langsung dari jalur belajarmu</p>
          </div>
        </div>

        <div className="space-y-3.5">
          {levelProgressList.map((info) => {
            const pct = Math.min(100, Math.round((info.completedUnits / info.totalUnits) * 100));
            return (
              <div key={info.level} className="space-y-1.5">
                <div className="flex items-center justify-between text-[13px]">
                  <div className="flex items-center gap-2">
                    <span
                      className="px-2 py-0.5 rounded-[8px] text-[11px] font-extrabold"
                      style={{ backgroundColor: info.softBgColor, color: info.accentColor }}
                    >
                      {info.title}
                    </span>
                    <span className="text-[12px] text-[#5D6E5B]">
                      {info.officialWords} kosakata
                    </span>
                  </div>
                  <span className="font-extrabold text-[#142812]">
                    {info.completedUnits}/{info.totalUnits} bab
                  </span>
                </div>
                <div className="h-2 w-full rounded-full bg-[#F1F6EE] overflow-hidden">
                  <div
                    className="h-full rounded-full transition-all duration-500"
                    style={{ width: `${pct}%`, backgroundColor: info.accentColor }}
                  />
                </div>
              </div>
            );
          })}

          <div className="border-t border-[#CCE7F5] pt-3">
            <div className="rounded-[14px] bg-[#F1F6EE] border border-[#CCE7F5] px-3 py-2.5 flex items-center justify-between gap-2.5">
              <div className="flex items-center gap-2.5 min-w-0">
                <div className="w-[34px] h-[34px] shrink-0 rounded-[10px] bg-white flex items-center justify-center text-[#0C4A6E]">
                  <Rocket className="w-[18px] h-[18px]" />
                </div>
                <div className="min-w-0">
                  <p className="text-[14px] font-bold text-[#142812] truncate">
                    New HSK 5 & HSK 6
                  </p>
                  <p className="text-[12px] text-[#5D6E5B] truncate">
                    170 Bab · 3.400 kosakata tingkat lanjut
                  </p>
                </div>
              </div>
              <span className="shrink-0 px-2 py-1 rounded-[10px] bg-[#EAF7DF] border border-[#BFE4A4] text-[11px] font-bold text-[#0C4A6E]">
                Segera Hadir
              </span>
            </div>
          </div>
        </div>
      </section>

      {/* 5. Target Harian & Preferensi */}
      <section className="rounded-[22px] bg-white border border-[#CCE7F5] p-4 shadow-sm space-y-4">
        <div className="flex items-center gap-2.5">
          <div className="w-9 h-9 rounded-[12px] bg-[#E0F2FE] text-[#0C4A6E] flex items-center justify-center">
            <SlidersHorizontal className="w-5 h-5" />
          </div>
          <div>
            <h3 className="text-[16px] font-extrabold text-[#142812] leading-tight">
              Target Harian & Preferensi
            </h3>
            <p className="text-[12px] text-[#5D6E5B]">Tersimpan otomatis di perangkatmu</p>
          </div>
        </div>

        {/* Daily Goal Selector */}
        <div className="space-y-2">
          <div className="flex items-center justify-between">
            <span className="text-[14px] font-bold text-[#142812]">Target Belajar Harian</span>
            <span className="text-[12px] font-extrabold text-[#4CAF17] bg-[#EAF7DF] px-2.5 py-0.5 rounded-full">
              {goalIntensity}
            </span>
          </div>
          <div className="grid grid-cols-4 gap-2">
            {DAILY_GOALS.map((g) => {
              const active = prefs.dailyGoalMinutes === g.minutes;
              return (
                <button
                  key={g.minutes}
                  type="button"
                  onClick={() => updatePrefs({ dailyGoalMinutes: g.minutes })}
                  className={`py-2 rounded-[14px] border text-center transition-all ${
                    active
                      ? 'bg-[#0C4A6E] text-white border-[#0C4A6E] shadow-sm'
                      : 'bg-[#F8FBF5] text-[#142812] border-[#CCE7F5] hover:border-[#7DD3FC]'
                  }`}
                >
                  <p className="text-[14px] font-extrabold">{g.minutes} mnt</p>
                  <p className={`text-[10.5px] ${active ? 'text-[#D9F3A8]' : 'text-[#5D6E5B]'}`}>
                    {g.label}
                  </p>
                </button>
              );
            })}
          </div>
        </div>

        {/* Preference Switches */}
        <div className="space-y-3 pt-2 border-t border-[#F1F6EE]">
          <div className="flex items-center justify-between gap-3">
            <div>
              <p className="text-[14px] font-bold text-[#142812]">Tampilkan Pinyin Otomatis</p>
              <p className="text-[12px] text-[#5D6E5B]">Bantu pelafalan di atas karakter Hanzi</p>
            </div>
            <button
              type="button"
              onClick={toggleAutoPinyin}
              className={`w-12 h-7 rounded-full transition-colors p-0.5 ${
                progress.showPinyinByDefault ? 'bg-[#4CAF17]' : 'bg-slate-300'
              }`}
              aria-label="Toggle Pinyin Otomatis"
            >
              <div
                className={`w-6 h-6 rounded-full bg-white shadow transition-transform ${
                  progress.showPinyinByDefault ? 'translate-x-5' : 'translate-x-0'
                }`}
              />
            </button>
          </div>

          <div className="flex items-center justify-between gap-3">
            <div className="flex items-center gap-2">
              <Volume2 className="w-4 h-4 text-[#0C4A6E]" />
              <div>
                <p className="text-[14px] font-bold text-[#142812]">Audio & Suara Mandarin</p>
                <p className="text-[12px] text-[#5D6E5B]">Putar pelafalan otomatis saat belajar</p>
              </div>
            </div>
            <button
              type="button"
              onClick={() => updatePrefs({ soundAudioEnabled: !prefs.soundAudioEnabled })}
              className={`w-12 h-7 rounded-full transition-colors p-0.5 ${
                prefs.soundAudioEnabled ? 'bg-[#4CAF17]' : 'bg-slate-300'
              }`}
              aria-label="Toggle Audio Mandarin"
            >
              <div
                className={`w-6 h-6 rounded-full bg-white shadow transition-transform ${
                  prefs.soundAudioEnabled ? 'translate-x-5' : 'translate-x-0'
                }`}
              />
            </button>
          </div>

          <div className="flex items-center justify-between gap-3">
            <div className="flex items-center gap-2">
              <Bell className="w-4 h-4 text-[#0C4A6E]" />
              <div>
                <p className="text-[14px] font-bold text-[#142812]">Pengingat Belajar Harian</p>
                <p className="text-[12px] text-[#5D6E5B]">Jaga streak belajar tetap menyala</p>
              </div>
            </div>
            <button
              type="button"
              onClick={() => updatePrefs({ dailyReminderEnabled: !prefs.dailyReminderEnabled })}
              className={`w-12 h-7 rounded-full transition-colors p-0.5 ${
                prefs.dailyReminderEnabled ? 'bg-[#4CAF17]' : 'bg-slate-300'
              }`}
              aria-label="Toggle Pengingat Harian"
            >
              <div
                className={`w-6 h-6 rounded-full bg-white shadow transition-transform ${
                  prefs.dailyReminderEnabled ? 'translate-x-5' : 'translate-x-0'
                }`}
              />
            </button>
          </div>
        </div>
      </section>

      {/* 6. Lencana Pencapaian */}
      <section className="rounded-[22px] bg-white border border-[#CCE7F5] p-4 shadow-sm space-y-3.5">
        <div className="flex items-center gap-2.5">
          <div className="w-9 h-9 rounded-[12px] bg-[#FEF3C7] text-[#F59E0B] flex items-center justify-center">
            <Award className="w-5 h-5" />
          </div>
          <div>
            <h3 className="text-[16px] font-extrabold text-[#142812] leading-tight">
              Lencana Pencapaian
            </h3>
            <p className="text-[12px] text-[#5D6E5B]">
              {achievements.filter((a) => a.unlocked).length} dari {achievements.length} lencana terbuka
            </p>
          </div>
        </div>

        <div className="grid grid-cols-2 sm:grid-cols-3 gap-2.5">
          {achievements.map((ach) => {
            const IconComp = ach.icon;
            return (
              <div
                key={ach.title}
                className={`rounded-[16px] p-3 border text-center transition-all ${
                  ach.unlocked
                    ? 'bg-white border-[#BFE4A4]'
                    : 'bg-[#F8FBF5] border-[#CCE7F5] opacity-75'
                }`}
              >
                <div
                  className="w-12 h-12 mx-auto rounded-[14px] flex items-center justify-center p-1.5"
                  style={{ backgroundColor: ach.softBg }}
                >
                  {ach.artSrc ? (
                    <img
                      src={ach.artSrc}
                      alt={ach.title}
                      className="w-full h-full object-contain"
                    />
                  ) : IconComp ? (
                    <IconComp className="w-6 h-6" style={{ color: ach.accentColor }} />
                  ) : null}
                </div>
                <p className="text-[13px] font-extrabold text-[#142812] mt-2 leading-tight">
                  {ach.title}
                </p>
                <p className="text-[11px] text-[#5D6E5B] mt-0.5 leading-tight">{ach.subtitle}</p>
                <span
                  className="inline-block mt-2 px-2 py-0.5 rounded-full text-[10.5px] font-bold"
                  style={{ backgroundColor: ach.softBg, color: ach.accentColor }}
                >
                  {ach.progressText}
                </span>
              </div>
            );
          })}
        </div>
      </section>

      {/* Edit Profile Modal */}
      {showEditModal && (
        <div className="fixed inset-0 z-50 bg-black/40 backdrop-blur-xs flex items-center justify-center p-4">
          <div className="w-full max-w-md rounded-[24px] bg-white border border-[#CCE7F5] p-5 shadow-xl space-y-4">
            <div className="flex items-center justify-between">
              <h3 className="text-[18px] font-extrabold text-[#0C4A6E]">Ubah Profil</h3>
              <button
                type="button"
                onClick={() => setShowEditModal(false)}
                className="p-1.5 rounded-full bg-[#F1F6EE] text-[#5D6E5B]"
              >
                <X className="w-4 h-4" />
              </button>
            </div>

            <div className="space-y-1.5">
              <label className="text-[12.5px] font-bold text-[#142812]">Nama Pelajar</label>
              <input
                type="text"
                value={draftName}
                onChange={(e) => setDraftName(e.target.value)}
                className="w-full rounded-[14px] border border-[#CCE7F5] px-3.5 py-2.5 text-[14px] font-semibold text-[#142812] focus:outline-none focus:border-[#0284C7]"
                placeholder="Pelajar HaloHanzi"
              />
            </div>

            <div className="space-y-2">
              <label className="text-[12.5px] font-bold text-[#142812]">Pilih Avatar</label>
              <div className="grid grid-cols-5 gap-2">
                {PROFILE_AVATARS.map((av, idx) => (
                  <button
                    key={av.label}
                    type="button"
                    onClick={() => setDraftAvatar(idx)}
                    className={`flex flex-col items-center p-1.5 rounded-[14px] border transition-all ${
                      draftAvatar === idx
                        ? 'bg-[#E0F2FE] border-[#0284C7]'
                        : 'bg-[#F8FBF5] border-[#CCE7F5]'
                    }`}
                  >
                    <img src={av.src} alt={av.label} className="w-10 h-10 object-contain" />
                    <span className="text-[10px] font-bold text-[#142812] mt-1 truncate w-full text-center">
                      {av.label}
                    </span>
                  </button>
                ))}
              </div>
            </div>

            <div className="flex justify-end gap-2 pt-2">
              <button
                type="button"
                onClick={() => setShowEditModal(false)}
                className="px-4 py-2 rounded-full bg-[#F1F6EE] text-[13px] font-bold text-[#5D6E5B]"
              >
                Batal
              </button>
              <button
                type="button"
                onClick={() => {
                  updatePrefs({
                    userName: draftName.trim() || 'Pelajar HaloHanzi',
                    avatarIndex: draftAvatar,
                  });
                  setShowEditModal(false);
                }}
                className="px-5 py-2 rounded-full bg-[#4CAF17] text-white text-[13px] font-extrabold shadow-sm"
              >
                Simpan
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
};
