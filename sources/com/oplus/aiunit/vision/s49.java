package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisSpecificationChecker.kt */
/* loaded from: classes8.dex */
public final class s49 extends Lambda implements Function0<String> {
    final /* synthetic */ long $checkOliveVideoCost;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s49(long j) {
        super(0);
        this.$checkOliveVideoCost = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return tmc.a(new StringBuilder("[checkOliveVideo] cost time "), this.$checkOliveVideoCost, " ms");
    }
}
