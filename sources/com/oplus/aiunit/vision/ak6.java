package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorGroupPhotoUIController.kt */
/* loaded from: classes10.dex */
public final class ak6 extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $canOperateOptimization;
    final /* synthetic */ bj6 this$0;

    /* compiled from: EditorGroupPhotoUIController.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $canOperateOptimization;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$canOperateOptimization = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return c21.b(new StringBuilder("<notifyOptimizationCanOperate> canOperateOptimization="), this.$canOperateOptimization, ". ");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ak6(bj6 bj6, boolean z) {
        super(0);
        this.this$0 = bj6;
        this.$canOperateOptimization = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.c("EditorGroupPhotoUIController", 5, new a(this.$canOperateOptimization));
        this.this$0.I0();
    }
}
