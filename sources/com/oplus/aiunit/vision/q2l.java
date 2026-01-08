package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SpawnSystem.kt */
/* loaded from: classes8.dex */
public final class q2l extends Lambda implements Function1<vn4, Unit> {
    final /* synthetic */ List<nn4<?>> $resultSet;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q2l(List<nn4<?>> list) {
        super(1);
        this.$resultSet = list;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(vn4 vn4) {
        invoke(vn4);
        return Unit.INSTANCE;
    }

    public final void invoke(vn4 vn4) {
        Intrinsics.checkNotNullParameter(vn4, "desc");
        nn4<?> a2 = vn4.a();
        if (a2 != null) {
            this.$resultSet.add(a2);
        }
    }
}
