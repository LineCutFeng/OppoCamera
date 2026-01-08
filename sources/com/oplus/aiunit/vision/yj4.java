package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.qyc;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Asset.kt */
/* loaded from: classes8.dex */
public final class yj4 implements b71 {

    /* renamed from: a  reason: collision with root package name */
    public final wj4 f12573a;
    public final qyc.a b = qyc.a.f9213a;

    public yj4(wj4 wj4) {
        Intrinsics.checkNotNullParameter(wj4, "color");
        this.f12573a = wj4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof yj4) && Intrinsics.areEqual(this.f12573a, ((yj4) obj).f12573a)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.b71
    public final qyc getMetadata() {
        return this.b;
    }

    public final int hashCode() {
        return this.f12573a.hashCode();
    }

    public final String toString() {
        return "ColorAsset(color=" + this.f12573a + ")";
    }

    @Override // com.oplus.aiunit.vision.b71
    public final void destroy() {
    }
}
