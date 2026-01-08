package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PageManagementVM.kt */
/* loaded from: classes10.dex */
public final class hpe extends Lambda implements Function0<qlc> {
    final /* synthetic */ npe this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hpe(npe npe) {
        super(0);
        this.this$0 = npe;
    }

    @Override // kotlin.jvm.functions.Function0
    public final qlc invoke() {
        xpa xpa = this.this$0.c;
        if (xpa != null) {
            return (qlc) han.b(xpa, "InputArgumentsVM/MediaItem");
        }
        return null;
    }
}
