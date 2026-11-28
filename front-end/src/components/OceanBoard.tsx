import { useMemo } from 'react';
import type { GameState } from '../types/game';
import { OceanCell, type CellType } from './OceanCell';

interface OceanBoardProps {
  game: GameState;
}

const toKey = (x: number, y: number) => `${x},${y}`;

export function OceanBoard({ game }: OceanBoardProps) {
  const { dimension, ship, treasure, pirates, seaMonsters, whirlpools, islands } = game;

  const islandSet = useMemo(
    () => new Set(islands.map((p) => toKey(p.x, p.y))),
    [islands],
  );

  const pirateMap = useMemo(
    () => new Map(pirates.map((p) => [toKey(p.x, p.y), p.strategy])),
    [pirates],
  );

  const monsterSet = useMemo(
    () => new Set(seaMonsters.map((m) => toKey(m.x, m.y))),
    [seaMonsters],
  );

  const whirlpoolMap = useMemo(
    () => new Map(whirlpools.map((w) => [toKey(w.entry.x, w.entry.y), w.exit])),
    [whirlpools],
  );

  const cells: { key: string; type: CellType; tooltip?: string }[] = [];
  for (let y = 0; y < dimension; y++) {
    for (let x = 0; x < dimension; x++) {
      const key = toKey(x, y);
      let type: CellType = 'water';
      let tooltip: string | undefined;

      if (pirateMap.has(key)) {
        type = 'pirate';
        tooltip = `Pirate (${pirateMap.get(key)})`;
      } else if (monsterSet.has(key)) {
        type = 'monster';
        tooltip = 'Sea Monster';
      } else if (ship.x === x && ship.y === y) {
        type = 'ship';
        tooltip = 'Christopher Columbus';
      } else if (treasure.x === x && treasure.y === y) {
        type = 'treasure';
        tooltip = 'Hidden Treasure';
      } else if (whirlpoolMap.has(key)) {
        const exit = whirlpoolMap.get(key)!;
        type = 'whirlpool';
        tooltip = `Whirlpool → (${exit.x}, ${exit.y})`;
      } else if (islandSet.has(key)) {
        type = 'island';
      }

      cells.push({ key, type, tooltip });
    }
  }

  return (
    <div
      className="ocean-board"
      style={{
        gridTemplateColumns: `repeat(${dimension}, 1fr)`,
        gridTemplateRows: `repeat(${dimension}, 1fr)`,
      }}
    >
      {cells.map((cell) => (
        <OceanCell key={cell.key} type={cell.type} tooltip={cell.tooltip} />
      ))}
    </div>
  );
}
