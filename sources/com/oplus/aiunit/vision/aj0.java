package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetReloadTask.kt */
/* loaded from: classes8.dex */
public final class aj0 extends Lambda implements Function0<String> {
    final /* synthetic */ StringBuilder $debugLog;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aj0(StringBuilder sb) {
        super(0);
        this.$debugLog = sb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadingReloadInfo. " + ((Object) this.$debugLog);
    }
}
