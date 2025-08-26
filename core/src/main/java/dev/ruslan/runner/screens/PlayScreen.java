package dev.ruslan.runner.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import dev.ruslan.runner.actors.Player;
import dev.ruslan.runner.utils.Constants;

/**
 * Основной игровой экран
 */
public class PlayScreen implements Screen {
    private OrthographicCamera camera;
    private Viewport viewport;
    private ShapeRenderer shapeRenderer;
    private Player player;
    
    public PlayScreen() {
        // Настройка камеры
        camera = new OrthographicCamera();
        viewport = new FitViewport(Constants.VIEWPORT_WIDTH, Constants.VIEWPORT_HEIGHT, camera);
        camera.position.set(Constants.VIEWPORT_WIDTH / 2f, Constants.VIEWPORT_HEIGHT / 2f, 0);
        
        // Инициализация рендерера и игрока
        shapeRenderer = new ShapeRenderer();
        player = new Player();
    }
    
    @Override
    public void show() {
        // Экран показан
    }
    
    @Override
    public void render(float delta) {
        // Обновление логики игры
        update(delta);
        
        // Очистка экрана
        ScreenUtils.clear(0.2f, 0.2f, 0.2f, 1f);
        
        // Настройка камеры для рендеринга
        camera.update();
        shapeRenderer.setProjectionMatrix(camera.combined);
        
        // Рендеринг
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        
        // Отрисовка земли (зеленый прямоугольник)
        shapeRenderer.setColor(Color.GREEN);
        shapeRenderer.rect(0, 0, Constants.VIEWPORT_WIDTH, Constants.GROUND_HEIGHT);
        
        // Отрисовка игрока (синий квадрат)
        shapeRenderer.setColor(Color.BLUE);
        shapeRenderer.rect(player.getX(), player.getY(), player.getWidth(), player.getHeight());
        
        shapeRenderer.end();
    }
    
    private void update(float deltaTime) {
        // Обработка ввода - прыжок по нажатию Space
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            player.jump();
        }
        
        // Обновление логики игрока
        player.update(deltaTime);
    }
    
    @Override
    public void resize(int width, int height) {
        viewport.update(width, height);
    }
    
    @Override
    public void pause() {
        // Игра приостановлена
    }
    
    @Override
    public void resume() {
        // Игра возобновлена
    }
    
    @Override
    public void hide() {
        // Экран скрыт
    }
    
    @Override
    public void dispose() {
        shapeRenderer.dispose();
    }
}
