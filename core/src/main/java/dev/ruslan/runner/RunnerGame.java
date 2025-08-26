package dev.ruslan.runner;

import com.badlogic.gdx.Game;
import dev.ruslan.runner.screens.PlayScreen;

/**
 * Основной класс игры RunnerGame
 */
public class RunnerGame extends Game {
    
    @Override
    public void create() {
        // Устанавливаем PlayScreen как стартовый экран
        setScreen(new PlayScreen());
    }
}
