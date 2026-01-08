package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: MapWindowFocusManager.kt */
@SourceDebugExtension({"SMAP\nMapWindowFocusManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapWindowFocusManager.kt\ncom/oplus/gallery/photo_page/ui/section/details/map/MapWindowFocusManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,140:1\n1549#2:141\n1620#2,2:142\n1045#2:144\n1622#2:145\n1549#2:146\n1620#2,2:147\n1045#2:149\n1622#2:150\n*S KotlinDebug\n*F\n+ 1 MapWindowFocusManager.kt\ncom/oplus/gallery/photo_page/ui/section/details/map/MapWindowFocusManager\n*L\n47#1:141\n47#1:142,2\n49#1:144\n47#1:145\n53#1:146\n53#1:147,2\n55#1:149\n53#1:150\n*E\n"})
/* loaded from: classes9.dex */
public final class j9c {

    /* renamed from: a  reason: collision with root package name */
    public final int f5812a;
    public int b = -1;
    public final int c = g9c.f4479a;

    public j9c(int i) {
        this.f5812a = i;
        int i2 = g9c.f4479a;
    }

    public static List a(IntRange intRange, IntRange intRange2) {
        if (intRange.isEmpty() || intRange2.isEmpty()) {
            return CollectionsKt.listOf(intRange);
        }
        ArrayList arrayList = new ArrayList();
        if (intRange.getLast() < intRange2.getFirst() || intRange.getFirst() > intRange2.getLast()) {
            return CollectionsKt.listOf(intRange);
        }
        if (intRange.getFirst() >= intRange2.getFirst() && intRange.getLast() <= intRange2.getLast()) {
            return CollectionsKt.emptyList();
        }
        if (intRange2.getFirst() > intRange.getFirst() && intRange2.getLast() < intRange.getLast()) {
            arrayList.add(RangesKt.until(intRange.getFirst(), intRange2.getFirst()));
            arrayList.add(new IntRange(intRange2.getLast() + 1, intRange.getLast()));
            return arrayList;
        } else if (intRange2.getFirst() > intRange.getFirst()) {
            arrayList.add(RangesKt.until(intRange.getFirst(), intRange2.getFirst()));
            return arrayList;
        } else if (intRange2.getLast() >= intRange.getLast()) {
            return CollectionsKt.emptyList();
        } else {
            arrayList.add(new IntRange(intRange2.getLast() + 1, intRange.getLast()));
            return arrayList;
        }
    }

    public static IntRange b(int i, int i2, int i3) {
        if (i2 < 0) {
            return re5.h;
        }
        int coerceAtLeast = RangesKt.coerceAtLeast(i3, 0);
        int i4 = i - coerceAtLeast;
        int i5 = i + coerceAtLeast;
        if (i4 > i2) {
            return re5.h;
        }
        if (i5 < 0) {
            return re5.h;
        }
        return new IntRange(RangesKt.coerceAtLeast(i4, 0), RangesKt.coerceAtMost(i5, i2));
    }
}
