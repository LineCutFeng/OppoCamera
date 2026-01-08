package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: IGroupPhotoAbility.kt */
/* loaded from: classes9.dex */
public final class fb9 {

    /* renamed from: a  reason: collision with root package name */
    public final float f4063a;
    public final boolean b;
    public final String c;

    public fb9(float f, String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "deviceName");
        this.f4063a = f;
        this.b = z;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fb9)) {
            return false;
        }
        fb9 fb9 = (fb9) obj;
        if (Float.compare(this.f4063a, fb9.f4063a) == 0 && this.b == fb9.b && Intrinsics.areEqual(this.c, fb9.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + rd5.a(this.b, Float.hashCode(this.f4063a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GroupPhotoDeviceInfo(version=");
        sb.append(this.f4063a);
        sb.append(", isFront=");
        sb.append(this.b);
        sb.append(", deviceName=");
        return q15.a(sb, this.c, ')');
    }
}
