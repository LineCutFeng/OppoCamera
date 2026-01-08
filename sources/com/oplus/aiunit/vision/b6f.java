package com.oplus.aiunit.vision;

import java.util.List;
import java.util.regex.Matcher;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhoneNumberMask.kt */
/* loaded from: classes9.dex */
public final class b6f extends ani {
    public static final b6f b = new b6f();
    public static final Object c = new Object();
    public static Integer d;
    public static Integer e;

    public b6f() {
        super("((\\d{11})|((\\d{7,8})|(\\d{4}|\\d{3})-(\\d{7,8})|(\\d{4}|\\d{3})-(\\d{7,8})-(\\d{4}|\\d{3}|\\d{2}|\\d{1})|(\\d{7,8})-(\\d{4}|\\d{3}|\\d{2}|\\d{1})))");
    }

    @Override // com.oplus.aiunit.vision.ani
    public final List<Pair<Integer, Integer>> b(String str, Matcher matcher) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(str, "value");
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        int start = matcher.start(1);
        int end = matcher.end(1);
        if (end - start >= 11) {
            Integer num = d;
            if (num != null) {
                i = num.intValue();
            } else {
                i = 3;
            }
            start += i;
            Integer num2 = e;
            if (num2 != null) {
                i2 = num2.intValue();
            } else {
                i2 = 4;
            }
            end -= i2;
        }
        return CollectionsKt.listOf(new Pair(Integer.valueOf(start), Integer.valueOf(end)));
    }
}
