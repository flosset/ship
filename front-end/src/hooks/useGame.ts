import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query';
import { getGameState, moveShip, newGame } from '../api/gameApi';

const GAME_QUERY_KEY = ['gameState'] as const;

export function useGame() {
    const queryClient = useQueryClient(); // grab the instance of the query client so we can update the cache when we move the ship or start a new game
    const info = useQuery({ queryKey: GAME_QUERY_KEY, queryFn: getGameState })
    const moveMutation = useMutation({
        mutationFn: moveShip,
        // runs automatically when moveShip resolves with the new GameState
        onSuccess: (newState) => {
            // Overwrite the cached 'gameState' so `info.data` updates instantly
            queryClient.setQueryData(GAME_QUERY_KEY, newState);
        },
    });
    const newGameMutation = useMutation({
        mutationFn: newGame,
        onSuccess: (newState) => {
            queryClient.setQueryData(GAME_QUERY_KEY, newState);
        },
    });

    return {
        game: info.data,
        isLoading: info.isLoading,
        error: info.error,
        move: moveMutation.mutate,
        reset: newGameMutation.mutate,
        isMoving: moveMutation.isPending,
    };
}