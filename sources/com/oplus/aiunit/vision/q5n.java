package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.qyc;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Asset.kt */
/* loaded from: classes8.dex */
public final class q5n implements b71 {

    /* renamed from: a  reason: collision with root package name */
    public final String f8818a;
    public final qyc.a b = qyc.a.f9213a;

    public q5n(String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        this.f8818a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof q5n) && Intrinsics.areEqual(this.f8818a, ((q5n) obj).f8818a)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.b71
    public final qyc getMetadata() {
        return this.b;
    }

    public final int hashCode() {
        return this.f8818a.hashCode();
    }

    public final String toString() {
        return vdo.a(new StringBuilder("UnresolvedAsset(path="), this.f8818a, ")");
    }

    @Override // com.oplus.aiunit.vision.b71
    public final void destroy() {
    }
}
