package com.oplus.aiunit.vision;

import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AssetRefresher.kt */
/* loaded from: classes8.dex */
public final class y71 extends Lambda implements Function0<bb8> {
    final /* synthetic */ w71 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y71(w71 w71) {
        super(0);
        this.this$0 = w71;
    }

    @Override // kotlin.jvm.functions.Function0
    public final bb8 invoke() {
        int i = bb8.I;
        w71 w71 = this.this$0;
        ly3 ly3 = w71.f11587a;
        xj9 xj9 = (xj9) w71.c.getValue();
        Executor executor = (Executor) this.this$0.d.getValue();
        i06 i06 = this.this$0.b;
        Intrinsics.checkNotNullParameter(ly3, "context");
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        Intrinsics.checkNotNullParameter(executor, "gxExecutor");
        Intrinsics.checkNotNullParameter(i06, "dynamicRangeTransformer");
        return new cb8(ly3, xj9, executor, i06);
    }
}
