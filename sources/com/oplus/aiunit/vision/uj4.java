package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: Collections.kt */
@SourceDebugExtension({"SMAP\nCollections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Collections.kt\ncom/oplus/andes/photos/kit/search/common/CollectionsKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,49:1\n215#2,2:50\n215#2,2:52\n*S KotlinDebug\n*F\n+ 1 Collections.kt\ncom/oplus/andes/photos/kit/search/common/CollectionsKt\n*L\n34#1:50,2\n43#1:52,2\n*E\n"})
/* loaded from: classes7.dex */
public final class uj4 {
    public static final LinkedHashMap a(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int ceil = (int) Math.ceil(((double) list.size()) / ((double) 5000));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        while (i < ceil) {
            int i2 = i * 5000;
            int i3 = i + 1;
            int i4 = (i3 * 5000) - 1;
            if (i4 > list.size() - 1) {
                i4 = list.size() - 1;
            }
            linkedHashMap.put(Integer.valueOf(i), CollectionsKt.slice(list, new IntRange(i2, i4)));
            i = i3;
        }
        return linkedHashMap;
    }

    public static final void b(List list, Function3 function3) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(function3, "handler");
        for (Map.Entry entry : a(list).entrySet()) {
            function3.invoke(entry.getKey(), Integer.valueOf(a(list).size()), entry.getValue());
        }
    }

    public static final void c(List list, Function3 function3) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(function3, "handler");
        for (Map.Entry entry : a(list).entrySet()) {
            function3.invoke(entry.getKey(), Integer.valueOf(a(list).size()), entry.getValue());
        }
    }
}
