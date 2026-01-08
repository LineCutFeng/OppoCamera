package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionScanner.kt */
/* loaded from: classes9.dex */
public final class u33 extends Lambda implements Function0<String> {
    final /* synthetic */ long $processCaptionsTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u33(long j) {
        super(0);
        this.$processCaptionsTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("convertImageToVector, processImageText cost time:");
        long j = this.$processCaptionsTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
