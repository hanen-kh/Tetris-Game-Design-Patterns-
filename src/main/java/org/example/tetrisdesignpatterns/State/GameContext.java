package org.example.tetrisdesignpatterns.State;

public class GameContext {
    private GameState currentState;

    public void setState(GameState state) {
        currentState = state;
    }

    public void handleInput(String input) {
        currentState.handleInput(input);
    }
}