package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class v14 extends Lambda implements Function0<String> {
    final /* synthetic */ m71 $assetManager;
    final /* synthetic */ lz3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v14(lz3 lz3, m71 m71) {
        super(0);
        this.this$0 = lz3;
        this.$assetManager = m71;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        lz3 lz3 = this.this$0;
        m71 m71 = this.$assetManager;
        lz3.getClass();
        boolean z = m71.J0().g() && m71.W().g();
        return "[tryConfigExportIfNeed][exporting] assetManager.isAllAssetReady=" + z + " return";
    }
}
