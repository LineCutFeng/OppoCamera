package com.oplus.aiunit.vision;

import java.util.List;
import java.util.regex.Matcher;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EmailMask.kt */
/* loaded from: classes9.dex */
public final class c67 extends ani {
    public static final c67 b = new c67();

    public c67() {
        super("((\\w+([-+.]\\w+)*)@\\w+([-.]\\w+)*\\.\\w+([-.]\\w+)*)");
    }

    @Override // com.oplus.aiunit.vision.ani
    public final List<Pair<Integer, Integer>> b(String str, Matcher matcher) {
        Intrinsics.checkNotNullParameter(str, "value");
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        int start = matcher.start(2);
        int end = matcher.end(2);
        int i = end - start;
        if (i <= 4) {
            start++;
        } else if (i > 4) {
            start += 2;
            end -= 2;
        }
        return CollectionsKt.listOf(new Pair(Integer.valueOf(start), Integer.valueOf(end)));
    }
}
