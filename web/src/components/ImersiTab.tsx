import React, { useEffect, useMemo, useState } from 'react';
import {
  ArrowLeft,
  ArrowRight,
  CheckCircle2,
  Languages,
  RotateCcw,
  Sparkles,
  Volume2,
} from 'lucide-react';
import { storyAudioPlayer } from '../lib/storyAudioPlayer';
import { addXp } from '../lib/progressStore';

interface RoleplayChoice {
  id: string;
  hanzi: string;
  pinyin: string;
  translation: string;
  isCorrect: boolean;
  feedback: string;
}

interface ImmersionTurn {
  id: string;
  speakerName: string;
  speakerHanzi: string;
  speakerPinyin: string;
  speakerTranslation: string;
  learnerPrompt: string;
  choices: RoleplayChoice[];
}

interface ImmersionScenario {
  id: string;
  title: string;
  titleHanzi: string;
  titlePinyin: string;
  hskLevel: string;
  category: string;
  setting: string;
  xpReward: number;
  illustration: string;
  turns: ImmersionTurn[];
}

interface ChatEntry {
  id: string;
  isLearner: boolean;
  speakerLabel: string;
  hanzi: string;
  pinyin: string;
  translation: string;
}

const STORAGE_KEY_COMPLETED = 'halohanzi_imersi_completed_ids';
const STORAGE_KEY_XP = 'halohanzi_imersi_total_xp';
const HSK_FILTERS = ['Semua', 'HSK 1', 'HSK 2', 'HSK 3', 'HSK 4'];

