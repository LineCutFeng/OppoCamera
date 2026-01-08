package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class ahf extends Lambda implements Function0<String> {
    final /* synthetic */ fvm $transitionPreviewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ahf(fvm fvm) {
        super(0);
        this.$transitionPreviewData = fvm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[launchEnterTransitionIfReady] emit event: transitionPreviewData=" + this.$transitionPreviewData;
    }
}
