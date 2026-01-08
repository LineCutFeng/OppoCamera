package com.oplus.aiunit.vision;

import android.view.SurfaceControl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrTransitionScene.kt */
/* loaded from: classes10.dex */
public final class tt9 extends Lambda implements Function0<Unit> {
    final /* synthetic */ SurfaceControl.Transaction $transaction;
    final /* synthetic */ ot9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tt9(ot9 ot9, SurfaceControl.Transaction transaction) {
        super(0);
        this.this$0 = ot9;
        this.$transaction = transaction;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        ot9 ot9 = this.this$0;
        if (ot9.k) {
            SurfaceControl.Transaction transaction = this.$transaction;
            ot9.getClass();
            boolean booleanValue = ((Boolean) qi8.b("HdrTransitionScene.updateMask", new ut9(ot9, transaction))).booleanValue();
            ot9 ot92 = this.this$0;
            SurfaceControl.Transaction transaction2 = this.$transaction;
            ot92.getClass();
            boolean booleanValue2 = ((Boolean) qi8.b("HdrTransitionScene.updateMetadata", new vt9(ot92, transaction2))).booleanValue();
            if (booleanValue && booleanValue2) {
                this.this$0.k = false;
            }
        }
    }
}
