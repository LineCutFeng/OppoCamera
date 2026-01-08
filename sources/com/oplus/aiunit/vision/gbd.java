package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: MultiDayBatch.kt */
/* loaded from: classes9.dex */
public final class gbd extends kz1<pz1> {
    public static ArrayList h(ArrayList arrayList, List list, List list2) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            cyj cyj = (cyj) it.next();
            List subList = list2.subList(cyj.b.getFirst(), cyj.b.getLast() + 1);
            if (arrayList.contains(Integer.valueOf(i))) {
                arrayList2.addAll(subList);
            }
            i = i2;
        }
        return arrayList2;
    }

    @Override // com.oplus.aiunit.vision.kz1
    public final pz1 b() {
        long j;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        Iterator<cyj> it = this.b.iterator();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                j = currentTimeMillis;
                break;
            }
            int i4 = i + 1;
            cyj next = it.next();
            int c = kz1.c(next.f3046a, this.c);
            j = currentTimeMillis;
            kg8.e("MultiDayBatch", "getIndexBatch: date: " + next.f3046a + ", indexOfSameDate: " + c, null);
            i2 += next.c;
            if (i2 > 200 || (c >= 0 && this.c.get(c).c + i3 >= 400)) {
                break;
            }
            arrayList5.add(Integer.valueOf(i));
            if (c >= 0) {
                i3 += this.c.get(c).c;
                arrayList6.add(Integer.valueOf(c));
            }
            it = it;
            i = i4;
            currentTimeMillis = j;
        }
        Intrinsics.checkNotNullParameter(arrayList5, "notScannedIndexList");
        Intrinsics.checkNotNullParameter(arrayList6, "scannedIndexList");
        if (!arrayList6.isEmpty()) {
            List<cyj> subList = this.c.subList(0, ((Number) tmb.a(arrayList6, -1)).intValue() + 1);
            ArrayList h = h(arrayList6, subList, this.e);
            kg8.e("MultiDayBatch", "getData. scanned subNodeList: " + subList + ' ', null);
            this.c.removeAll(subList);
            Pair a2 = kz1.a(h);
            arrayList.addAll((Collection) a2.getFirst());
            arrayList2.addAll((Collection) a2.getSecond());
            kg8.e("MultiDayBatch", "getData. scanned image:video = {" + ((List) a2.getFirst()).size() + ", " + ((List) a2.getSecond()).size() + '}', null);
        } else {
            int intValue = ((Number) tmb.a(arrayList5, -1)).intValue();
            List<cyj> list = this.c;
            String str = this.b.get(intValue).f3046a;
            if (!list.isEmpty()) {
                int size = list.size();
                Iterator<cyj> it2 = list.iterator();
                int i5 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    int i6 = i5 + 1;
                    if (it2.next().f3046a.compareTo(str) < 0) {
                        size = i5;
                        break;
                    }
                    i5 = i6;
                }
                sum.a("adjustScannedNodeList. lastIndex: ", size, "MultiDayBatch", null);
                if (size > 0) {
                    list.removeAll(list.subList(0, size));
                }
            }
        }
        List<cyj> subList2 = this.b.subList(0, ((Number) tmb.a(arrayList5, -1)).intValue() + 1);
        ArrayList h2 = h(arrayList5, subList2, this.d);
        kg8.e("MultiDayBatch", "getData. not scanned subNodeList: " + subList2 + ' ', null);
        this.b.removeAll(subList2);
        Pair a3 = kz1.a(h2);
        arrayList3.addAll((Collection) a3.getFirst());
        arrayList4.addAll((Collection) a3.getSecond());
        pz1 pz1 = new pz1(arrayList3, arrayList, arrayList4, arrayList2);
        StringBuilder sb = new StringBuilder("getData. ");
        sb.append(pz1);
        sb.append(", indexList:  ");
        sb.append(arrayList5);
        sb.append(", ");
        sb.append(arrayList6);
        sb.append(" remain node:{");
        nd5.a(this.b, sb, ", ");
        nd5.a(this.c, sb, "}, allInfo:{");
        nd5.a(this.d, sb, ", ");
        sb.append(this.e.size());
        sb.append("}, cost: ");
        sb.append(System.currentTimeMillis() - j);
        kg8.e("MultiDayBatch", sb.toString(), null);
        return pz1;
    }

    @Override // com.oplus.aiunit.vision.kz1
    public final boolean e() {
        boolean z;
        if (!this.b.isEmpty()) {
            return true;
        }
        kz1<T> kz1 = this.f6552a;
        if (kz1 == 0 || !kz1.e()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.kz1
    public final boolean f() {
        boolean z;
        kz1<T> kz1 = this.f6552a;
        if (kz1 == 0 || !kz1.e()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        int c = kz1.c(this.b.get(0).f3046a, this.c);
        if (this.b.get(0).c <= 200 && (c < 0 || this.c.get(c).c <= 400)) {
            return false;
        }
        kg8.e("MultiDayBatch", "isSwitchToNextBatch. node: " + this.b.get(0) + " indexOfSameDate: " + c, null);
        return true;
    }

    @Override // com.oplus.aiunit.vision.kz1
    public final void g() {
        int c = kz1.c(this.b.get(0).f3046a, this.c);
        IntRange intRange = this.b.get(0).b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(this.d.subList(intRange.getFirst(), intRange.getLast() + 1));
        this.b.remove(0);
        if (c >= 0) {
            IntRange intRange2 = this.c.get(c).b;
            arrayList2.addAll(this.e.subList(intRange2.getFirst(), intRange2.getLast() + 1));
            List<cyj> list = this.c;
            list.removeAll(list.subList(0, c + 1));
        }
        kz1<T> kz1 = this.f6552a;
        if (kz1 != 0) {
            Intrinsics.checkNotNullParameter(arrayList, "notScannedInfo");
            Intrinsics.checkNotNullParameter(arrayList2, "scannedInfo");
            kz1.d = arrayList;
            kz1.e = arrayList2;
        }
        StringBuilder sb = new StringBuilder("updateDataToNextBatch. info: ");
        sb.append(arrayList.size());
        sb.append(". ");
        sb.append(arrayList2.size());
        sb.append(", node: ");
        nd5.a(this.b, sb, ", ");
        sb.append(this.c.size());
        kg8.e("MultiDayBatch", sb.toString(), null);
    }
}
