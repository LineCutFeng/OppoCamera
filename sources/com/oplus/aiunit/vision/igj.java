package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: ScreenNailCache.kt */
/* loaded from: classes9.dex */
public final class igj extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.BooleanRef $isCacheSuccess;
    final /* synthetic */ lu2 $key;
    final /* synthetic */ gic $mediaCacheKey;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public igj(Ref.BooleanRef booleanRef, lu2 lu2, gic gic) {
        super(0);
        this.$isCacheSuccess = booleanRef;
        this.$key = lu2;
        this.$mediaCacheKey = gic;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[putBitmap] put mem cache, isCacheSuccess=" + this.$isCacheSuccess.element + ", key=" + this.$key + ", realKey:" + this.$mediaCacheKey.b();
    }
}
