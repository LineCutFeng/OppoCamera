package com.oplus.aiunit.vision;

import android.content.Intent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoToOcrScannerOperation.kt */
/* loaded from: classes8.dex */
public final class d1h extends Lambda implements Function0<String> {
    final /* synthetic */ Intent $intent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d1h(Intent intent) {
        super(0);
        this.$intent = intent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[startOrcScanner], startActivity intent=" + this.$intent;
    }
}
