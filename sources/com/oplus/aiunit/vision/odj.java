package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimationScrollerParameter.kt */
/* loaded from: classes10.dex */
public final class odj {

    /* renamed from: a  reason: collision with root package name */
    public final dhj f8000a;
    public final dhj b;
    public final dhj c;

    public odj(dhj dhj, dhj dhj2, dhj dhj3) {
        Intrinsics.checkNotNullParameter(dhj, "scaleParameter");
        Intrinsics.checkNotNullParameter(dhj2, "translateParameter");
        Intrinsics.checkNotNullParameter(dhj3, "rotateParameter");
        this.f8000a = dhj;
        this.b = dhj2;
        this.c = dhj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof odj)) {
            return false;
        }
        odj odj = (odj) obj;
        if (Intrinsics.areEqual(this.f8000a, odj.f8000a) && Intrinsics.areEqual(this.b, odj.b) && Intrinsics.areEqual(this.c, odj.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (this.f8000a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ScaleRotateParameter(scaleParameter=" + this.f8000a + ", translateParameter=" + this.b + ", rotateParameter=" + this.c + ')';
    }
}
