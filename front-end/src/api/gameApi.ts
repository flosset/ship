import { apiClient } from "./clients";
import type { Direction, GameState } from "../types/game";

export const getGameState = async (): Promise<GameState> => {
  const response = await apiClient.get<GameState>("/state");
  return response.data;
}

export const moveShip = async (direction: Direction): Promise<GameState> => {
  const response = await apiClient.post<GameState>("/move", null, {
    params: { dir: direction },
  });
  return response.data;
}

export const newGame = async (): Promise<GameState> => {
  const response = await apiClient.post<GameState>("/newgame");
  return response.data;
}