import './App.css'
import Counter from './Counter';

const App: React.FC = () => {
  return (
    <div className="app-layout">
      <main>
        {/* The Counter component we built */}
        <Counter />
      </main>
    </div>
  );
};

export default App;