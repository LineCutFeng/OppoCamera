package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: EngineFeatureChecker.kt */
/* loaded from: classes4.dex */
public final class k51 {

    /* renamed from: a  reason: collision with root package name */
    public final String f6153a;
    public final long b;

    public k51(String str, long j) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        this.f6153a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k51)) {
            return false;
        }
        k51 k51 = (k51) obj;
        if (Intrinsics.areEqual(this.f6153a, k51.f6153a) && this.b == k51.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f6153a.hashCode() * 31);
    }

    public final String toString() {
        return "AppVersionCheckInfo(packageName=" + this.f6153a + ", targetVersionCode=" + this.b + ")";
    }
}
