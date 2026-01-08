package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class n8 extends Lambda implements Function0<String> {
    final /* synthetic */ u6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n8(u6 u6Var) {
        super(0);
        this.this$0 = u6Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "setPreviewDisplayRectF  previewDisplayRectF: " + this.this$0.v;
    }
}
