package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SessionConfig.kt */
/* loaded from: classes9.dex */
public final class dme {

    /* renamed from: a  reason: collision with root package name */
    public final wh1 f3334a;
    public final float b;
    public final IAvSink c;

    public dme(wh1 wh1, float f, IAvSink iAvSink) {
        Intrinsics.checkNotNullParameter(wh1, "resolution");
        Intrinsics.checkNotNullParameter(iAvSink, "sink");
        this.f3334a = wh1;
        this.b = f;
        this.c = iAvSink;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dme)) {
            return false;
        }
        dme dme = (dme) obj;
        if (Intrinsics.areEqual(this.f3334a, dme.f3334a) && Float.compare(this.b, dme.b) == 0 && Intrinsics.areEqual(this.c, dme.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ym4.a(this.b, this.f3334a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "OutputConfig(resolution=" + this.f3334a + ", fps=" + this.b + ", sink=" + this.c + ')';
    }
}
