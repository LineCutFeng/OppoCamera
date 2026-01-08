package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkEditingVM.kt */
/* loaded from: classes10.dex */
public final class wqn extends Lambda implements Function0<Unit> {
    final /* synthetic */ z86 $imagePack;
    final /* synthetic */ jsn $watermarkInfo;
    final /* synthetic */ qqn this$0;

    /* compiled from: WatermarkEditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeLastAddWatermarkIfNeed] removeWatermark completed";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wqn(z86 z86, jsn jsn, qqn qqn) {
        super(0);
        this.$imagePack = z86;
        this.$watermarkInfo = jsn;
        this.this$0 = qqn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$imagePack.b = jsn.a(this.$watermarkInfo, null, null, null, null, null, null, null, null, null, null, null, false, 8185);
        xpa xpa = this.this$0.c;
        if (xpa != null) {
            han.e(xpa, "MenuVM/UpdateMenuItem", new Object[0]);
        }
        this.this$0.p();
        kg8.H("WatermarkEditingVM", 3, a.INSTANCE);
    }
}
