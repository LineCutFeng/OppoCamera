package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: SegmentCircularArray.kt */
@SourceDebugExtension({"SMAP\nSegmentCircularArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentCircularArray.kt\ncom/oplus/gallery/foundation/gallerypaging/collections/SegmentCircularArray\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,204:1\n1#2:205\n1864#3,3:206\n1549#3:209\n1620#3,3:210\n1747#3,3:213\n1549#3:216\n1620#3,3:217\n1549#3:220\n1620#3,3:221\n*S KotlinDebug\n*F\n+ 1 SegmentCircularArray.kt\ncom/oplus/gallery/foundation/gallerypaging/collections/SegmentCircularArray\n*L\n70#1:206,3\n96#1:209\n96#1:210,3\n100#1:213,3\n138#1:216\n138#1:217,3\n156#1:220\n156#1:221,3\n*E\n"})
/* loaded from: classes9.dex */
public final class cqj<DATA> {

    /* renamed from: a  reason: collision with root package name */
    public final int f2956a = 2000;
    public HashSet b = new HashSet();
    public final ArrayList c;

    public cqj() {
        ArrayList arrayList = new ArrayList(2000);
        for (int i = 0; i < 2000; i++) {
            arrayList.add(null);
        }
        this.c = arrayList;
    }

    public final xpj<DATA> a(int i) {
        Object obj;
        boolean z;
        Iterator it = this.b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((IntRange) obj).contains(i)) {
                break;
            }
        }
        IntRange intRange = (IntRange) obj;
        if (intRange == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it2 = intRange.iterator();
        while (it2.hasNext()) {
            arrayList.add(CollectionsKt.getOrNull(this.c, ((IntIterator) it2).nextInt() % this.f2956a));
        }
        boolean z2 = false;
        if (!arrayList.isEmpty()) {
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (it3.next() == null) {
                        z = true;
                        continue;
                    } else {
                        z = false;
                        continue;
                    }
                    if (z) {
                        z2 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (z2) {
            return null;
        }
        return new xpj<>(intRange, CollectionsKt.filterNotNull(arrayList));
    }

    public final void b(List list, IntRange intRange) {
        int i;
        IntRange intRange2;
        Intrinsics.checkNotNullParameter(intRange, "indexRange");
        Intrinsics.checkNotNullParameter(list, "data");
        if (CollectionsKt.count(intRange) != list.size()) {
            roe.b.a("Paging.SegmentCircularArray", null, new zpj(intRange, list));
            return;
        }
        Iterator<Integer> it = intRange.iterator();
        boolean z = false;
        int i2 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            i = this.f2956a;
            if (!hasNext) {
                break;
            }
            int nextInt = ((IntIterator) it).nextInt();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            this.c.set(nextInt % i, list.get(i2));
            i2 = i3;
        }
        IntRange intRange3 = new IntRange(intRange.getFirst(), intRange.getLast());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange3, 10));
        Iterator<Integer> it2 = intRange3.iterator();
        while (it2.hasNext()) {
            arrayList.add(Integer.valueOf(((IntIterator) it2).nextInt() % i));
        }
        Set set = CollectionsKt.toSet(arrayList);
        for (IntRange intRange4 : this.b) {
            if (e3b.d(intRange4, intRange3) || e3b.a(intRange4, intRange3)) {
                Intrinsics.checkNotNullParameter(intRange4, "<this>");
                Intrinsics.checkNotNullParameter(intRange3, "that");
                if (e3b.d(intRange4, intRange3) || e3b.a(intRange4, intRange3)) {
                    intRange2 = new IntRange(RangesKt.coerceAtMost(intRange4.getFirst(), intRange3.getFirst()), RangesKt.coerceAtLeast(intRange4.getLast(), intRange3.getLast()));
                } else {
                    intRange2 = null;
                }
                if (intRange2 != null) {
                    linkedHashSet.add(intRange2);
                    z = true;
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange4, 10));
            Iterator<Integer> it3 = intRange4.iterator();
            while (it3.hasNext()) {
                arrayList2.add(Integer.valueOf(((IntIterator) it3).nextInt() % i));
            }
            if (!(!CollectionsKt.intersect(arrayList2, set).isEmpty())) {
                linkedHashSet.add(intRange4);
            }
        }
        if (!z) {
            linkedHashSet.add(intRange3);
        }
        this.b = linkedHashSet;
        roe.b.b("Paging.SegmentCircularArray", null, new aqj(intRange, this));
    }
}
