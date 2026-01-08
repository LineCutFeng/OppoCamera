package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ki5;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: DiffStage.kt */
@SourceDebugExtension({"SMAP\nDiffStage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiffStage.kt\ncom/oplus/gallery/foundation/gallerypaging/stage/DiffStage\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,511:1\n1855#2,2:512\n1855#2,2:514\n1549#2:516\n1620#2,3:517\n1603#2,9:520\n1855#2:529\n1856#2:531\n1612#2:532\n1603#2,9:533\n1855#2:542\n1856#2:544\n1612#2:545\n1549#2:546\n1620#2,3:547\n1855#2,2:550\n1855#2,2:552\n1#3:530\n1#3:543\n*S KotlinDebug\n*F\n+ 1 DiffStage.kt\ncom/oplus/gallery/foundation/gallerypaging/stage/DiffStage\n*L\n276#1:512,2\n282#1:514,2\n362#1:516\n362#1:517,3\n438#1:520,9\n438#1:529\n438#1:531\n438#1:532\n441#1:533,9\n441#1:542\n441#1:544\n441#1:545\n445#1:546\n445#1:547,3\n451#1:550,2\n457#1:552,2\n438#1:530\n441#1:543\n*E\n"})
/* loaded from: classes9.dex */
public final class gj5<KEY, DATA> {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f4604a = new AtomicBoolean(false);

    public static final String a(gj5 gj5, List list) {
        gj5.getClass();
        return CollectionsKt___CollectionsKt.joinToString$default(list, ", ", null, null, 0, null, fj5.INSTANCE, 30, null);
    }

    public final ArrayList b(wha wha, y55 y55, y55 y552) {
        ArrayList arrayList = new ArrayList();
        IntRange intRange = y55.c;
        int first = intRange.getFirst();
        IntRange intRange2 = y552.c;
        int first2 = intRange2.getFirst();
        if (first != first2) {
            if (first > first2) {
                arrayList.add(new ki5.a(0, first - first2));
            } else if (first < first2) {
                arrayList.add(new ki5.d(0, first2 - first));
            }
        }
        Iterable a2 = wha.a(y552.d, y55.d);
        if (a2 == null) {
            a2 = CollectionsKt.emptyList();
        }
        Iterable<ki5> iterable = a2;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        for (ki5 ki5 : iterable) {
            arrayList2.add(ki5.a(intRange.getFirst()));
        }
        arrayList.addAll(arrayList2);
        int last = (y55.b - 1) - intRange.getLast();
        int last2 = (y552.b - 1) - intRange2.getLast();
        int abs = Math.abs(last - last2);
        int last3 = intRange.getLast() + 1;
        if (last2 != last) {
            if (last2 > last) {
                arrayList.add(new ki5.d(last3, abs));
            } else if (last2 < last) {
                arrayList.add(new ki5.a(last3, abs));
            }
        }
        roe.b.b("Paging.DiffStage", null, new wi5(this, arrayList, y552, y55));
        return arrayList;
    }
}
