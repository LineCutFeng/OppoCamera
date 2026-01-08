package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BasicToneInfoStruct.kt */
/* loaded from: classes9.dex */
public final class hz1 {

    /* renamed from: a  reason: collision with root package name */
    public final cz1 f5282a;
    public final float[] b;
    public final byte[] c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    public hz1(cz1 cz1, float[] fArr, byte[] bArr, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(cz1, "basicToneInfo");
        this.f5282a = cz1;
        this.b = fArr;
        this.c = bArr;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hz1)) {
            return false;
        }
        hz1 hz1 = (hz1) obj;
        if (Intrinsics.areEqual(this.f5282a, hz1.f5282a) && Intrinsics.areEqual(this.b, hz1.b) && Intrinsics.areEqual(this.c, hz1.c) && this.d == hz1.d && this.e == hz1.e && this.f == hz1.f && this.g == hz1.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f5282a.hashCode() * 31;
        int i2 = 0;
        float[] fArr = this.b;
        if (fArr == null) {
            i = 0;
        } else {
            i = Arrays.hashCode(fArr);
        }
        int i3 = (hashCode + i) * 31;
        byte[] bArr = this.c;
        if (bArr != null) {
            i2 = Arrays.hashCode(bArr);
        }
        return Integer.hashCode(this.g) + l65.a(this.f, l65.a(this.e, l65.a(this.d, (i3 + i2) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BasicToneSource(basicToneInfo=");
        sb.append(this.f5282a);
        sb.append(", vigTable=");
        zd8.a(this.b, sb, ", lmtLutTable=");
        tb.b(this.c, sb, ", ditherTableWidth=");
        sb.append(this.d);
        sb.append(", ditherTableHeight=");
        sb.append(this.e);
        sb.append(", vigTableWidth=");
        sb.append(this.f);
        sb.append(", vigTableHeight=");
        return kj1.a(sb, this.g, ')');
    }
}
