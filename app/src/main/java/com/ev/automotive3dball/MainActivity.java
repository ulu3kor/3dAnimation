package com.ev.automotive3dball;

import android.app.Activity;
import android.opengl.GLSurfaceView;
import android.os.Bundle;

public class MainActivity extends Activity {

    private GLSurfaceView glView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Create GLSurfaceView directly (NO XML)
        glView = new GLSurfaceView(this);

        // Use OpenGL ES 3.0
        glView.setEGLContextClientVersion(3);

        // Set renderer (draws background + ball inside OpenGL)
        glView.setRenderer(new BallRenderer(this));

        // Continuous rendering for animation
        glView.setRenderMode(GLSurfaceView.RENDERMODE_CONTINUOUSLY);

        // IMPORTANT: Do NOT use activity_main.xml
        setContentView(glView);
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (glView != null) {
            glView.onPause();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (glView != null) {
            glView.onResume();
        }
    }
}
