package com.ev.automotive3dball;

import android.content.Context;
import android.opengl.GLES30;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

public class Sphere {

    // OpenGL program
    private final int program;

    // Vertex buffer
    private final FloatBuffer buffer;
    private final int vertexCount;

    // Shader handles
    private final int uMVPMatrix;
    private final int uTime;        // 👈 NEW (for shape animation)
    private final int aPosition;
    private final int aColor;

    public Sphere(Context context) {

        // Generate sphere geometry (position + color)
        float[] data = SphereGenerator.generate(30, 30);
        vertexCount = data.length / 6;

        buffer = ByteBuffer
                .allocateDirect(data.length * 4)
                .order(ByteOrder.nativeOrder())
                .asFloatBuffer();
        buffer.put(data).position(0);

        // Load & compile shaders
        program = ShaderUtils.createProgram(
                ShaderUtils.load(context, "shaders/ball.vert"),
                ShaderUtils.load(context, "shaders/ball.frag")
        );

        // Get shader variable locations
        uMVPMatrix = GLES30.glGetUniformLocation(program, "uMVPMatrix");
        uTime      = GLES30.glGetUniformLocation(program, "uTime"); // 👈 NEW
        aPosition  = GLES30.glGetAttribLocation(program, "aPosition");
        aColor     = GLES30.glGetAttribLocation(program, "aColor");
    }

    /**
     * Draw the sphere
     * @param mvpMatrix Model-View-Projection matrix
     * @param time      Time value for shape deformation
     */
    public void draw(float[] mvpMatrix, float time) {

        GLES30.glUseProgram(program);

        // Pass uniforms
        GLES30.glUniformMatrix4fv(uMVPMatrix, 1, false, mvpMatrix, 0);
        GLES30.glUniform1f(uTime, time);

        // Vertex positions
        buffer.position(0);
        GLES30.glVertexAttribPointer(
                aPosition,
                3,
                GLES30.GL_FLOAT,
                false,
                6 * 4,
                buffer
        );
        GLES30.glEnableVertexAttribArray(aPosition);

        // Vertex colors
        buffer.position(3);
        GLES30.glVertexAttribPointer(
                aColor,
                3,
                GLES30.GL_FLOAT,
                false,
                6 * 4,
                buffer
        );
        GLES30.glEnableVertexAttribArray(aColor);

        // Draw sphere
        GLES30.glDrawArrays(GLES30.GL_TRIANGLES, 0, vertexCount);
    }
}