export const ImersiTab: React.FC = () => {
  const [scenarios, setScenarios] = useState<ImmersionScenario[]>([]);
  const [loading, setLoading] = useState(true);
  const [selectedHskFilter, setSelectedHskFilter] = useState('Semua');
  const [activeScenarioId, setActiveScenarioId] = useState<string | null>(null);

  const [completedIds, setCompletedIds] = useState<string[]>(() => {
    try {
      const raw = localStorage.getItem(STORAGE_KEY_COMPLETED);
      return raw ? JSON.parse(raw) : [];
    } catch {
      return [];
    }
  });

  const [totalImersiXp, setTotalImersiXp] = useState<number>(() => {
    try {
      return Number(localStorage.getItem(STORAGE_KEY_XP) || '0');
    } catch {
      return 0;
    }
  });

  useEffect(() => {
    let mounted = true;
    fetch('/data/immersion_scenarios.json')
      .then((res) => res.json())
      .then((data: ImmersionScenario[]) => {
        if (mounted) {
          setScenarios(data);
          setLoading(false);
        }
      })
      .catch(() => {
        if (mounted) setLoading(false);
      });
    return () => {
      mounted = false;
    };
  }, []);

  const activeScenario = useMemo(
    () => scenarios.find((s) => s.id === activeScenarioId) ?? null,
    [scenarios, activeScenarioId]
  );

  const filteredScenarios = useMemo(() => {
    if (selectedHskFilter === 'Semua') return scenarios;
    return scenarios.filter(
      (s) => s.hskLevel.toLowerCase() === selectedHskFilter.toLowerCase()
    );
  }, [scenarios, selectedHskFilter]);

  const completedCount = useMemo(
    () => completedIds.filter((id) => scenarios.some((s) => s.id === id)).length,
    [completedIds, scenarios]
  );

  const progressFraction = scenarios.length > 0 ? completedCount / scenarios.length : 0;

  const markScenarioCompleted = (scenario: ImmersionScenario) => {
    if (!completedIds.includes(scenario.id)) {
      const nextIds = [...completedIds, scenario.id];
      const nextXp = totalImersiXp + scenario.xpReward;
      setCompletedIds(nextIds);
      setTotalImersiXp(nextXp);
      try {
        localStorage.setItem(STORAGE_KEY_COMPLETED, JSON.stringify(nextIds));
        localStorage.setItem(STORAGE_KEY_XP, String(nextXp));
      } catch {
        // ignore storage quota errors
      }
      addXp(scenario.xpReward);
    }
  };

  if (activeScenario) {
    return (
      <ImmersionRoleplayDetailView
        scenario={activeScenario}
        alreadyCompleted={completedIds.includes(activeScenario.id)}
        onCompleteScenario={() => markScenarioCompleted(activeScenario)}
        onBack={() => {
          storyAudioPlayer.stop();
          setActiveScenarioId(null);
        }}
      />
    );
  }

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

      {/* 1. Botanical Hero Banner (Exact 1-to-1 ImersiScreen.kt) */}
      <div className="rounded-[24px] bg-[#11280B] pb-[5px] shadow-[0_6px_18px_rgba(12,74,110,0.22)]">
        <div
          className="rounded-[24px] px-5 py-[18px]"
          style={{
            background: 'linear-gradient(90deg, #0A3854 0%, #0C4A6E 50%, #0284C7 100%)',
          }}
        >
          <div className="flex items-center justify-between gap-3">
            <div className="flex-1 min-w-0">
              <p className="text-[11px] font-extrabold tracking-[1px] text-[#D9F3A8] uppercase">
                IMERSI PERCAKAPAN NYATA
              </p>
              <h1 className="text-[23px] font-extrabold text-white leading-tight mt-1">
                Latihan Dialog Harian
              </h1>
              <p className="text-[13px] text-[#B7D5A8] leading-[18px] mt-1">
                Pilih skenario kehidupan nyata, dengarkan audio Mandarin, dan latih responsmu.
              </p>
            </div>

            <div className="shrink-0 rounded-[16px] bg-white/15 border border-white/25 px-3 py-2 text-center">
              <p className="text-[18px] font-extrabold text-[#FFB81C] leading-tight">
                {totalImersiXp}
              </p>
              <p className="text-[10.5px] font-bold text-white leading-tight mt-0.5">
                XP Imersi
              </p>
            </div>
          </div>

          {/* Completion Progress Bar */}
          <div className="mt-3.5">
            <div className="flex items-center justify-between text-[12.5px]">
              <span className="font-bold text-white">
                Skenario Selesai: {completedCount} / {scenarios.length}
              </span>
              <span className="font-extrabold text-[#D9F3A8]">
                {Math.round(progressFraction * 100)}%
              </span>
            </div>
            <div className="mt-1.5 h-2 w-full rounded-full bg-white/20 overflow-hidden">
              <div
                className="h-full rounded-full bg-[#52B71C] transition-all duration-300"
                style={{ width: `${Math.min(100, Math.round(progressFraction * 100))}%` }}
              />
            </div>
          </div>
        </div>
      </div>

      {/* 2. HSK Level Filter Pills */}
      <div className="flex items-center gap-2 overflow-x-auto pb-1 no-scrollbar">
        {HSK_FILTERS.map((level) => {
          const isSelected = selectedHskFilter === level;
          return (
            <button
              key={level}
              type="button"
              onClick={() => setSelectedHskFilter(level)}
              className={`shrink-0 px-4 py-2 rounded-full text-[13px] font-bold border transition-all ${
                isSelected
                  ? 'bg-[#0C4A6E] text-white border-[#0C4A6E] shadow-sm'
                  : 'bg-white text-[#142812] border-[#CCE7F5] hover:border-[#7DD3FC]'
              }`}
            >
              {level}
            </button>
          );
        })}
      </div>

      {/* 3. Scenario Cards */}
      {loading ? (
        <div className="grid grid-cols-1 md:grid-cols-2 gap-3.5">
          {[1, 2, 3, 4].map((i) => (
            <div
              key={i}
              className="h-[112px] rounded-[20px] bg-white border border-[#CCE7F5] animate-pulse"
            />
          ))}
        </div>
      ) : (
        <div className="grid grid-cols-1 md:grid-cols-2 gap-3.5">
          {filteredScenarios.map((scenario) => {
            const isDone = completedIds.includes(scenario.id);
            return (
              <button
                key={scenario.id}
                type="button"
                onClick={() => setActiveScenarioId(scenario.id)}
                className={`w-full text-left rounded-[20px] bg-white p-3.5 transition-all active:scale-[0.98] shadow-[0_2px_10px_rgba(12,74,110,0.06)] hover:shadow-[0_4px_14px_rgba(12,74,110,0.12)] ${
                  isDone
                    ? 'border-[1.5px] border-[#BFE4A4]'
                    : 'border border-[#CCE7F5]'
                }`}
              >
                <div className="flex items-center gap-3.5">
                  {/* 2D Cartoon Illustration Thumbnail (76x76dp) */}
                  <div className="w-[76px] h-[76px] shrink-0 rounded-[16px] bg-[#E0F2FE]/65 border border-[#CCE7F5] p-1.5 flex items-center justify-center overflow-hidden">
                    {scenario.illustration ? (
                      <img
                        src={scenario.illustration}
                        alt={scenario.title}
                        className="w-full h-full object-contain"
                      />
                    ) : (
                      <span className="text-3xl">💬</span>
                    )}
                  </div>

                  {/* Text Content */}
                  <div className="flex-1 min-w-0">
                    <div className="flex items-center flex-wrap gap-1.5">
                      <span className="px-2 py-0.5 rounded-[8px] bg-[#EAF7DF] text-[#0C4A6E] text-[11px] font-extrabold">
                        {scenario.hskLevel}
                      </span>
                      <span className="px-2 py-0.5 rounded-[8px] bg-[#F1F6EE] text-[#5D6E5B] text-[11px] font-semibold">
                        {scenario.category}
                      </span>
                      {isDone && (
                        <span className="inline-flex items-center gap-0.5 text-[11px] font-bold text-[#4CAF17]">
                          <CheckCircle2 className="w-3.5 h-3.5" />
                          Selesai
                        </span>
                      )}
                    </div>

                    <h2 className="text-[16px] font-extrabold text-[#142812] leading-snug mt-1.5 line-clamp-2">
                      {scenario.title}
                    </h2>
                    <p className="text-[12.5px] font-semibold text-[#5D6E5B] truncate mt-0.5">
                      {scenario.titleHanzi} • {scenario.titlePinyin}
                    </p>

                    <div className="flex items-center justify-between mt-1.5">
                      <span className="text-[11.5px] font-bold text-[#0C4A6E]">
                        {scenario.turns.length} Giliran Dialog • +{scenario.xpReward} XP
                      </span>
                      <ArrowRight className="w-[18px] h-[18px] text-[#0284C7] shrink-0" />
                    </div>
                  </div>
                </div>
              </button>
            );
          })}
        </div>
      )}
    </div>
  );
};

