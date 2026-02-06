package com.ev.automotive3dball;

import android.content.Context;
import android.opengl.GLES30;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class BallRenderer implements GLSurfaceView.Renderer {

    private final Context context;
    private Sphere sphere;

    // Matrices
    private final float[] projectionMatrix = new float[16];
    private final float[] viewMatrix = new float[16];
    private final float[] modelMatrix = new float[16];
    private final float[] mvpMatrix = new float[16];

    // Animation values
    private float angle = 0f;   // rotation
    private float time  = 0f;   // shape deformation

    public BallRenderer(Context context) {
        this.context = context;
    }

    @Override
    public void onSurfaceCreated(GL10 gl, EGLConfig config) {

        // Background color (black)
        GLES30.glClearColor(0f, 0f, 0f, 1f);

        // Enable depth (important for 3D)
        GLES30.glEnable(GLES30.GL_DEPTH_TEST);

        // Create sphere
        sphere = new Sphere(context);

        // Camera position
        Matrix.setLookAtM(
                viewMatrix, 0,
                0f, 0f, 3f,   // camera position
                0f, 0f, 0f,   // look at center
                0f, 1f, 0f    // up direction
        );
    }

    @Override
    public void onSurfaceChanged(GL10 gl, int width, int height) {

        // Viewport
        GLES30.glViewport(0, 0, width, height);

        float ratio = (float) width / height;

        // Perspective projection
        Matrix.perspectiveM(
                projectionMatrix,
                0,
                45f,     // field of view
                ratio,
                1f,      // near
                10f      // far
        );
    }

    @Override
    public void onDrawFrame(GL10 gl) {

        // Clear screen
        GLES30.glClear(GLES30.GL_COLOR_BUFFER_BIT | GLES30.GL_DEPTH_BUFFER_BIT);

        // Update animation values
        angle += 0.6f;   // rotation speed
        time  += 0.05f;  // shape animation speed

        // Reset model matrix
        Matrix.setIdentityM(modelMatrix, 0);

        // Rotate object
        Matrix.rotateM(modelMatrix, 0, angle, 0f, 1f, 0f);

        // Combine matrices: MVP = Projection * View * Model
        Matrix.multiplyMM(mvpMatrix, 0, viewMatrix, 0, modelMatrix, 0);
        Matrix.multiplyMM(mvpMatrix, 0, projectionMatrix, 0, mvpMatrix, 0);

        // Draw sphere (with time for shape change)
        sphere.draw(mvpMatrix, time);
    }
}
