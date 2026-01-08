package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEditVM.kt */
/* loaded from: classes10.dex */
public final class kdn extends Lambda implements Function0<Unit> {
    final /* synthetic */ cdn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kdn(cdn cdn) {
        super(0);
        this.this$0 = cdn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (this.this$0.o) {
            kg8.b("VideoEditVM", 3, "[toggleVideoPlay]  needWaitVideoTexture true");
        } else {
            han.e(this.this$0.c, "PreviewVM/ShowOliveVideo", Boolean.TRUE);
        }
    }
}
