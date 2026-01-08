package com.oplus.aiunit.vision;

import java.util.List;
import java.util.regex.Matcher;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PathMask.kt */
/* loaded from: classes9.dex */
public final class que extends ani {
    public static final que b = new que();

    public que() {
        super("([^/.,]+)");
    }

    @Override // com.oplus.aiunit.vision.ani
    public final List<Pair<Integer, Integer>> b(String str, Matcher matcher) {
        Intrinsics.checkNotNullParameter(str, "value");
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        String substring = str.substring(matcher.start(1), matcher.end(1));
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        int length = substring.length();
        int start = matcher.start(1);
        int i = length / 2;
        int min = Math.min(Math.max(i, 1), 6);
        int i2 = min / 2;
        return CollectionsKt.listOf(new Pair(Integer.valueOf(Math.max(i - i2, 0) + start), Integer.valueOf(Math.min((min - i2) + i, length) + start)));
    }
}
