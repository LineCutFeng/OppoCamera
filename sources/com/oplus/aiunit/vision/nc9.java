package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;

/* compiled from: IGroupPhotoAbility.kt */
/* loaded from: classes9.dex */
public final class nc9 {

    /* renamed from: a  reason: collision with root package name */
    public int f7534a;
    public int b;

    public nc9() {
        this(-1, -1);
    }

    public final boolean a() {
        if (c() || b()) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        if (this.b == 1) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        if (this.f7534a == 1) {
            return true;
        }
        return false;
    }

    public final void d(nc9 nc9) {
        Intrinsics.checkNotNullParameter(nc9, "dstState");
        this.f7534a = nc9.f7534a;
        this.b = nc9.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nc9)) {
            return false;
        }
        nc9 nc9 = (nc9) obj;
        if (nc9.b == this.b && nc9.f7534a == this.f7534a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f7534a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<resolutionState=");
        sb.append(this.f7534a);
        sb.append(", expressionState=");
        return kj1.a(sb, this.b, Typography.greater);
    }

    public nc9(int i, int i2) {
        this.f7534a = i;
        this.b = i2;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public nc9(nc9 nc9) {
        this(nc9.f7534a, nc9.b);
        Intrinsics.checkNotNullParameter(nc9, "origin");
    }
}
