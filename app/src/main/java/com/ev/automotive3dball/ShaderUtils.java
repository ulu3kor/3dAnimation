package com.ev.automotive3dball;

import android.content.Context;

import java.io.InputStream;

public class ShaderUtils {

    public static String load(Context ctx, String path) {
        try {
            InputStream is = ctx.getAssets().open(path);
            byte[] buffer = new byte[is.available()];
            is.read(buffer);
            is.close();
            return new String(buffer);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static int createProgram(String vert, String frag) {
        int v = compile(35633, vert);
        int f = compile(35632, frag);
        int p = android.opengl.GLES30.glCreateProgram();
        android.opengl.GLES30.glAttachShader(p, v);
        android.opengl.GLES30.glAttachShader(p, f);
        android.opengl.GLES30.glLinkProgram(p);
        return p;
    }

    private static int compile(int type, String code) {
        int s = android.opengl.GLES30.glCreateShader(type);
        android.opengl.GLES30.glShaderSource(s, code);
        android.opengl.GLES30.glCompileShader(s);
        return s;
    }
}
