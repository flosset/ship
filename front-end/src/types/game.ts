export type Direction = 'north' | 'south' | 'east' | 'west';
export type GameStatus = 'PLAYING' | 'WON' | 'LOST';

export interface Point {
  x: number;
  y: number;
}

export interface Pirate extends Point {
  strategy: string;
}

export interface Whirlpool {
  entry: Point;
  exit: Point;
}

export interface GameState {
  dimension: number;
  status: GameStatus;
  message: string;
  ship: Point;
  treasure: Point;
  pirates: Pirate[];
  seaMonsters: Point[];
  whirlpools: Whirlpool[];
  islands: Point[];
}
