package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageExportViewModel.kt */
/* loaded from: classes8.dex */
public final class b94 extends Lambda implements Function0<String> {
    final /* synthetic */ bw7 $fileResponse;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b94(bw7 bw7) {
        super(0);
        this.$fileResponse = bw7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getExportDestination] newFileResponse.uri:" + this.$fileResponse.c;
    }
}
