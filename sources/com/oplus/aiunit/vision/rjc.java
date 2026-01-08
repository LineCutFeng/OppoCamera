package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaDataRepository.kt */
/* loaded from: classes7.dex */
public final class rjc extends Lambda implements Function3<Integer, Integer, List<? extends gjc>, Unit> {
    final /* synthetic */ tjc $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rjc(tjc tjc) {
        super(3);
        this.$this_runCatching = tjc;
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
        this.$this_runCatching.f10377a.e(list);
    }
}
