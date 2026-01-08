package com.oplus.aiunit.vision;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionEngineProxy.kt */
/* loaded from: classes7.dex */
public final class r03 extends Lambda implements Function1<Pair<? extends Long, ? extends Float>, Comparable<?>> {
    public static final r03 INSTANCE = new r03();

    public r03() {
        super(1);
    }

    public final Comparable<?> invoke(Pair<Long, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "it");
        return Float.valueOf(-pair.getSecond().floatValue());
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Comparable<?> invoke(Pair<? extends Long, ? extends Float> pair) {
        return invoke((Pair<Long, Float>) pair);
    }
}
