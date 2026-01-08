package com.oplus.aiunit.vision;

import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveFrameFillerChecker.kt */
/* loaded from: classes8.dex */
public final class b0e extends Lambda implements Function0<Pair<? extends Long, ? extends Long>> {
    final /* synthetic */ uvb $localImage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b0e(uvb uvb) {
        super(0);
        this.$localImage = uvb;
    }

    /* Return type fixed from 'kotlin.Pair<java.lang.Long, java.lang.Long>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final Pair<? extends Long, ? extends Long> invoke() {
        String str = this.$localImage.j;
        Intrinsics.checkNotNullExpressionValue(str, "getFilePath(...)");
        return yqd.c(str);
    }
}
