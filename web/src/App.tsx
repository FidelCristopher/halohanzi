import React, { useState } from 'react';
import { AppShell, type NavTab } from './components/AppShell';
import { StoryTab } from './components/StoryTab';
import { LatihanTab } from './components/LatihanTab';
import { ImersiTab } from './components/ImersiTab';
import { SayaTab } from './components/SayaTab';

export const App: React.FC = () => {
  const [activeTab, setActiveTab] = useState<NavTab>('cerita');

  return (
    <AppShell activeTab={activeTab} onSelectTab={setActiveTab} fullBleed={activeTab === 'belajar'}>
      {activeTab === 'belajar' && (
        <div className="min-h-[80vh] bg-gradient-to-b from-sky-500 via-sky-600 to-ocean-700 p-6 sm:p-10 flex items-center justify-center">
          <div className="bg-white/95 backdrop-blur rounded-3xl p-8 max-w-lg text-center shadow-xl">
            <p className="text-5xl mb-3">🏝️</p>
            <h2 className="text-2xl font-extrabold text-slate-900">Peta Pulau Belajar (HSK 1–6)</h2>
            <p className="text-sm text-slate-600 mt-2">
              275 Bab kurikulum interaktif siap dihubungkan ke <code>/data/curriculum_index.json</code> pada Stage 2A.
            </p>
          </div>
        </div>
      )}
      {activeTab === 'latihan' && <LatihanTab />}
      {activeTab === 'cerita' && <StoryTab />}
      {activeTab === 'imersi' && <ImersiTab />}
      {activeTab === 'saya' && <SayaTab />}
    </AppShell>
  );
};

export default App;
