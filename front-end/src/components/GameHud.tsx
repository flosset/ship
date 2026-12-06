import type { GameState } from '../types/game';

interface GameHudProps {
  game: GameState;
  onReset: () => void;
}

export function GameHud({ game, onReset }: GameHudProps) {
  const isGameOver = game.status !== 'PLAYING';

  return (
    <aside className="hud-panel">
      <div className={`status-pill status-pill--${game.status.toLowerCase()}`}>
        {game.status === 'PLAYING' ? 'Sailing' : game.status === 'WON' ? 'Victory!' : 'Defeated'}
      </div>

      <div className="hud-stats">
        <div className="stat-item">
          <span className="stat-label">Ship</span>
          <span className="stat-value">
            ({game.ship.x}, {game.ship.y})
          </span>
        </div>
        <div className="stat-item">
          <span className="stat-label">Treasure</span>
          <span className="stat-value">
            ({game.treasure.x}, {game.treasure.y})
          </span>
        </div>
        <div className="stat-item">
          <span className="stat-label">Pirates</span>
          <span className="stat-value">{game.pirates.length}</span>
        </div>
        <div className="stat-item">
          <span className="stat-label">Sea Monsters</span>
          <span className="stat-value">{game.seaMonsters.length}</span>
        </div>
        <div className="stat-item">
          <span className="stat-label">Grid</span>
          <span className="stat-value">
            {game.dimension} &times; {game.dimension}
          </span>
        </div>
      </div>

      <button className="reset-btn" onClick={onReset}>
        {isGameOver ? 'Play Again' : 'New Game'}
      </button>
    </aside>
  );
}
