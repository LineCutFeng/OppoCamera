package com.oplus.aiunit.vision;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionEngineProxy.kt */
/* loaded from: classes7.dex */
public final class s03 extends Lambda implements Function1<Pair<? extends Long, ? extends Float>, Comparable<?>> {
    public static final s03 INSTANCE = new s03();

    public s03() {
        super(1);
    }

    public final Comparable<?> invoke(Pair<Long, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "it");
        return pair.getFirst();
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Comparable<?> invoke(Pair<? extends Long, ? extends Float> pair) {
        return invoke((Pair<Long, Float>) pair);
    }
}