interface DetailProps {
  scenario: ImmersionScenario;
  alreadyCompleted: boolean;
  onCompleteScenario: () => void;
  onBack: () => void;
}

const ImmersionRoleplayDetailView: React.FC<DetailProps> = ({
  scenario,
  alreadyCompleted,
  onCompleteScenario,
  onBack,
}) => {
  const [turnIndex, setTurnIndex] = useState(0);
  const [showPinyin, setShowPinyin] = useState(true);
  const [showTranslation, setShowTranslation] = useState(true);
  const [selectedChoiceId, setSelectedChoiceId] = useState<string | null>(null);
  const [feedback, setFeedback] = useState<{ isCorrect: boolean; text: string } | null>(null);
  const [isFinished, setIsFinished] = useState(false);

  const [chatHistory, setChatHistory] = useState<ChatEntry[]>(() => {
    const first = scenario.turns[0];
    if (!first) return [];
    return [
      {
        id: `speaker_${first.id}`,
        isLearner: false,
        speakerLabel: first.speakerName,
        hanzi: first.speakerHanzi,
        pinyin: first.speakerPinyin,
        translation: first.speakerTranslation,
      },
    ];
  });

  const currentTurn = scenario.turns[turnIndex];

  const handleRestart = () => {
    storyAudioPlayer.stop();
    setTurnIndex(0);
    setSelectedChoiceId(null);
    setFeedback(null);
    setIsFinished(false);
    const first = scenario.turns[0];
    setChatHistory(
      first
        ? [
            {
              id: `speaker_${first.id}`,
              isLearner: false,
              speakerLabel: first.speakerName,
              hanzi: first.speakerHanzi,
              pinyin: first.speakerPinyin,
              translation: first.speakerTranslation,
            },
          ]
        : []
    );
  };

  const handlePickChoice = (choice: RoleplayChoice) => {
    if (isFinished) return;
    setSelectedChoiceId(choice.id);
    setFeedback({ isCorrect: choice.isCorrect, text: choice.feedback });
    storyAudioPlayer.speakText(choice.hanzi);

    if (choice.isCorrect) {
      const learnerEntry: ChatEntry = {
        id: `learner_${choice.id}`,
        isLearner: true,
        speakerLabel: 'Kamu',
        hanzi: choice.hanzi,
        pinyin: choice.pinyin,
        translation: choice.translation,
      };
      const nextIndex = turnIndex + 1;
      if (nextIndex < scenario.turns.length) {
        const nextTurn = scenario.turns[nextIndex];
        setChatHistory((prev) => [
          ...prev,
          learnerEntry,
          {
            id: `speaker_${nextTurn.id}`,
            isLearner: false,
            speakerLabel: nextTurn.speakerName,
            hanzi: nextTurn.speakerHanzi,
            pinyin: nextTurn.speakerPinyin,
            translation: nextTurn.speakerTranslation,
          },
        ]);
        setTurnIndex(nextIndex);
        setSelectedChoiceId(null);
      } else {
        setChatHistory((prev) => [...prev, learnerEntry]);
        setIsFinished(true);
        onCompleteScenario();
      }
    }
  };

  return (
    <div className="max-w-2xl mx-auto space-y-4">
      {/* Top Bar */}
      <div className="flex items-center justify-between gap-2 bg-white rounded-[20px] border border-[#CCE7F5] px-3.5 py-2.5 shadow-sm">
        <button
          type="button"
          onClick={onBack}
          className="inline-flex items-center gap-1.5 text-[13px] font-bold text-[#0C4A6E] hover:opacity-80"
        >
          <ArrowLeft className="w-4 h-4" /> Kembali
        </button>

        <div className="flex items-center gap-1.5">
          <button
            type="button"
            onClick={() => setShowPinyin((v) => !v)}
            className={`px-2.5 py-1 rounded-full text-[11px] font-bold border transition-all ${
              showPinyin
                ? 'bg-[#0C4A6E] text-white border-[#0C4A6E]'
                : 'bg-white text-[#5D6E5B] border-[#CCE7F5]'
            }`}
          >
            拼 Pinyin
          </button>
          <button
            type="button"
            onClick={() => setShowTranslation((v) => !v)}
            className={`inline-flex items-center gap-1 px-2.5 py-1 rounded-full text-[11px] font-bold border transition-all ${
              showTranslation
                ? 'bg-[#0C4A6E] text-white border-[#0C4A6E]'
                : 'bg-white text-[#5D6E5B] border-[#CCE7F5]'
            }`}
          >
            <Languages className="w-3 h-3" /> Arti
          </button>
          <button
            type="button"
            onClick={handleRestart}
            className="p-1.5 rounded-full bg-[#F1F6EE] text-[#0C4A6E] hover:bg-[#E0F2FE]"
            aria-label="Ulangi dialog"
          >
            <RotateCcw className="w-3.5 h-3.5" />
          </button>
        </div>
      </div>

      {/* Scenario Header Card */}
      <div className="bg-white rounded-[20px] border border-[#CCE7F5] p-4 shadow-sm flex items-center gap-3.5">
        <div className="w-14 h-14 shrink-0 rounded-[14px] bg-[#E0F2FE]/65 border border-[#CCE7F5] p-1 flex items-center justify-center">
          {scenario.illustration ? (
            <img
              src={scenario.illustration}
              alt={scenario.title}
              className="w-full h-full object-contain"
            />
          ) : (
            <span className="text-2xl">💬</span>
          )}
        </div>
        <div className="flex-1 min-w-0">
          <div className="flex items-center gap-1.5">
            <span className="px-2 py-0.5 rounded-[8px] bg-[#EAF7DF] text-[#0C4A6E] text-[11px] font-extrabold">
              {scenario.hskLevel}
            </span>
            <span className="text-[11px] font-semibold text-[#5D6E5B] truncate">
              {scenario.setting}
            </span>
          </div>
          <h2 className="text-[17px] font-extrabold text-[#142812] truncate mt-0.5">
            {scenario.title}
          </h2>
        </div>
      </div>

      {/* Chat History */}
      <div className="space-y-3">
        {chatHistory.map((msg) => (
          <div
            key={msg.id}
            className={`rounded-[20px] p-4 border shadow-sm ${
              msg.isLearner
                ? 'bg-[#EAF7DF] border-[#BFE4A4] ml-6 sm:ml-12'
                : 'bg-white border-[#CCE7F5] mr-6 sm:mr-12'
            }`}
          >
            <div className="flex items-start justify-between gap-3">
              <div className="flex-1 min-w-0">
                <span className="text-[11px] font-extrabold uppercase tracking-wider text-[#0C4A6E]">
                  {msg.speakerLabel}
                </span>
                <p className="font-hanzi text-[18px] font-bold text-[#142812] mt-1 leading-snug">
                  {msg.hanzi}
                </p>
                {showPinyin && (
                  <p className="text-[12.5px] font-semibold text-[#0284C7] mt-1">
                    {msg.pinyin}
                  </p>
                )}
                {showTranslation && (
                  <p className="text-[13px] text-[#5D6E5B] mt-1">{msg.translation}</p>
                )}
              </div>
              <button
                type="button"
                onClick={() => storyAudioPlayer.speakText(msg.hanzi)}
                className="w-9 h-9 rounded-full shrink-0 bg-[#E0F2FE] text-[#0C4A6E] hover:bg-[#BAE6FD] flex items-center justify-center"
                aria-label="Putar audio Mandarin"
              >
                <Volume2 className="w-4 h-4" />
              </button>
            </div>
          </div>
        ))}
      </div>

      {/* Feedback Banner */}
      {feedback && (
        <div
          className={`rounded-[16px] px-4 py-3 border text-[13px] font-semibold ${
            feedback.isCorrect
              ? 'bg-[#EAF7DF] border-[#BFE4A4] text-[#1B3E13]'
              : 'bg-[#FFE4E6] border-[#FECDD3] text-[#BE123C]'
          }`}
        >
          {feedback.text}
        </div>
      )}

      {/* Active Turn Choices OR Completion Card */}
      {isFinished ? (
        <div className="rounded-[22px] bg-[#EAF7DF] border-[1.5px] border-[#BFE4A4] p-5 text-center space-y-3">
          <div className="inline-flex items-center justify-center w-12 h-12 rounded-full bg-[#4CAF17] text-white">
            <Sparkles className="w-6 h-6" />
          </div>
          <h3 className="text-[18px] font-extrabold text-[#142812]">
            Dialog Selesai! 🎉
          </h3>
          <p className="text-[13px] text-[#5D6E5B]">
            {alreadyCompleted
              ? 'Kamu telah menuntaskan kembali skenario percakapan ini.'
              : `Hebat! Kamu mendapatkan +${scenario.xpReward} XP Imersi.`}
          </p>
          <div className="flex items-center justify-center gap-2.5 pt-1">
            <button
              type="button"
              onClick={handleRestart}
              className="px-4 py-2 rounded-full bg-white border border-[#CCE7F5] text-[13px] font-bold text-[#0C4A6E]"
            >
              Ulangi
            </button>
            <button
              type="button"
              onClick={onBack}
              className="px-5 py-2 rounded-full bg-[#4CAF17] text-white text-[13px] font-extrabold shadow-sm"
            >
              Skenario Lain
            </button>
          </div>
        </div>
      ) : (
        currentTurn && (
          <div className="rounded-[20px] bg-white border border-[#CCE7F5] p-4 space-y-3 shadow-sm">
            <p className="text-[12.5px] font-extrabold text-[#0C4A6E]">
              Giliran {turnIndex + 1}/{scenario.turns.length} • {currentTurn.learnerPrompt}
            </p>
            <div className="space-y-2.5">
              {currentTurn.choices.map((choice) => {
                const isPicked = selectedChoiceId === choice.id;
                return (
                  <button
                    key={choice.id}
                    type="button"
                    onClick={() => handlePickChoice(choice)}
                    className={`w-full text-left rounded-[16px] p-3.5 border transition-all active:scale-[0.99] ${
                      isPicked && !choice.isCorrect
                        ? 'bg-[#FFF1F2] border-[#FECDD3]'
                        : 'bg-[#F8FBF5] border-[#CCE7F5] hover:border-[#0284C7] hover:bg-[#F0F9FF]'
                    }`}
                  >
                    <p className="font-hanzi text-[16px] font-bold text-[#142812]">
                      {choice.hanzi}
                    </p>
                    {showPinyin && (
                      <p className="text-[12px] font-semibold text-[#0284C7] mt-0.5">
                        {choice.pinyin}
                      </p>
                    )}
                    {showTranslation && (
                      <p className="text-[12.5px] text-[#5D6E5B] mt-0.5">
                        {choice.translation}
                      </p>
                    )}
                  </button>
                );
              })}
            </div>
          </div>
        )
      )}
    </div>
  );
};
