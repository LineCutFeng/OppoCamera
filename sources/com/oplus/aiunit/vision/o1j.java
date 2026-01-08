package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDownloadHelper.kt */
/* loaded from: classes8.dex */
public final class o1j extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Function1<Boolean, Unit> $function;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o1j(Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$function = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        Function1<Boolean, Unit> function1 = this.$function;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        u4c.a("[downloadRestrictWatermark] isSupport:", z, "RestrictWatermarkDownloadHelper", 3);
    }
}
