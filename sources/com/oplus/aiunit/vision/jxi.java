package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkResourcesLoadingTemplate.kt */
/* loaded from: classes9.dex */
public final class jxi extends Lambda implements Function0<String> {
    final /* synthetic */ int $currentProgress;
    final /* synthetic */ String $styleId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jxi(String str, int i) {
        super(0);
        this.$styleId = str;
        this.$currentProgress = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyStyleJsonResourceDownloadProcess] styleId=" + this.$styleId + ", progress=" + this.$currentProgress;
    }
}
