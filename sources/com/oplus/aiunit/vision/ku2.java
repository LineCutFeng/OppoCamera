package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: CacheHittingRate.kt */
/* loaded from: classes9.dex */
public final class ku2 {

    /* renamed from: a  reason: collision with root package name */
    public final o7a f6472a;
    public final o7a b;

    public ku2(o7a o7a, o7a o7a2) {
        Intrinsics.checkNotNullParameter(o7a, "ramCache");
        Intrinsics.checkNotNullParameter(o7a2, "diskCache");
        this.f6472a = o7a;
        this.b = o7a2;
    }

    public final String toString() {
        return "CacheHittingRate(normalCacheHittingRate=0.0, corruptedCacheHittingRate=0.0, ramNormalCacheHittingRate=0.0, ramCorruptedCacheHittingRate=0.0, diskNormalCacheHittingRate=0.0, diskCorruptedCacheHittingRate=0.0)";
    }
}
