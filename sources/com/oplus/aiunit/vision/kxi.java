package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkResourcesLoadingTemplate.kt */
/* loaded from: classes9.dex */
public final class kxi extends Lambda implements Function0<String> {
    final /* synthetic */ String $styleId;
    final /* synthetic */ mxi this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kxi(String str, mxi mxi) {
        super(0);
        this.$styleId = str;
        this.this$0 = mxi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyStyleJsonResourceDownloadProcess] styleId=" + this.$styleId + ", resType=" + this.this$0.c.c;
    }
}
