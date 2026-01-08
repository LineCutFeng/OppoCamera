package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecoverPreviewManager.kt */
/* loaded from: classes10.dex */
public final class shi extends Lambda implements Function0<String> {
    final /* synthetic */ int $audioCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public shi(int i) {
        super(0);
        this.$audioCount = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[fillOliveVideoRecord] audioCount=" + this.$audioCount;
    }
}
