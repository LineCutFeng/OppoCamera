package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COEResult.kt */
/* loaded from: classes10.dex */
public final class aj2 {

    /* renamed from: a  reason: collision with root package name */
    public final float[] f1950a;
    public final float[] b;

    public aj2() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aj2)) {
            return false;
        }
        aj2 aj2 = (aj2) obj;
        if (Intrinsics.areEqual(this.f1950a, aj2.f1950a) && Intrinsics.areEqual(this.b, aj2.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Arrays.hashCode(this.f1950a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("COEResult(picCenterUV=");
        zd8.a(this.f1950a, sb, ", picSize=");
        sb.append(Arrays.toString(this.b));
        sb.append(')');
        return sb.toString();
    }

    public aj2(int i) {
        float[] fArr = {0.0f, 0.0f};
        float[] fArr2 = {0.0f, 0.0f};
        Intrinsics.checkNotNullParameter(fArr, "picCenterUV");
        Intrinsics.checkNotNullParameter(fArr2, "picSize");
        this.f1950a = fArr;
        this.b = fArr2;
    }
}
