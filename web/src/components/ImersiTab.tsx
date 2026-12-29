import React, { useState } from 'react';
import { ArrowLeft, Headphones, MessageCircle, Volume2 } from 'lucide-react';
import { storyAudioPlayer } from '../lib/storyAudioPlayer';
import { addXp } from '../lib/progressStore';

interface DialogueLine {
  speaker: 'A' | 'B';
  role: string;
  hanzi: string;
  pinyin: string;
  translation: string;
}

interface ImmersionScenario {
  id: string;
  title: string;
  level: string;
  emoji: string;
  description: string;
  lines: DialogueLine[];
}

const SCENARIOS: ImmersionScenario[] = [
  {
    id: 'cafe_order',
    title: 'Memesan Kopi & Teh Susu',
    level: 'HSK 1–2',
    emoji: '🧋',
    description: 'Berlatih memesan minuman favorit, memilih level gula, dan membayar dengan QR.',
    lines: [
      {
        speaker: 'A',
        role: 'Barista',
        hanzi: '你好！请问你要点什么？',
        pinyin: 'Nǐ hǎo! Qǐngwèn nǐ yào diǎn shénme?',
        translation: 'Halo! Permisi, Anda mau pesan apa?',
      },
      {
        speaker: 'B',
        role: 'Kamu',
        hanzi: '我要一杯珍珠奶茶，少糖，去冰。',
        pinyin: 'Wǒ yào yī bēi zhēnzhū nǎichá, shǎo táng, qù bīng.',
        translation: 'Saya mau segelas bubble milk tea, sedikit gula, tanpa es.',
      },
      {
        speaker: 'A',
        role: 'Barista',
        hanzi: '好的，一共十八块。请扫这里付款。',
        pinyin: 'Hǎo de, yīgòng shíbā kuài. Qǐng sǎo zhèlǐ fùkuǎn.',
        translation: 'Baik, total 18 yuan. Silakan pindai di sini untuk membayar.',
      },
    ],
  },
  {
    id: 'taxi_airport',
    title: 'Naik Taksi ke Bandara',
    level: 'HSK 2–3',
    emoji: '🚕',
    description: 'Percakapan praktis memberi tahu tujuan, menanyakan estimasi waktu, dan mengucapkan terima kasih.',
    lines: [
      {
        speaker: 'A',
        role: 'Sopir',
        hanzi: '您好，请问去哪里？',
        pinyin: 'Nín hǎo, qǐngwèn qù nǎlǐ?',
        translation: 'Halo, permisi mau pergi ke mana?',
      },
      {
        speaker: 'B',
        role: 'Kamu',
        hanzi: '师傅，我去首都国际机场。大概需要多长时间？',
        pinyin: 'Shīfu, wǒ qù Shǒudū Guójì Jīchǎng. Dàgài xūyào duō cháng shíjiān?',
        translation: 'Pak, saya ke Bandara Internasional Ibu Kota. Kira-kira butuh berapa lama?',
      },
      {
        speaker: 'A',
        role: 'Sopir',
        hanzi: '现在不堵车，大概四十分钟就到了。',
        pinyin: 'Xiànzài bù dǔchē, dàgài sìshí fēnzhōng jiù dào le.',
        translation: 'Sekarang tidak macet, kira-kira 40 menit sudah sampai.',
      },
    ],
  },
  {
    id: 'hotel_checkin',
    title: 'Check-In di Hotel',
    level: 'HSK 3',
    emoji: '🏨',
    description: 'Konfirmasi reservasi kamar, menyerahkan paspor, dan menanyakan jam sarapan.',
    lines: [
      {
        speaker: 'A',
        role: 'Resepsionis',
        hanzi: '欢迎光临！请问您预订房间了吗？',
        pinyin: 'Huānyíng guānglín! Qǐngwèn nín yùdìng fángjiān le ma?',
        translation: 'Selamat datang! Apakah Anda sudah memesan kamar?',
      },
      {
        speaker: 'B',
        role: 'Kamu',
        hanzi: '预订了，这是我的护照。请问早餐几点开始？',
        pinyin: 'Yùdìng le, zhè shì wǒ de hùzhào. Qǐngwèn zǎocān jǐ diǎn kāishǐ?',
        translation: 'Sudah, ini paspor saya. Permisi, sarapan mulai jam berapa?',
      },
      {
        speaker: 'A',
        role: 'Resepsionis',
        hanzi: '早餐从早上七点到十点，在二楼餐厅。',
        pinyin: 'Zǎocān cóng zǎoshang qī diǎn dào shí diǎn, zài èr lóu cāntīng.',
        translation: 'Sarapan dari jam 7 sampai jam 10 pagi di restoran lantai dua.',
      },
    ],
  },
];

