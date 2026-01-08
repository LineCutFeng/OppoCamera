package com.oplus.aiunit.vision;

import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IntVec4.kt */
/* loaded from: classes8.dex */
public class k3b {

    /* renamed from: a  reason: collision with root package name */
    public final int[] f6140a;

    public k3b(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "data");
        this.f6140a = iArr;
        if (iArr.length < 4) {
            throw new IllegalArgumentException(iArr + " size must be >= 4");
        }
    }

    public final void a(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "dst");
        int length = iArr.length;
        int[] iArr2 = this.f6140a;
        ArraysKt___ArraysJvmKt.copyInto(iArr2, iArr, 0, 0, Math.min(length, iArr2.length));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k3b)) {
            return false;
        }
        int[] iArr = this.f6140a;
        int i = iArr[0];
        int[] iArr2 = ((k3b) obj).f6140a;
        if (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f6140a;
        return Integer.hashCode(iArr[3]) + l65.a(iArr[2], l65.a(iArr[1], Integer.hashCode(iArr[0]) * 31, 31), 31);
    }

    public String toString() {
        int[] iArr = this.f6140a;
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        StringBuilder a2 = bl2.a("IntVec4(x=", i, ", y=", i2, ", z=");
        a2.append(i3);
        a2.append(", w=");
        a2.append(i4);
        a2.append(")");
        return a2.toString();
    }

    public k3b() {
        this(new int[4]);
    }
}
