package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: LatlngMask.kt */
/* loaded from: classes9.dex */
public final class kkb extends ani {
    public static final kkb b = new kkb();

    public kkb() {
        super("(-?((0|1?[0-7]?[0-9]?)(([.][0-9]{1,20})?)|180(([.][0]{1,20})?)),-?((0|[1-8]?[0-9]?)(([.][0-9]{1,20})?)|90(([.][0]{1,20})?)))");
    }

    @Override // com.oplus.aiunit.vision.ani
    public final List<Pair<Integer, Integer>> b(String str, Matcher matcher) {
        Intrinsics.checkNotNullParameter(str, "value");
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        int start = matcher.start(1);
        CharSequence subSequence = str.subSequence(start, matcher.end(1));
        ArrayList arrayList = new ArrayList();
        List list = StringsKt__StringsKt.split$default(subSequence, new String[]{","}, false, 0, 6, (Object) null);
        int i = StringsKt__StringsKt.indexOf$default((CharSequence) list.get(0), ".", 0, false, 6, (Object) null);
        if (i >= 0 && (((String) list.get(0)).length() - i) - 1 > 6) {
            arrayList.add(new Pair(Integer.valueOf(i + start + 1 + 6), Integer.valueOf(((String) list.get(0)).length() + start)));
        }
        int i2 = StringsKt__StringsKt.indexOf$default((CharSequence) list.get(1), ".", 0, false, 6, (Object) null);
        if (i2 >= 0 && (((String) list.get(1)).length() - i2) - 1 > 6) {
            arrayList.add(new Pair(Integer.valueOf(((String) list.get(0)).length() + start + 1 + i2 + 1 + 6), Integer.valueOf(((String) list.get(1)).length() + ((String) list.get(0)).length() + start + 1)));
        }
        return arrayList;
    }
}
