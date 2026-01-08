package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AvTrackCompositor.kt */
/* loaded from: classes9.dex */
public final class ri1 extends Lambda implements Function0<String> {
    final /* synthetic */ int $requestCode;
    final /* synthetic */ String $sinkDescriptionKey;
    final /* synthetic */ oi1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ri1(oi1 oi1, int i, String str) {
        super(0);
        this.this$0 = oi1;
        this.$requestCode = i;
        this.$sinkDescriptionKey = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[observeTrackTopologyChanging], sessionName = " + this.this$0.d.f8285a + ", requestCode = " + this.$requestCode + ", sinkDescriptionKey = " + this.$sinkDescriptionKey;
    }
}
