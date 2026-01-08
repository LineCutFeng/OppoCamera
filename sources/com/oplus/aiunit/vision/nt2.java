package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheAlbumHelper.kt */
/* loaded from: classes8.dex */
public final class nt2 extends Lambda implements Function0<String> {
    final /* synthetic */ int $albumId;
    final /* synthetic */ int $flags;
    final /* synthetic */ Integer $updateCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nt2(int i, int i2, Integer num) {
        super(0);
        this.$albumId = i;
        this.$flags = i2;
        this.$updateCount = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateFlags albumId=" + this.$albumId + " flags=" + this.$flags + " updateCount=" + this.$updateCount;
    }
}
