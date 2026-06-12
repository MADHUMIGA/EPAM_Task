import Toggle from './Toggle';

const App: React.FC = () => {
  const handleToggleLog = (state: boolean) => {
    console.log('Toggle is now:', state ? 'ON' : 'OFF');
  };

  return (
    <div className="app-layout">
      <Toggle onToggle={handleToggleLog} />
    </div>
  );
};

export default App;