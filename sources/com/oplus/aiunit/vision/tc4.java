package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gxc;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageOperation.kt */
/* loaded from: classes8.dex */
public final class tc4 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ uc4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tc4(uc4 uc4) {
        super(1);
        this.this$0 = uc4;
    }

    public static final void invoke$lambda$0(uc4 uc4) {
        Intrinsics.checkNotNullParameter(uc4, "this$0");
        gxc.m(uc4, "result_error_not_support_ratio", null, new gxc.c("failed_process_data_invalid", null), false, 10);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        uc4 uc4 = this.this$0;
        uc4.e.post(new h31(uc4, 2));
    }
}
