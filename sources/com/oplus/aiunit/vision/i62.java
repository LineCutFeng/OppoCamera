package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;

/* compiled from: BlockAnimator.kt */
/* loaded from: classes10.dex */
public final class i62 extends wii {
    public final glb k;
    public int l;
    public int m;
    public final int[] n;
    public final int[] o;
    public final int[] p;

    public i62(glb glb) {
        Intrinsics.checkNotNullParameter(glb, "layoutConfig");
        this.k = glb;
        int i = glb.c + 1;
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = 0;
        }
        this.n = iArr;
        int i3 = this.k.c + 1;
        int[] iArr2 = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            iArr2[i4] = 0;
        }
        this.o = iArr2;
        int i5 = this.k.c + 1;
        int[] iArr3 = new int[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            iArr3[i6] = 0;
        }
        this.p = iArr3;
        IntRange.Companion.getEMPTY();
    }

    public final int e() {
        int i = this.l;
        return MathKt.roundToInt((((float) (this.m - i)) * this.f11710a) + ((float) i));
    }

    public final int[] f() {
        int[] iArr = this.p;
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            int i3 = this.n[i];
            iArr[i] = MathKt.roundToInt((((float) (this.o[i] - i3)) * this.f11710a) + ((float) i3));
        }
        return iArr;
    }
}
