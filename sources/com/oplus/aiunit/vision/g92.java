package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BooleanVec4.kt */
@SourceDebugExtension({"SMAP\nBooleanVec4.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BooleanVec4.kt\ncom/oplus/gallery/cobox/math3d/arithmetic/BooleanVec4\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n"})
/* loaded from: classes8.dex */
public class g92 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean[] f4474a;

    public g92(boolean[] zArr) {
        Intrinsics.checkNotNullParameter(zArr, "data");
        this.f4474a = zArr;
        if (zArr.length < 4) {
            throw new IllegalArgumentException(zArr + " size must be >= 4");
        }
    }

    public final void a(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "dst");
        int length = iArr.length;
        boolean[] zArr = this.f4474a;
        int min = Math.min(length, zArr.length);
        for (int i = 0; i < min; i++) {
            iArr[i] = zArr[i] ? 1 : 0;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g92)) {
            return false;
        }
        boolean[] zArr = this.f4474a;
        boolean z = zArr[0];
        boolean[] zArr2 = ((g92) obj).f4474a;
        if (z == zArr2[0] && zArr[1] == zArr2[1] && zArr[2] == zArr2[2] && zArr[3] == zArr2[3]) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        boolean[] zArr = this.f4474a;
        return Boolean.hashCode(zArr[3]) + rd5.a(zArr[2], rd5.a(zArr[1], Boolean.hashCode(zArr[0]) * 31, 31), 31);
    }

    public String toString() {
        boolean[] zArr = this.f4474a;
        boolean z = zArr[0];
        boolean z2 = zArr[1];
        boolean z3 = zArr[2];
        boolean z4 = zArr[3];
        StringBuilder b = nx9.b("BooleanVec4(x=", z, ", y=", z2, ", z=");
        b.append(z3);
        b.append(", w=");
        b.append(z4);
        b.append(")");
        return b.toString();
    }

    public g92() {
        this(new boolean[4]);
    }
}
