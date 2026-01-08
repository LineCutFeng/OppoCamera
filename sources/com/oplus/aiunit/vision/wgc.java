package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Random;

/* compiled from: MathUtils.kt */
/* loaded from: classes6.dex */
public final class wgc {

    /* renamed from: a  reason: collision with root package name */
    public static final Random f11682a = new Random();

    public static jqa a(List list) {
        if (list.isEmpty()) {
            return null;
        }
        int size = list.size();
        int[][] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = new int[2];
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            int weight = ((jqa) list.get(i3)).weight();
            if (weight < 0) {
                weight = 0;
            }
            i2 += weight;
            int[] iArr2 = iArr[i3];
            iArr2[0] = i3;
            iArr2[1] = i2;
        }
        int nextInt = new Random().nextInt(i2 + 1);
        for (int i4 = 0; i4 < size; i4++) {
            int[] iArr3 = iArr[i4];
            if (nextInt <= iArr3[1]) {
                return (jqa) list.get(iArr3[0]);
            }
        }
        return (jqa) list.get(0);
    }
}
