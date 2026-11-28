import './App.css';
import { GameHud } from './components/GameHud';
import { OceanBoard } from './components/OceanBoard';
import { useGame } from './hooks/useGame';
import { useKeyboardControls } from './hooks/useKeyboardControls';

function App() {
  const { game, isLoading, error, move, reset, isMoving } = useGame();

  const isGameOver = game ? game.status !== 'PLAYING' : true;
  useKeyboardControls(move, isMoving || isGameOver);

  if (isLoading) {
    return (
      <main className="app-shell">
        <p className="status-message">Charting the ocean...</p>
      </main>
    );
  }

  if (error || !game) {
    return (
      <main className="app-shell">
        <p className="status-message status-error">
          Could not connect to the game server on port 8080.
        </p>
      </main>
    );
  }

  return (
    <main className="app-shell">
      <header className="app-header">
        <h1>Christopher Columbus Adventure</h1>
        <p className={`game-banner game-banner--${game.status.toLowerCase()}`}>
          {game.message}
        </p>
      </header>

      <section className="game-layout">
        <OceanBoard game={game} />
        <GameHud
          game={game}
          isMoving={isMoving}
          onMove={move}
          onReset={() => reset()}
        />
      </section>
    </main>
  );
}

export default App;
