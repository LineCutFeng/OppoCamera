package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.tj7;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExportVideoOperation.kt */
/* loaded from: classes8.dex */
public final class fk7 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ tj7.a $callback;
    final /* synthetic */ int $index;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fk7(tj7.a aVar, int i) {
        super(1);
        this.$callback = aVar;
        this.$index = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        this.$callback.a(i, this.$index);
    }
}
