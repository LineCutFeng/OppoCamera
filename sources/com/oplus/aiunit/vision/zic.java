package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaDataDao.kt */
/* loaded from: classes7.dex */
public final class zic extends Lambda implements Function3<Integer, Integer, List<? extends gjc>, Unit> {
    final /* synthetic */ ajc this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zic(ajc ajc) {
        super(3);
        this.this$0 = ajc;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, List<? extends gjc> list) {
        invoke(num.intValue(), num2.intValue(), (List<gjc>) list);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2, List<gjc> list) {
        Intrinsics.checkNotNullParameter(list, "subEntries");
        this.this$0.e(list);
    }
}
