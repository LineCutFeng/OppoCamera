package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkPersonalizedEditVM.kt */
/* loaded from: classes10.dex */
public final class byn extends Lambda implements Function0<String> {
    final /* synthetic */ vxn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public byn(vxn vxn) {
        super(0);
        this.this$0 = vxn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyConfirm] isContentChanged=" + this.this$0.m + ", isFromCamera=" + this.this$0.w;
    }
}
