import type { Direction, GameState } from '../types/game';

interface GameHudProps {
  game: GameState;
  isMoving: boolean;
  onMove: (direction: Direction) => void;
  onReset: () => void;
}

export function GameHud({ game, isMoving, onMove, onReset }: GameHudProps) {
  const isGameOver = game.status !== 'PLAYING';
  const controlsDisabled = isMoving || isGameOver;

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

      <div className="dpad" aria-label="Ship movement controls">
        <button
          className="dpad-btn dpad-up"
          onClick={() => onMove('north')}
          disabled={controlsDisabled}
        >
          &uarr;
        </button>
        <button
          className="dpad-btn dpad-left"
          onClick={() => onMove('west')}
          disabled={controlsDisabled}
        >
          &larr;
        </button>
        <button
          className="dpad-btn dpad-down"
          onClick={() => onMove('south')}
          disabled={controlsDisabled}
        >
          &darr;
        </button>
        <button
          className="dpad-btn dpad-right"
          onClick={() => onMove('east')}
          disabled={controlsDisabled}
        >
          &rarr;
        </button>
      </div>

      <p className="controls-hint">Use Arrow keys or WASD to sail</p>

      <div className="legend">
        <span className="legend-item">🪙 Treasure</span>
        <span className="legend-item">🐙 Monster</span>
        <span className="legend-item">🌀 Whirlpool</span>
      </div>

      <button className="reset-btn" onClick={onReset}>
        {isGameOver ? 'Play Again' : 'New Game'}
      </button>
    </aside>
  );
}
