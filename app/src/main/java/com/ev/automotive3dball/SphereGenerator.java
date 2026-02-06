package com.ev.automotive3dball;

import java.util.ArrayList;

public class SphereGenerator {

    public static float[] generate(int stacks, int slices) {
        ArrayList<Float> list = new ArrayList<>();

        for (int i = 0; i < stacks; i++) {
            double lat0 = Math.PI * (-0.5 + (double) i / stacks);
            double lat1 = Math.PI * (-0.5 + (double) (i + 1) / stacks);

            double z0 = Math.sin(lat0);
            double zr0 = Math.cos(lat0);

            double z1 = Math.sin(lat1);
            double zr1 = Math.cos(lat1);

            for (int j = 0; j < slices; j++) {
                double lng0 = 2 * Math.PI * j / slices;
                double lng1 = 2 * Math.PI * (j + 1) / slices;

                add(list, zr0 * Math.cos(lng0), z0, zr0 * Math.sin(lng0));
                add(list, zr1 * Math.cos(lng0), z1, zr1 * Math.sin(lng0));
                add(list, zr1 * Math.cos(lng1), z1, zr1 * Math.sin(lng1));

                add(list, zr0 * Math.cos(lng0), z0, zr0 * Math.sin(lng0));
                add(list, zr1 * Math.cos(lng1), z1, zr1 * Math.sin(lng1));
                add(list, zr0 * Math.cos(lng1), z0, zr0 * Math.sin(lng1));
            }
        }

        float[] arr = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i);
        }
        return arr;
    }

    private static void add(ArrayList<Float> list, double x, double y, double z) {
        list.add((float) x);
        list.add((float) y);
        list.add((float) z);

        list.add((float) Math.abs(x));
        list.add((float) Math.abs(y));
        list.add((float) Math.abs(z));
    }
}