export const ImersiTab: React.FC = () => {
  const [active, setActive] = useState<ImmersionScenario | null>(null);
  const [showPinyin, setShowPinyin] = useState(true);

  if (active) {
    return (
      <div className="max-w-2xl mx-auto space-y-5">
        <div className="flex items-center justify-between gap-3">
          <button
            type="button"
            onClick={() => {
              storyAudioPlayer.stop();
              setActive(null);
            }}
            className="inline-flex items-center gap-2 px-3.5 py-2 rounded-2xl bg-white border border-slate-200 text-sm font-semibold text-slate-700 hover:bg-slate-50"
          >
            <ArrowLeft className="w-4 h-4" /> Kembali
          </button>
          <button
            type="button"
            onClick={() => setShowPinyin((v) => !v)}
            className={`px-3 py-1.5 rounded-xl text-xs font-bold border ${
              showPinyin ? 'bg-slate-900 text-white border-slate-900' : 'bg-white text-slate-600 border-slate-200'
            }`}
          >
            Pinyin: {showPinyin ? 'ON' : 'OFF'}
          </button>
        </div>

        <div className="bg-white rounded-3xl border border-slate-200/80 p-6 shadow-sm">
          <div className="flex items-center gap-3">
            <span className="text-4xl">{active.emoji}</span>
            <div>
              <span className="text-xs font-bold text-brand-600">{active.level}</span>
              <h2 className="text-xl font-extrabold text-slate-900">{active.title}</h2>
            </div>
          </div>
          <p className="text-sm text-slate-500 mt-2">{active.description}</p>
        </div>

        <div className="space-y-3">
          {active.lines.map((line, i) => {
            const isUser = line.speaker === 'B';
            return (
              <div
                key={i}
                className={`rounded-3xl p-4 sm:p-5 border ${
                  isUser
                    ? 'bg-brand-50/60 border-brand-200/80 ml-4 sm:ml-10'
                    : 'bg-white border-slate-200/80 mr-4 sm:mr-10'
                }`}
              >
                <div className="flex items-start justify-between gap-3">
                  <div>
                    <span className="text-[11px] font-bold uppercase tracking-wider text-slate-400">
                      {line.role}
                    </span>
                    <p className="font-hanzi text-lg sm:text-xl font-bold text-slate-900 mt-1">
                      {line.hanzi}
                    </p>
                    {showPinyin && <p className="text-xs text-brand-600 font-medium mt-1">{line.pinyin}</p>}
                    <p className="text-sm text-slate-600 mt-1.5">{line.translation}</p>
                  </div>
                  <button
                    type="button"
                    onClick={() => {
                      storyAudioPlayer.speakText(line.hanzi);
                      addXp(2);
                    }}
                    className="w-10 h-10 rounded-2xl shrink-0 bg-white border border-slate-200 text-brand-600 hover:bg-brand-50 flex items-center justify-center"
                    aria-label="Putar dialog"
                  >
                    <Volume2 className="w-4 h-4" />
                  </button>
                </div>
              </div>
            );
          })}
        </div>
      </div>
    );
  }

  return (
    <div className="space-y-6">
      <header>
        <span className="inline-flex items-center gap-1.5 text-xs font-bold uppercase tracking-wider text-brand-600 bg-brand-50 px-3 py-1 rounded-full">
          <Headphones className="w-3.5 h-3.5" /> Zona Imersi
        </span>
        <h2 className="text-2xl sm:text-3xl font-extrabold text-slate-900 mt-2">
          Skenario Percakapan Sehari-hari
        </h2>
        <p className="text-sm text-slate-500 mt-1">
          Latih pendengaran dan pelafalan Mandarin dalam situasi nyata dengan audio TTS zh-CN.
        </p>
      </header>

      <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-4">
        {SCENARIOS.map((sc) => (
          <button
            key={sc.id}
            type="button"
            onClick={() => setActive(sc)}
            className="text-left bg-white rounded-3xl border border-slate-200/80 p-6 shadow-sm hover:shadow-md hover:border-brand-200 transition-all flex flex-col"
          >
            <div className="flex items-center justify-between">
              <span className="text-4xl">{sc.emoji}</span>
              <span className="px-2.5 py-0.5 rounded-full bg-brand-50 text-brand-600 text-xs font-bold">
                {sc.level}
              </span>
            </div>
            <h3 className="font-extrabold text-lg text-slate-900 mt-4">{sc.title}</h3>
            <p className="text-xs text-slate-500 mt-1.5 flex-1">{sc.description}</p>
            <div className="mt-4 inline-flex items-center gap-1.5 text-xs font-bold text-brand-600">
              <MessageCircle className="w-3.5 h-3.5" /> {sc.lines.length} dialog interaktif
            </div>
          </button>
        ))}
      </div>
    </div>
  );
};
