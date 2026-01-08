package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumDataOperationProcessor.kt */
/* loaded from: classes9.dex */
public final class if0 extends Lambda implements Function0<String> {
    final /* synthetic */ bf0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public if0(bf0 bf0) {
        super(0);
        this.this$0 = bf0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "resetTime:" + this.this$0.t + ' ' + this.this$0.u + ' ' + this.this$0.v;
    }
}
