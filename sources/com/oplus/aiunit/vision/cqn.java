package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkDownloadAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class cqn extends Lambda implements Function0<String> {
    final /* synthetic */ ypn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cqn(ypn ypn) {
        super(0);
        this.this$0 = ypn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[downloadMetadata] areaCode: " + this.this$0.d;
    }
}
