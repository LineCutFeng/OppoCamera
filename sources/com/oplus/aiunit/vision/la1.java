package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifContentFactory.kt */
/* loaded from: classes10.dex */
public final class la1 extends Lambda implements Function0<String> {
    final /* synthetic */ long $timeMs;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public la1(long j) {
        super(0);
        this.$timeMs = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[startLoadBitmap] startLoad for " + this.$timeMs;
    }
}
