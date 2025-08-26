package dev.ruslan.runner.actors;

import dev.ruslan.runner.utils.Constants;

/**
 * Модель игрока в игре
 */
public class Player {
    private float x;
    private float y;
    private float width;
    private float height;
    private float vx; // скорость по X
    private float vy; // скорость по Y
    private boolean isOnGround; // находится ли игрок на земле
    
    public Player() {
        this.x = Constants.PLAYER_START_X;
        this.y = Constants.PLAYER_START_Y;
        this.width = Constants.PLAYER_WIDTH;
        this.height = Constants.PLAYER_HEIGHT;
        this.vx = 0f;
        this.vy = 0f;
        this.isOnGround = true;
    }
    
    public void update(float deltaTime) {
        // Применение гравитации
        vy += Constants.GRAVITY * deltaTime;
        
        // Обновление позиции на основе скорости
        x += vx * deltaTime;
        y += vy * deltaTime;
        
        // Проверка касания земли
        if (y <= Constants.GROUND_HEIGHT) {
            y = Constants.GROUND_HEIGHT;
            vy = 0f;
            isOnGround = true;
        } else {
            isOnGround = false;
        }
    }
    
    /**
     * Прыжок игрока (только если на земле)
     */
    public void jump() {
        if (isOnGround) {
            vy = Constants.JUMP_VELOCITY;
            isOnGround = false;
        }
    }
    
    // Геттеры и сеттеры
    public float getX() {
        return x;
    }
    
    public void setX(float x) {
        this.x = x;
    }
    
    public float getY() {
        return y;
    }
    
    public void setY(float y) {
        this.y = y;
    }
    
    public float getWidth() {
        return width;
    }
    
    public void setWidth(float width) {
        this.width = width;
    }
    
    public float getHeight() {
        return height;
    }
    
    public void setHeight(float height) {
        this.height = height;
    }
    
    public float getVx() {
        return vx;
    }
    
    public void setVx(float vx) {
        this.vx = vx;
    }
    
    public float getVy() {
        return vy;
    }
    
    public void setVy(float vy) {
        this.vy = vy;
    }
    
    public boolean isOnGround() {
        return isOnGround;
    }
}
