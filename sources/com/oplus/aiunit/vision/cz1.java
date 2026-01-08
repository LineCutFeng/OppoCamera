package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BasicToneInfoStruct.kt */
/* loaded from: classes9.dex */
public final class cz1 {

    /* renamed from: a  reason: collision with root package name */
    public final float f3052a;
    public final boolean b;
    public float[] c;
    public final float d;
    public final float e;
    public final int f;
    public final boolean g;

    public cz1(float f, boolean z, float[] fArr, float f2, float f3, int i, boolean z2) {
        this.f3052a = f;
        this.b = z;
        this.c = fArr;
        this.d = f2;
        this.e = f3;
        this.f = i;
        this.g = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cz1)) {
            return false;
        }
        cz1 cz1 = (cz1) obj;
        if (Float.compare(this.f3052a, cz1.f3052a) == 0 && this.b == cz1.b && Intrinsics.areEqual(this.c, cz1.c) && Float.compare(this.d, cz1.d) == 0 && Float.compare(this.e, cz1.e) == 0 && this.f == cz1.f && this.g == cz1.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = rd5.a(this.b, Float.hashCode(this.f3052a) * 31, 31);
        float[] fArr = this.c;
        if (fArr == null) {
            i = 0;
        } else {
            i = Arrays.hashCode(fArr);
        }
        return Boolean.hashCode(this.g) + l65.a(this.f, ym4.a(this.e, ym4.a(this.d, (a2 + i) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BasicToneInfo(version=");
        sb.append(this.f3052a);
        sb.append(", vigEnable=");
        sb.append(this.b);
        sb.append(", ditherTable=");
        zd8.a(this.c, sb, ", str=");
        sb.append(this.d);
        sb.append(", dvig=");
        sb.append(this.e);
        sb.append(", maxValueIn=");
        sb.append(this.f);
        sb.append(", tuneLutEnable=");
        return lg2.c(sb, this.g, ')');
    }
}
