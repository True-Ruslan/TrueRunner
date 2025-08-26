package dev.ruslan.runner.utils;

/**
 * Константы для игры RunnerGame
 */
public class Constants {
    // Разрешение экрана
    public static final int VIEWPORT_WIDTH = 1280;
    public static final int VIEWPORT_HEIGHT = 720;
    
    // Размеры игрока
    public static final float PLAYER_WIDTH = 50f;
    public static final float PLAYER_HEIGHT = 50f;
    
    // Высота земли
    public static final float GROUND_HEIGHT = 40f;
    
    // Начальная позиция игрока
    public static final float PLAYER_START_X = 100f;
    public static final float PLAYER_START_Y = GROUND_HEIGHT;
    
    // Физика
    public static final float GRAVITY = -800f; // гравитация (пиксели/сек²)
    public static final float JUMP_VELOCITY = 400f; // скорость прыжка (пиксели/сек)
}
