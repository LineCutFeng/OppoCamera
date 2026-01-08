package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveEditorImpl.kt */
/* loaded from: classes10.dex */
public final class kzd extends Lambda implements Function1<Pair<? extends Long, ? extends Float>, CharSequence> {
    final /* synthetic */ long $controlOffset;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kzd(long j) {
        super(1);
        this.$controlOffset = j;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ CharSequence invoke(Pair<? extends Long, ? extends Float> pair) {
        return invoke((Pair<Long, Float>) pair);
    }

    public final CharSequence invoke(Pair<Long, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "it");
        long j = this.$controlOffset;
        StringBuilder sb = new StringBuilder();
        sb.append("(" + pair.getFirst().longValue() + FileHighlighter.PARAMS_DIVIDER + pair.getSecond().floatValue() + ')');
        sb.append("(" + (pair.getFirst().longValue() - j) + FileHighlighter.PARAMS_DIVIDER + pair.getSecond().floatValue() + ')');
        sb.append("(" + (pair.getFirst().longValue() + j) + FileHighlighter.PARAMS_DIVIDER + pair.getSecond().floatValue() + ')');
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
