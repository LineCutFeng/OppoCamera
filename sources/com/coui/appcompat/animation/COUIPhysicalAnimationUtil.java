package com.coui.appcompat.animation;

/* loaded from: classes5.dex */
public class COUIPhysicalAnimationUtil {
    private static final float FLOAT_NUM_ONE = 1.0f;
    private static final float INT_NUM_FIVE = 5.0f;
    private static final float INT_NUM_ONE = 1.0f;
    private static final float INT_NUM_THREE = 3.0f;
    private static final float INT_NUM_TWO = 2.0f;
    private static final float OVERFLING_MAX_DISTANCE_FACTOR = 0.9f;
    private static final float OVERFLING_MAX_DISTANCE_SCREEN_FACTOR = 0.3731f;
    private static final float OVERFLING_TANH_FACTOR = 2.5f;
    private static final float OVERFLING_TANH_PARAM_FACTOR = 1.5f;

    public static int calcOverFlingDecelerateDist(int i, int i2, int i3) {
        float f = ((float) i3) * OVERFLING_MAX_DISTANCE_SCREEN_FACTOR;
        return i + ((int) (((double) (((float) i2) * f)) / Math.sqrt((double) ((f * f) + ((float) (i2 * i2))))));
    }

    public static int calcRealOverScrollDist(int i, int i2, int i3) {
        return (int) ((((1.0f - Math.min((((float) Math.abs(i2)) * 1.0f) / ((float) i3), 1.0f)) * ((float) i)) / INT_NUM_FIVE) * 2.0f);
    }
}
