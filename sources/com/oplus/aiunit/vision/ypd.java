package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: OlivePhotoStack.kt */
/* loaded from: classes10.dex */
public final class ypd {

    /* renamed from: a  reason: collision with root package name */
    public final npd f12659a;
    public final Long b;

    public ypd(npd npd, Long l) {
        this.f12659a = npd;
        this.b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ypd)) {
            return false;
        }
        ypd ypd = (ypd) obj;
        if (Intrinsics.areEqual(this.f12659a, ypd.f12659a) && Intrinsics.areEqual(this.b, ypd.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        npd npd = this.f12659a;
        if (npd == null) {
            i = 0;
        } else {
            i = npd.hashCode();
        }
        int i3 = i * 31;
        Long l = this.b;
        if (l != null) {
            i2 = l.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "OLiveSaveEntry(olivePhoto=" + this.f12659a + ", coverTimeMs=" + this.b + ')';
    }
}
