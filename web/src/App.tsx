import React, { useState } from 'react';
import { AppShell, type NavTab } from './components/AppShell';
import { BelajarTab } from './components/BelajarTab';
import { StoryTab } from './components/StoryTab';

const PlaceholderTab: React.FC<{ emoji: string; title: string; subtitle: string }> = ({
  emoji,
  title,
  subtitle,
}) => (
  <div className="bg-white rounded-3xl border border-slate-200/80 p-10 text-center shadow-sm">
    <p className="text-5xl mb-4">{emoji}</p>
    <h2 className="text-2xl font-extrabold text-slate-900">{title}</h2>
    <p className="text-sm text-slate-500 mt-2 max-w-md mx-auto">{subtitle}</p>
  </div>
);

export const App: React.FC = () => {
  const [activeTab, setActiveTab] = useState<NavTab>('cerita');

  return (
    <AppShell activeTab={activeTab} onSelectTab={setActiveTab} fullBleed={activeTab === 'belajar'}>
      {activeTab === 'belajar' && <BelajarTab />}
      {activeTab === 'latihan' && (
        <PlaceholderTab
          emoji="🎯"
          title="Pusat Latihan & Flashcard"
          subtitle="Latihan kosakata, Pinyin, dan review bab otomatis akan aktif pada Stage 2."
        />
      )}
      {activeTab === 'cerita' && <StoryTab />}
      {activeTab === 'imersi' && (
        <PlaceholderTab
          emoji="🎧"
          title="Zona Imersi Mandarin"
          subtitle="Audio listening dan konten imersi harian akan hadir pada Stage berikutnya."
        />
      )}
      {activeTab === 'saya' && (
        <PlaceholderTab
          emoji="👤"
          title="Profil & Progres Belajar"
          subtitle="Statistik XP, streak harian, dan kosakata tersimpan (localStorage) akan hadir pada Stage berikutnya."
        />
      )}
    </AppShell>
  );
};

export default App;
