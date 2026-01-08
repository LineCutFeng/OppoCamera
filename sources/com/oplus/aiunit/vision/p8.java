package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.R$id;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class p8 extends Lambda implements Function0<Unit> {
    final /* synthetic */ u6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p8(u6 u6Var) {
        super(0);
        this.this$0 = u6Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        xpa xpa = this.this$0.c;
        if (xpa != null) {
            han.e(xpa, "OperatingVM/Action", new qde(R$id.action_finish_strategy, "startObservePermission"));
        }
    }
}
