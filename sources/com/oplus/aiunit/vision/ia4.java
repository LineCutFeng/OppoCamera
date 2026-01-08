package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageFloatActionBarViewModel.kt */
/* loaded from: classes8.dex */
public final class ia4 extends Lambda implements Function0<String> {
    final /* synthetic */ pa4 $downloadState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ia4(pa4 pa4) {
        super(0);
        this.$downloadState = pa4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onPopoutModelDownloadProgressChanged: " + this.$downloadState.f8403a;
    }
}
