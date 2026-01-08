package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuCopyToActionRule.kt */
/* loaded from: classes8.dex */
public final class q6g extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ r6g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q6g(Function0<Unit> function0, r6g r6g) {
        super(2);
        this.$onDone = function0;
        this.this$0 = r6g;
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
        this.$onDone.invoke();
        bd2.f(this.this$0.c.L().x, Boolean.FALSE);
    }
}
