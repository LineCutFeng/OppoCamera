package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailInfoViewWrapper.kt */
/* loaded from: classes9.dex */
public final class ge5 extends Lambda implements Function0<String> {
    final /* synthetic */ ae5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ge5(ae5 ae5) {
        super(0);
        this.this$0 = ae5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onCompositionLoaded startFrame=" + this.this$0.k + ",endFrame=" + this.this$0.j + ",totalFrame=" + this.this$0.l;
    }
}
