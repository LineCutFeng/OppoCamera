package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveContentDrawableRequester.kt */
/* loaded from: classes9.dex */
public final class sod extends Lambda implements Function0<String> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ bv2 $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sod(qlc qlc, bv2 bv2) {
        super(0);
        this.$mediaItem = qlc;
        this.$result = bv2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[trySaveToCache] save to cache failed, id: ");
        sb.append(this.$mediaItem.z());
        sb.append(", result code: ");
        bv2 bv2 = this.$result;
        sb.append(bv2 != null ? bv2.f2537a : null);
        return sb.toString();
    }
}
