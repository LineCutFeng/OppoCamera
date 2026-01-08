package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BurstCacheService.kt */
/* loaded from: classes8.dex */
public final class yg2 extends Lambda implements Function0<String> {
    final /* synthetic */ Exception $e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yg2(Exception exc) {
        super(0);
        this.$e = exc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[decodeFromExif] e: " + this.$e;
    }
}
