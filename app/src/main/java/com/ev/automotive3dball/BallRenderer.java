package com.ev.automotive3dball;

import android.content.Context;
import android.opengl.GLES30;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class BallRenderer implements GLSurfaceView.Renderer {

    private BackgroundQuad background;
    private Sphere sphere;

    private final float[] proj = new float[16];
    private final float[] view = new float[16];
    private final float[] model = new float[16];
    private final float[] mvp = new float[16];

    private float angle = 0f;
    private float time  = 0f;

    private final Context ctx;

    public BallRenderer(Context ctx) {
        this.ctx = ctx;
    }

    @Override
    public void onSurfaceCreated(GL10 gl, EGLConfig cfg) {
        GLES30.glClearColor(0f, 0f, 0f, 1f);
        GLES30.glEnable(GLES30.GL_DEPTH_TEST);

        background = new BackgroundQuad(ctx);
        sphere = new Sphere(ctx);

        Matrix.setLookAtM(view, 0,
                0f, 0f, 4f,
                0f, 0f, 0f,
                0f, 1f, 0f);
    }

    @Override
    public void onSurfaceChanged(GL10 gl, int w, int h) {
        GLES30.glViewport(0, 0, w, h);
        Matrix.perspectiveM(proj, 0, 45f, (float) w / h, 1f, 10f);
    }

    @Override
    public void onDrawFrame(GL10 gl) {
        GLES30.glClear(GLES30.GL_COLOR_BUFFER_BIT | GLES30.GL_DEPTH_BUFFER_BIT);

        // 1️⃣ Draw background
        background.draw();

        // 2️⃣ Draw ball
        angle += 0.6f;
        time += 0.05f;

        Matrix.setIdentityM(model, 0);
        Matrix.rotateM(model, 0, angle, 0f, 1f, 0f);

        Matrix.multiplyMM(mvp, 0, view, 0, model, 0);
        Matrix.multiplyMM(mvp, 0, proj, 0, mvp, 0);

        sphere.draw(mvp, time);
    }
}
