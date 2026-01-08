package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuGetVideoFrameActionRule.kt */
/* loaded from: classes8.dex */
public final class s9g extends Lambda implements Function2<Integer, String, Unit> {
    final /* synthetic */ Function0<Unit> $onDone;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s9g(Function0<Unit> function0) {
        super(2);
        this.$onDone = function0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
        invoke(num.intValue(), str);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, String str) {
        this.$onDone.invoke();
    }
}
