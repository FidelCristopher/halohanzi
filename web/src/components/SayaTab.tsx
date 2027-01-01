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
    progress.completedStoryIds.length * 12,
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
      accentColor: '#25B5BD',
      softBgColor: '#E0F7F8',
    },
    {
      level: 2,
      title: 'New HSK 2',
      completedUnits: hsk2Completed,
      totalUnits: 14,
      officialWords: 200,
      accentColor: '#FF7A1A',
      softBgColor: '#FFEBD6',
    },
    {
      level: 3,
      title: 'New HSK 3',
      completedUnits: hsk3Completed,
      totalUnits: 25,
      officialWords: 500,
      accentColor: '#F25444',
      softBgColor: '#FFE4E6',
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
      accentColor: '#0E7C86',
      softBg: '#E0F7F8',
    },
    {
      title: 'Penjelajah HSK 2',
      subtitle: 'Tuntaskan 1 bab HSK 2',
      unlocked: hsk2Completed >= 1,
      progressText: hsk2Completed >= 1 ? 'Tercapai' : `${hsk2Completed}/1 bab`,
      artSrc: '/assets/drawable/art_edu_notebook.webp',
      accentColor: '#E06008',
      softBg: '#FFEBD6',
    },
    {
      title: 'Pejuang HSK 3',
      subtitle: 'Tuntaskan 1 bab HSK 3',
      unlocked: hsk3Completed >= 1,
      progressText: hsk3Completed >= 1 ? 'Tercapai' : `${hsk3Completed}/1 bab`,
      artSrc: '/assets/drawable/art_eval_trophy.webp',
      accentColor: '#B45309',
      softBg: '#FFEFB5',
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
      accentColor: '#E06008',
      softBg: '#FFEBD6',
    },
    {
      title: 'Kolektor 100 Kata',
      subtitle: 'Kuasai 100 kosakata',
      unlocked: masteredWordsCount >= 100,
      progressText: masteredWordsCount >= 100 ? 'Tercapai' : `${masteredWordsCount}/100 kata`,
      icon: Award,
      accentColor: '#0E7C86',
      softBg: '#E0F7F8',
    },
  ];

  const goalIntensity =
    DAILY_GOALS.find((g) => g.minutes === prefs.dailyGoalMinutes)?.label || 'Santai';

  return (
    <div className="relative space-y-5 pb-10">
      {/* 1. Top Page Title */}
      <div className="flex items-center justify-between gap-3">
        <div>
          <h1 className="text-[26px] font-extrabold text-[#2E140B] leading-tight">
            Profil Saya
          </h1>
          <p className="text-[13px] font-medium text-[#7A6E67] mt-0.5">
            Pantau progres &amp; preferensi belajar Mandarinmu
          </p>
        </div>
        <button
          type="button"
          onClick={() => {
            setDraftName(prefs.userName);
            setDraftAvatar(prefs.avatarIndex);
            setShowEditModal(true);
          }}
          className="inline-flex items-center gap-1.5 px-3.5 py-2 rounded-[14px] bg-white border border-[#F0E4D7] shadow-sm text-[13px] font-extrabold text-[#2E140B] hover:bg-[#FFF5EA] active:scale-95 transition-all"
        >
          <Edit3 className="w-4 h-4 text-[#FF7A1A]" />
          Ubah
        </button>
      </div>

      {/* 2. Hero Profile Card — Warm HaloHanzi Orange Gradient + 3D Rim */}
      <div className="rounded-[24px] bg-[#C24D00] pb-[5px] shadow-[0_8px_20px_rgba(255,122,26,0.22)]">
        <div
          className="rounded-[24px] px-5 py-5 flex items-center gap-4"
          style={{
            background: 'linear-gradient(100deg, #E06008 0%, #FF7A1A 55%, #FF984A 100%)',
          }}
        >
          <button
            type="button"
            onClick={() => {
              setDraftName(prefs.userName);
              setDraftAvatar(prefs.avatarIndex);
              setShowEditModal(true);
            }}
            className="w-[72px] h-[72px] shrink-0 rounded-full bg-[#FFF5EA] border-2 border-[#FFEFB5] p-1 overflow-hidden shadow-md"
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
              <span className="px-2.5 py-0.5 rounded-full bg-[#FFEFB5] text-[11.5px] font-extrabold text-[#2E140B]">
                {currentLevelLabel}
              </span>
              <span className="px-2.5 py-0.5 rounded-full bg-white/20 border border-white/30 text-[11.5px] font-bold text-white">
                Target {prefs.dailyGoalMinutes} mnt/hari
              </span>
            </div>
          </div>
        </div>
      </div>

      {/* 3. Daily Stats Grid (3 Metric Cards) */}
      <div className="grid grid-cols-3 gap-3">
        <div className="rounded-[20px] bg-white border border-[#F0E4D7] p-3.5 shadow-sm flex flex-col items-center text-center">
          <div className="w-10 h-10 rounded-[14px] bg-[#FFEBD6] text-[#FF7A1A] flex items-center justify-center">
            <Flame className="w-5 h-5" />
          </div>
          <p className="text-[16px] font-extrabold text-[#2E140B] mt-2 leading-tight">
            {streakDays} Hari
          </p>
          <p className="text-[11.5px] font-semibold text-[#7A6E67] mt-0.5">Streak</p>
        </div>

        <div className="rounded-[20px] bg-white border border-[#F0E4D7] p-3.5 shadow-sm flex flex-col items-center text-center">
          <div className="w-10 h-10 rounded-[14px] bg-[#FFEFB5] text-[#D97706] flex items-center justify-center">
            <Zap className="w-5 h-5" />
          </div>
          <p className="text-[16px] font-extrabold text-[#2E140B] mt-2 leading-tight">
            {totalXp} XP
          </p>
          <p className="text-[11.5px] font-semibold text-[#7A6E67] mt-0.5">Total XP</p>
        </div>

        <div className="rounded-[20px] bg-white border border-[#F0E4D7] p-3.5 shadow-sm flex flex-col items-center text-center">
          <div className="w-10 h-10 rounded-[14px] bg-[#E0F7F8] text-[#25B5BD] flex items-center justify-center">
            <BookOpen className="w-5 h-5" />
          </div>
          <p className="text-[16px] font-extrabold text-[#2E140B] mt-2 leading-tight">
            {masteredWordsCount}
          </p>
          <p className="text-[11.5px] font-semibold text-[#7A6E67] mt-0.5">Kosakata</p>
        </div>
      </div>

      {/* 4. Progres Kurikulum HSK */}
      <section className="rounded-[22px] bg-white border border-[#F0E4D7] p-5 shadow-sm space-y-4">
        <div className="flex items-center gap-2.5">
          <div className="w-9 h-9 rounded-[12px] bg-[#FFEBD6] text-[#FF7A1A] flex items-center justify-center">
            <GraduationCap className="w-5 h-5" />
          </div>
          <div>
            <h3 className="text-[16px] font-extrabold text-[#2E140B] leading-tight">
              Progres Kurikulum HSK
            </h3>
            <p className="text-[12px] text-[#7A6E67]">Data langsung dari jalur belajarmu</p>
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
                      className="px-2.5 py-0.5 rounded-[8px] text-[11px] font-extrabold"
                      style={{ backgroundColor: info.softBgColor, color: info.accentColor }}
                    >
                      {info.title}
                    </span>
                    <span className="text-[12px] text-[#7A6E67]">
                      {info.officialWords} kosakata
                    </span>
                  </div>
                  <span className="font-extrabold text-[#2E140B]">
                    {info.completedUnits}/{info.totalUnits} bab
                  </span>
                </div>
                <div className="h-2.5 w-full rounded-full bg-[#FFF5EA] overflow-hidden">
                  <div
                    className="h-full rounded-full transition-all duration-500"
                    style={{ width: `${pct}%`, backgroundColor: info.accentColor }}
                  />
                </div>
              </div>
            );
          })}

          <div className="border-t border-[#F0E4D7] pt-3">
            <div className="rounded-[14px] bg-[#FFF5EA] border border-[#F0E4D7] px-3.5 py-2.5 flex items-center justify-between gap-2.5">
              <div className="flex items-center gap-2.5 min-w-0">
                <div className="w-[34px] h-[34px] shrink-0 rounded-[10px] bg-white border border-[#F0E4D7] flex items-center justify-center text-[#FF7A1A]">
                  <Rocket className="w-[18px] h-[18px]" />
                </div>
                <div className="min-w-0">
                  <p className="text-[14px] font-extrabold text-[#2E140B] truncate">
                    New HSK 5 &amp; HSK 6
                  </p>
                  <p className="text-[12px] text-[#7A6E67] truncate">
                    170 Bab · 3.400 kosakata tingkat lanjut
                  </p>
                </div>
              </div>
              <span className="shrink-0 px-2.5 py-1 rounded-[10px] bg-[#FFEFB5] border border-[#FFD88A] text-[11px] font-extrabold text-[#2E140B]">
                Tersedia
              </span>
            </div>
          </div>
        </div>
      </section>

      {/* 5. Target Harian & Preferensi */}
      <section className="rounded-[22px] bg-white border border-[#F0E4D7] p-5 shadow-sm space-y-4">
        <div className="flex items-center gap-2.5">
          <div className="w-9 h-9 rounded-[12px] bg-[#E0F7F8] text-[#25B5BD] flex items-center justify-center">
            <SlidersHorizontal className="w-5 h-5" />
          </div>
          <div>
            <h3 className="text-[16px] font-extrabold text-[#2E140B] leading-tight">
              Target Harian &amp; Preferensi
            </h3>
            <p className="text-[12px] text-[#7A6E67]">Tersimpan otomatis di perangkatmu</p>
          </div>
        </div>

        {/* Daily Goal Selector */}
        <div className="space-y-2.5">
          <div className="flex items-center justify-between">
            <span className="text-[14px] font-extrabold text-[#2E140B]">Target Belajar Harian</span>
            <span className="text-[12px] font-extrabold text-[#E06008] bg-[#FFEBD6] px-2.5 py-0.5 rounded-full">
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
                  className={`py-2.5 rounded-[14px] border text-center transition-all ${
                    active
                      ? 'bg-[#FF7A1A] text-white border-[#FF7A1A] shadow-sm'
                      : 'bg-[#FFF5EA]/60 text-[#2E140B] border-[#F0E4D7] hover:border-[#FF7A1A]/50'
                  }`}
                >
                  <p className="text-[14px] font-extrabold">{g.minutes} mnt</p>
                  <p className={`text-[10.5px] font-semibold ${active ? 'text-[#FFEFB5]' : 'text-[#7A6E67]'}`}>
                    {g.label}
                  </p>
                </button>
              );
            })}
          </div>
        </div>

        {/* Preference Switches */}
        <div className="space-y-3.5 pt-2.5 border-t border-[#F0E4D7]">
          <div className="flex items-center justify-between gap-3">
            <div>
              <p className="text-[14px] font-extrabold text-[#2E140B]">Tampilkan Pinyin Otomatis</p>
              <p className="text-[12px] text-[#7A6E67]">Bantu pelafalan di atas karakter Hanzi</p>
            </div>
            <button
              type="button"
              onClick={toggleAutoPinyin}
              className={`w-12 h-7 rounded-full transition-colors p-0.5 ${
                progress.showPinyinByDefault ? 'bg-[#25B5BD]' : 'bg-[#E5DCD3]'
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
            <div className="flex items-center gap-2.5">
              <Volume2 className="w-4 h-4 text-[#25B5BD]" />
              <div>
                <p className="text-[14px] font-extrabold text-[#2E140B]">Audio &amp; Suara Mandarin</p>
                <p className="text-[12px] text-[#7A6E67]">Putar pelafalan otomatis saat belajar</p>
              </div>
            </div>
            <button
              type="button"
              onClick={() => updatePrefs({ soundAudioEnabled: !prefs.soundAudioEnabled })}
              className={`w-12 h-7 rounded-full transition-colors p-0.5 ${
                prefs.soundAudioEnabled ? 'bg-[#25B5BD]' : 'bg-[#E5DCD3]'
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
            <div className="flex items-center gap-2.5">
              <Bell className="w-4 h-4 text-[#FF7A1A]" />
              <div>
                <p className="text-[14px] font-extrabold text-[#2E140B]">Pengingat Belajar Harian</p>
                <p className="text-[12px] text-[#7A6E67]">Jaga streak belajar tetap menyala</p>
              </div>
            </div>
            <button
              type="button"
              onClick={() => updatePrefs({ dailyReminderEnabled: !prefs.dailyReminderEnabled })}
              className={`w-12 h-7 rounded-full transition-colors p-0.5 ${
                prefs.dailyReminderEnabled ? 'bg-[#25B5BD]' : 'bg-[#E5DCD3]'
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
      <section className="rounded-[22px] bg-white border border-[#F0E4D7] p-5 shadow-sm space-y-4">
        <div className="flex items-center gap-2.5">
          <div className="w-9 h-9 rounded-[12px] bg-[#FFEFB5] text-[#D97706] flex items-center justify-center">
            <Award className="w-5 h-5" />
          </div>
          <div>
            <h3 className="text-[16px] font-extrabold text-[#2E140B] leading-tight">
              Lencana Pencapaian
            </h3>
            <p className="text-[12px] text-[#7A6E67]">
              {achievements.filter((a) => a.unlocked).length} dari {achievements.length} lencana terbuka
            </p>
          </div>
        </div>

        <div className="grid grid-cols-2 sm:grid-cols-3 gap-3">
          {achievements.map((ach) => {
            const IconComp = ach.icon;
            return (
              <div
                key={ach.title}
                className={`rounded-[18px] p-3.5 border text-center transition-all ${
                  ach.unlocked
                    ? 'bg-white border-[#FF7A1A]/50 shadow-sm'
                    : 'bg-[#FFF5EA]/45 border-[#F0E4D7] opacity-80'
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
                <p className="text-[13px] font-extrabold text-[#2E140B] mt-2 leading-tight">
                  {ach.title}
                </p>
                <p className="text-[11px] text-[#7A6E67] mt-0.5 leading-tight">{ach.subtitle}</p>
                <span
                  className="inline-block mt-2 px-2.5 py-0.5 rounded-full text-[10.5px] font-extrabold"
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
        <div className="fixed inset-0 z-50 bg-[#2E140B]/45 backdrop-blur-sm flex items-center justify-center p-4">
          <div className="w-full max-w-md rounded-[24px] bg-white border border-[#F0E4D7] p-5 shadow-xl space-y-4">
            <div className="flex items-center justify-between">
              <h3 className="text-[18px] font-extrabold text-[#2E140B]">Ubah Profil</h3>
              <button
                type="button"
                onClick={() => setShowEditModal(false)}
                className="p-1.5 rounded-full bg-[#FFF5EA] text-[#7A6E67] hover:bg-[#FFEBD6]"
              >
                <X className="w-4 h-4" />
              </button>
            </div>

            <div className="space-y-1.5">
              <label className="text-[12.5px] font-extrabold text-[#2E140B]">Nama Pelajar</label>
              <input
                type="text"
                value={draftName}
                onChange={(e) => setDraftName(e.target.value)}
                className="w-full rounded-[14px] border border-[#F0E4D7] px-3.5 py-2.5 text-[14px] font-bold text-[#2E140B] focus:outline-none focus:border-[#FF7A1A] focus:ring-2 focus:ring-[#FF7A1A]/25"
                placeholder="Pelajar HaloHanzi"
              />
            </div>

            <div className="space-y-2">
              <label className="text-[12.5px] font-extrabold text-[#2E140B]">Pilih Avatar</label>
              <div className="grid grid-cols-5 gap-2">
                {PROFILE_AVATARS.map((av, idx) => (
                  <button
                    key={av.label}
                    type="button"
                    onClick={() => setDraftAvatar(idx)}
                    className={`flex flex-col items-center p-1.5 rounded-[14px] border transition-all ${
                      draftAvatar === idx
                        ? 'bg-[#FFEFB5] border-[#FF7A1A]'
                        : 'bg-[#FFF5EA]/60 border-[#F0E4D7]'
                    }`}
                  >
                    <img src={av.src} alt={av.label} className="w-10 h-10 object-contain" />
                    <span className="text-[10px] font-extrabold text-[#2E140B] mt-1 truncate w-full text-center">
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
                className="px-4 py-2 rounded-full bg-[#FFF5EA] border border-[#F0E4D7] text-[13px] font-bold text-[#7A6E67]"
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
                className="px-5 py-2 rounded-full bg-[#FF7A1A] hover:bg-[#E06008] text-white text-[13px] font-extrabold shadow-sm"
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
