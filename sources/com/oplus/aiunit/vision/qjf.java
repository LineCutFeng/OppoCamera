package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pjf;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContentLoadingRateLimiter.kt */
/* loaded from: classes7.dex */
public final class qjf extends Lambda implements Function0<String> {
    final /* synthetic */ pjf.e $other;
    final /* synthetic */ pjf.e this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qjf(pjf.e eVar, pjf.e eVar2) {
        super(0);
        this.this$0 = eVar;
        this.$other = eVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[compareOtherPriority]Invalid compare , this.priority = " + this.this$0.b() + " , other.priority = " + this.$other.b();
    }
}
