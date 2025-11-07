package com.libgdx.project.lwjgl3.game;

import com.badlogic.gdx.Game;
import com.libgdx.project.lwjgl3.screens.MainGameScreen;

public class RPG extends Game {
    public static final MainGameScreen mainGameScreen = new MainGameScreen();

    @Override
    public void create() {
        setScreen(mainGameScreen);
    }

    @Override
    public void dispose() {
        mainGameScreen.dispose();
    }
}
