package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailCache.kt */
/* loaded from: classes9.dex */
public final class d5m extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isCacheSuccess;
    final /* synthetic */ lu2 $key;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d5m(boolean z, lu2 lu2) {
        super(0);
        this.$isCacheSuccess = z;
        this.$key = lu2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[putBitmap] put disk cache, isCacheSuccess=" + this.$isCacheSuccess + ", key=" + this.$key;
    }
}
