package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: DragData.kt */
/* loaded from: classes9.dex */
public final class ju5 {

    /* renamed from: a  reason: collision with root package name */
    public int f6050a;
    public final String b;
    public final int c;

    public ju5() {
        this(0, null, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ju5)) {
            return false;
        }
        ju5 ju5 = (ju5) obj;
        if (this.f6050a == ju5.f6050a && Intrinsics.areEqual(this.b, ju5.b) && this.c == ju5.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.f6050a) * 31;
        String str = this.b;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return Integer.hashCode(this.c) + ((hashCode + i) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DragData(position=");
        sb.append(this.f6050a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", albumId=");
        return kj1.a(sb, this.c, ')');
    }

    public ju5(int i, String str, int i2) {
        this.f6050a = i;
        this.b = str;
        this.c = i2;
    }
}
