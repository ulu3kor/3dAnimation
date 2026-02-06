package com.ev.automotive3dball;

import android.content.Context;
import android.opengl.GLES30;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

public class BackgroundQuad {

    private final int program;
    private final int aPos, aUV;
    private final int uTex;

    private final FloatBuffer buffer;
    private final int textureId;

    public BackgroundQuad(Context ctx) {

        float[] quad = {
                // x, y,   u, v
                -1f, -1f, 0f, 1f,
                1f, -1f, 1f, 1f,
                -1f,  1f, 0f, 0f,

                1f, -1f, 1f, 1f,
                1f,  1f, 1f, 0f,
                -1f,  1f, 0f, 0f
        };

        buffer = ByteBuffer.allocateDirect(quad.length * 4)
                .order(ByteOrder.nativeOrder())
                .asFloatBuffer();
        buffer.put(quad).position(0);

        program = ShaderUtils.createProgram(
                ShaderUtils.load(ctx, "shaders/bg.vert"),
                ShaderUtils.load(ctx, "shaders/bg.frag")
        );

        aPos = GLES30.glGetAttribLocation(program, "aPosition");
        aUV  = GLES30.glGetAttribLocation(program, "aUV");
        uTex = GLES30.glGetUniformLocation(program, "uTexture");

        textureId = TextureUtils.loadTexture(ctx, "textures/bg_dashboard.png");
    }

    public void draw() {
        GLES30.glUseProgram(program);

        GLES30.glActiveTexture(GLES30.GL_TEXTURE0);
        GLES30.glBindTexture(GLES30.GL_TEXTURE_2D, textureId);
        GLES30.glUniform1i(uTex, 0);

        buffer.position(0);
        GLES30.glVertexAttribPointer(aPos, 2, GLES30.GL_FLOAT, false, 16, buffer);
        GLES30.glEnableVertexAttribArray(aPos);

        buffer.position(2);
        GLES30.glVertexAttribPointer(aUV, 2, GLES30.GL_FLOAT, false, 16, buffer);
        GLES30.glEnableVertexAttribArray(aUV);

        GLES30.glDisable(GLES30.GL_DEPTH_TEST); // background first
        GLES30.glDrawArrays(GLES30.GL_TRIANGLES, 0, 6);
        GLES30.glEnable(GLES30.GL_DEPTH_TEST);
    }
}
