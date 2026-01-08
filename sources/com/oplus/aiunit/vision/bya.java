package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageSpecChecker.kt */
/* loaded from: classes11.dex */
public final class bya extends Lambda implements Function0<String> {
    final /* synthetic */ long $totalPixels;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bya(long j) {
        super(0);
        this.$totalPixels = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return tmc.a(new StringBuilder("[checkTotalPixels] total pixels exceed limit: "), this.$totalPixels, " > 196000000");
    }
}
