package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: RegularDataMask.kt */
@SourceDebugExtension({"SMAP\nRegularDataMask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegularDataMask.kt\ncom/oplus/gallery/foundation/util/mask/RegularDataMask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,47:1\n1855#2,2:48\n*S KotlinDebug\n*F\n+ 1 RegularDataMask.kt\ncom/oplus/gallery/foundation/util/mask/RegularDataMask\n*L\n28#1:48,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class tni implements e8a {
    @Override // com.oplus.aiunit.vision.e8a
    public final String a(String str) {
        boolean z;
        if (str == null) {
            return "";
        }
        char[] charArray = str.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        IntRange intRange = new IntRange(0, charArray.length);
        Iterator<T> it = b(str).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            int first = intRange.getFirst();
            int last = intRange.getLast();
            int intValue = ((Number) pair.getFirst()).intValue();
            boolean z2 = true;
            if (first > intValue || intValue > last) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                int first2 = intRange.getFirst();
                int last2 = intRange.getLast();
                int intValue2 = ((Number) pair.getSecond()).intValue();
                if (first2 > intValue2 || intValue2 > last2) {
                    z2 = false;
                }
                if (z2) {
                    int intValue3 = ((Number) pair.getSecond()).intValue();
                    for (int intValue4 = ((Number) pair.getFirst()).intValue(); intValue4 < intValue3; intValue4++) {
                        charArray[intValue4] = '*';
                    }
                }
            }
        }
        return new String(charArray);
    }

    public abstract List<Pair<Integer, Integer>> b(String str);
}
