package com.coui.appcompat.math;

/* loaded from: classes5.dex */
public class COUIMathUtils {
    public static int floorDiv(int i, int i2) {
        int i3 = i / i2;
        if ((i ^ i2) >= 0 || i2 * i3 == i) {
            return i3;
        }
        return i3 - 1;
    }

    public static int floorMod(int i, int i2) {
        return i - (floorDiv(i, i2) * i2);
    }
}
