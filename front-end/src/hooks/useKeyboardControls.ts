import { useEffect } from 'react';
import type { Direction } from '../types/game';

const KEY_TO_DIRECTION: Record<string, Direction> = {
  ArrowUp: 'north',
  w: 'north',
  W: 'north',
  ArrowDown: 'south',
  s: 'south',
  S: 'south',
  ArrowLeft: 'west',
  a: 'west',
  A: 'west',
  ArrowRight: 'east',
  d: 'east',
  D: 'east',
};

export function useKeyboardControls(
  onMove: (direction: Direction) => void,
  disabled = false,
) {
  useEffect(() => {
    const handleKeyDown = (event: KeyboardEvent) => {
      if (disabled) return;

      const direction = KEY_TO_DIRECTION[event.key];
      if (!direction) return;

      event.preventDefault();
      onMove(direction);
    };

    window.addEventListener('keydown', handleKeyDown);
    return () => window.removeEventListener('keydown', handleKeyDown);
  }, [onMove, disabled]);
}
