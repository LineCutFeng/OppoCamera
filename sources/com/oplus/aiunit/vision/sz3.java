package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class sz3 extends Lambda implements Function0<String> {
    final /* synthetic */ xh7 $options;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sz3(xh7 xh7) {
        super(0);
        this.$options = xh7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Uri uri = this.$options.k;
        return "[combineLivePhoto][exporting]  Unsupported uri: " + uri + ", scheme support: file content";
    }
}
