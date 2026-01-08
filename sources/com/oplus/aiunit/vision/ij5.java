package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: DiffedPhotoFocusHint.kt */
/* loaded from: classes7.dex */
public final class ij5 {

    /* renamed from: a  reason: collision with root package name */
    public final asf f5518a;
    public final asf b;

    public ij5() {
        this(null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ij5)) {
            return false;
        }
        ij5 ij5 = (ij5) obj;
        if (Intrinsics.areEqual(this.f5518a, ij5.f5518a) && Intrinsics.areEqual(this.b, ij5.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        asf asf = this.f5518a;
        if (asf == null) {
            i = 0;
        } else {
            i = asf.hashCode();
        }
        int i3 = i * 31;
        asf asf2 = this.b;
        if (asf2 != null) {
            i2 = asf2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "DiffedPhotoFocusHint(oldPhotoFocusHint=" + this.f5518a + ", newPhotoFocusHint=" + this.b + ')';
    }

    public ij5(asf asf, asf asf2) {
        this.f5518a = asf;
        this.b = asf2;
    }
}
