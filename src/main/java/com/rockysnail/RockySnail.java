package com.rockysnail;

import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWErrorCallback;

public class RockySnail implements Runnable {
    public static final String title = "RockySnail";
    public static final long NANOSECOND = 1000000000L;
    public static final float FRAMERATE = 1000;

    private static int fps;

    private boolean isRunning;

    private GLFWErrorCallback errorCallback;
    private static WindowManager window;
    private static RenderManager renderer;

    public static void main(String[] args) {
        new Thread(new RockySnail()).start();
    }

    public void init() throws Exception {
        GLFW.glfwSetErrorCallback(errorCallback = GLFWErrorCallback.createPrint(System.err));
        window = new WindowManager(title, 960, 720, false);
        window.init();
    }

    @Override
    public void run() {
        try {
            init();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        if (isRunning) return;

        this.isRunning = true;
        int frames = 0;
        long frameCounter = 0;
        long lastTime = System.nanoTime();
        double unprocessedTime = 0;

        while (isRunning) {
            boolean render = false;
            long startTime = System.nanoTime();
            long passedTime = startTime - lastTime;
            lastTime = startTime;

            unprocessedTime += passedTime / (double) NANOSECOND;
            frameCounter += passedTime;

            input();

            float frameTime = 1.0f / FRAMERATE;

            while (unprocessedTime > frameTime) {
                render = true;
                unprocessedTime -= frameTime;

                if (window.windowShouldClose()) stop();

                if (frameCounter >= NANOSECOND) {
                    setFps(frames);
                    window.setTitle(RockySnail.title + " FPS: " + getFps());
                    frames = 0;
                    frameCounter = 0;
                }
            }

            if (render) {
                update();
                render();
                frames++;
            }
        }
        cleanUp();
    }

    public void stop() {
        if (!isRunning) return;
        isRunning = false;
    }

    public void input() {
        //game logic bubble

        //
    }

    public void render() {
        //game logic bubble

        //
        window.update();
    }

    public void update() {
        //game logic bubble

        //
    }

    public void cleanUp() {
        window.cleanUp();
        //game logic bubble

        //
        errorCallback.free();
        GLFW.glfwTerminate();
    }

    public static int getFps() {
        return fps;
    }

    public static void setFps(int fps) {
        RockySnail.fps = fps;
    }

    public static WindowManager getWindow() {
        return window;
    }
}
