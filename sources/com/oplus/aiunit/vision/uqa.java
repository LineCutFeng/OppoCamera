package com.oplus.aiunit.vision;

import java.util.List;
import java.util.regex.Matcher;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IdNumberMask.kt */
/* loaded from: classes9.dex */
public final class uqa extends ani {
    public static final uqa b = new uqa();

    public uqa() {
        super("((\\d{18})|(\\d{17}(\\d|X|x)))|(\\d{15})");
    }

    @Override // com.oplus.aiunit.vision.ani
    public final List<Pair<Integer, Integer>> b(String str, Matcher matcher) {
        Intrinsics.checkNotNullParameter(str, "value");
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        return CollectionsKt.listOf(new Pair(Integer.valueOf(matcher.start(1) + 6), Integer.valueOf(matcher.end(1) - 3)));
    }
}
