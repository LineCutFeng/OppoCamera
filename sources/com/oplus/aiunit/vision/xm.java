package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsGalleryMediaBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class xm extends Lambda implements Function0<String> {
    final /* synthetic */ lu2 $cacheKey;
    final /* synthetic */ zu2 $cacheOptions;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xm(lu2 lu2, zu2 zu2) {
        super(0);
        this.$cacheKey = lu2;
        this.$cacheOptions = zu2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[saveBitmapToCache] cacheKey:" + this.$cacheKey + " cacheOptions:" + this.$cacheOptions;
    }
}
