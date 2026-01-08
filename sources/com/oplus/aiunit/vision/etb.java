package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContentFactory.kt */
/* loaded from: classes8.dex */
public final class etb {

    /* renamed from: a  reason: collision with root package name */
    public final float f3837a;
    public final tpm b;
    public final boolean c;

    public etb() {
        this((tpm) null, false, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof etb)) {
            return false;
        }
        etb etb = (etb) obj;
        if (Float.compare(this.f3837a, etb.f3837a) == 0 && Intrinsics.areEqual(this.b, etb.b) && this.c == etb.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Float.hashCode(this.f3837a) * 31;
        tpm tpm = this.b;
        if (tpm == null) {
            i = 0;
        } else {
            i = tpm.hashCode();
        }
        return Boolean.hashCode(this.c) + ((hashCode + i) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoaderOptions(inBlurRadius=");
        sb.append(this.f3837a);
        sb.append(", transformConfig=");
        sb.append(this.b);
        sb.append(", isSupportQuickHdrTransition=");
        return lg2.c(sb, this.c, ')');
    }

    public etb(float f, tpm tpm, boolean z) {
        this.f3837a = f;
        this.b = tpm;
        this.c = z;
    }

    public /* synthetic */ etb(tpm tpm, boolean z, int i) {
        this(0.0f, (i & 2) != 0 ? null : tpm, (i & 4) != 0 ? false : z);
    }
}
