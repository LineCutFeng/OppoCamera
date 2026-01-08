package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IOliveVideoEngine.kt */
/* loaded from: classes10.dex */
public final class v3e {

    /* renamed from: a  reason: collision with root package name */
    public final HdrTransformData f11087a;
    public final boolean b;
    public final boolean c;
    public final Function0<Float> d;

    public v3e() {
        throw null;
    }

    public v3e(HdrTransformData hdrTransformData) {
        u3e u3e = u3e.INSTANCE;
        Intrinsics.checkNotNullParameter(u3e, "hdrSdrRatioFunc");
        this.f11087a = hdrTransformData;
        this.b = true;
        this.c = true;
        this.d = u3e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v3e)) {
            return false;
        }
        v3e v3e = (v3e) obj;
        if (Intrinsics.areEqual(this.f11087a, v3e.f11087a) && this.b == v3e.b && this.c == v3e.c && Intrinsics.areEqual(this.d, v3e.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        HdrTransformData hdrTransformData = this.f11087a;
        if (hdrTransformData == null) {
            i = 0;
        } else {
            i = hdrTransformData.hashCode();
        }
        return this.d.hashCode() + rd5.a(this.c, rd5.a(this.b, i * 31, 31), 31);
    }

    public final String toString() {
        return "OliveTransformConfig(hdrTransformData=" + this.f11087a + ", needFXTransformToSdr=" + this.b + ", forceSdr=" + this.c + ", hdrSdrRatioFunc=" + this.d + ')';
    }
}
