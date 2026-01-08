package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaceMediaCacheKey.kt */
/* loaded from: classes9.dex */
public final class go7 extends lu2 {

    /* renamed from: a  reason: collision with root package name */
    public final fue f4677a;
    public final long b;
    public final long c;

    public go7(ho7 ho7) {
        Intrinsics.checkNotNullParameter(ho7, "faceItemResourceKey");
        qwb l0 = ho7.f5155a.l0();
        if (l0 != null) {
            fue fue = l0.b;
            Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
            this.f4677a = fue;
            String str = ho7.f5155a.b.b;
            Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
            this.b = Long.parseLong(str);
            this.c = l0.p();
            return;
        }
        throw new IllegalArgumentException("RefItem should not be null for cacheKey created by FaceMediaCacheKey.");
    }
}
