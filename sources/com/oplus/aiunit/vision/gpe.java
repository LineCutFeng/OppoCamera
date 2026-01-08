package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PageManagementVM.kt */
/* loaded from: classes10.dex */
public final class gpe extends Lambda implements Function0<Unit> {
    final /* synthetic */ npe this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gpe(npe npe) {
        super(0);
        this.this$0 = npe;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Intrinsics.checkNotNullParameter(new x17(this.this$0.d), "remoteModelLoader");
    }
}
