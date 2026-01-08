package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OlivePreviewController.kt */
/* loaded from: classes10.dex */
public final class e1e extends Lambda implements Function0<String> {
    final /* synthetic */ long $coverTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e1e(long j) {
        super(0);
        this.$coverTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[initSourceMetaData] coverTime is within the interpolation frame range : " + this.$coverTime;
    }
}
