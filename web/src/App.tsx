import React, { useState } from 'react';
import { AppShell, type NavTab } from './components/AppShell';
import { BelajarTab } from './components/BelajarTab';
import { StoryTab } from './components/StoryTab';
import { LatihanTab } from './components/LatihanTab';
import { ImersiTab } from './components/ImersiTab';
import { SayaTab } from './components/SayaTab';

export const App: React.FC = () => {
  const [activeTab, setActiveTab] = useState<NavTab>('belajar');

  return (
    <AppShell activeTab={activeTab} onSelectTab={setActiveTab} fullBleed={activeTab === 'belajar'}>
      {activeTab === 'belajar' && <BelajarTab />}
      {activeTab === 'latihan' && <LatihanTab />}
      {activeTab === 'cerita' && <StoryTab />}
      {activeTab === 'imersi' && <ImersiTab />}
      {activeTab === 'saya' && <SayaTab />}
    </AppShell>
  );
};

export default App;
