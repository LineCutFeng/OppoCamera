package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuToOcrScannerActionRule.kt */
/* loaded from: classes8.dex */
public final class yeg extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
    final /* synthetic */ Function0<Unit> $onDone;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yeg(Function0<Unit> function0) {
        super(2);
        this.$onDone = function0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
        invoke(str, map);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
        if (fy6.c()) {
            fy6.d();
        }
        this.$onDone.invoke();
    }
}
