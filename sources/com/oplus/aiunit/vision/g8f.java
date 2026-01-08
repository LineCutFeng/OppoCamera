package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class g8f extends Lambda implements Function0<String> {
    final /* synthetic */ String $reason;
    final /* synthetic */ boolean $reset;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g8f(String str, boolean z) {
        super(0);
        this.$reason = str;
        this.$reset = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<closeHdrImageSession> reason=" + this.$reason + " reset=" + this.$reset;
    }
}
