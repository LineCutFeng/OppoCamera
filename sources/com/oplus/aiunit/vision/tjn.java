package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoTransformConfig.kt */
/* loaded from: classes10.dex */
public final class tjn {

    /* renamed from: a  reason: collision with root package name */
    public final HdrTransformData f10387a;
    public final boolean b;
    public final Function0<Float> c;

    public tjn() {
        throw null;
    }

    public tjn(HdrTransformData hdrTransformData, hdn hdn) {
        Intrinsics.checkNotNullParameter(hdn, "hdrSdrRatioFunc");
        this.f10387a = hdrTransformData;
        this.b = false;
        this.c = hdn;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tjn)) {
            return false;
        }
        tjn tjn = (tjn) obj;
        if (Intrinsics.areEqual(this.f10387a, tjn.f10387a) && this.b == tjn.b && Intrinsics.areEqual(this.c, tjn.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        HdrTransformData hdrTransformData = this.f10387a;
        if (hdrTransformData == null) {
            i = 0;
        } else {
            i = hdrTransformData.hashCode();
        }
        return this.c.hashCode() + rd5.a(this.b, i * 31, 31);
    }

    public final String toString() {
        return "VideoTransformConfig(hdrTransformData=" + this.f10387a + ", forceSdr=" + this.b + ", hdrSdrRatioFunc=" + this.c + ')';
    }
}
