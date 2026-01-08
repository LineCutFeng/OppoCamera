package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SessionConfig.kt */
/* loaded from: classes9.dex */
public final class nth {

    /* renamed from: a  reason: collision with root package name */
    public final wh1 f7766a;
    public final float b;
    public final IAvSink c;

    public nth(wh1 wh1, float f, IAvSink iAvSink) {
        Intrinsics.checkNotNullParameter(wh1, "resolution");
        Intrinsics.checkNotNullParameter(iAvSink, "sink");
        this.f7766a = wh1;
        this.b = f;
        this.c = iAvSink;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nth)) {
            return false;
        }
        nth nth = (nth) obj;
        if (Intrinsics.areEqual(this.f7766a, nth.f7766a) && Float.compare(this.b, nth.b) == 0 && Intrinsics.areEqual(this.c, nth.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ym4.a(this.b, this.f7766a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "PreviewConfig(resolution=" + this.f7766a + ", fps=" + this.b + ", sink=" + this.c + ')';
    }
}
