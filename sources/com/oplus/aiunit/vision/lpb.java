package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSCacheManager.kt */
/* loaded from: classes8.dex */
public final class lpb extends Lambda implements Function0<String> {
    final /* synthetic */ Size $baseResSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lpb(Size size) {
        super(0);
        this.$baseResSize = size;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getResultFromDiskCache] failed: no data in cache, size=" + this.$baseResSize;
    }
}
