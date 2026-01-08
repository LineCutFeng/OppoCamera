package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: SqliteResponseFilter.kt */
/* loaded from: classes7.dex */
public final class l5l extends Lambda implements Function0<Unit> {
    final /* synthetic */ bbi $parseData;
    final /* synthetic */ k5l $response;
    final /* synthetic */ p5l this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l5l(p5l p5l, k5l k5l, bbi bbi) {
        super(0);
        this.this$0 = p5l;
        this.$response = k5l;
        this.$parseData = bbi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        boolean z;
        int i;
        boolean z2;
        int i2;
        float f;
        p5l p5l = this.this$0;
        k5l k5l = this.$response;
        bbi bbi = this.$parseData;
        p5l.getClass();
        int i3 = ((rqj) bbi.b.get(0)).j;
        yzb.a("SqliteResponseFilter", "[filterSqliteResults] labelCount: " + i3 + ", entityType: " + st0.h(k5l.f3857a));
        if (i3 <= 1) {
            CollectionsKt.sort(k5l.d);
            return;
        }
        Iterator it = bbi.b.iterator();
        while (true) {
            if (it.hasNext()) {
                if (((rqj) it.next()).g != null) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (z) {
            i = ((rqj) bbi.b.get(0)).u;
        } else {
            i = ((rqj) bbi.b.get(0)).s;
        }
        Iterator it2 = bbi.b.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (((rqj) it2.next()).g != null) {
                    z2 = true;
                    break;
                }
            } else {
                z2 = false;
                break;
            }
        }
        if (z2) {
            i2 = ((rqj) bbi.b.get(0)).u;
        } else {
            i2 = i3 + ((rqj) bbi.b.get(0)).p;
        }
        bbi.j();
        List<T> list = k5l.d;
        Intrinsics.checkNotNullParameter(list, "input");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int size = list.size();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            xt0 xt0 = (xt0) list.get(i5);
            int i6 = xt0.b;
            int intValue = ((Number) linkedHashMap.getOrDefault(Integer.valueOf(i6), 0)).intValue() + xt0.l;
            linkedHashMap.put(Integer.valueOf(i6), Integer.valueOf(intValue));
            linkedHashMap3.put(Integer.valueOf(i6), Float.valueOf(((Number) linkedHashMap3.getOrDefault(Integer.valueOf(i6), Float.valueOf(0.0f))).floatValue() + xt0.h));
            if (!linkedHashMap2.containsKey(Integer.valueOf(i6))) {
                linkedHashMap2.put(Integer.valueOf(i6), xt0);
            }
            i4 = RangesKt.coerceAtLeast(i4, intValue);
        }
        int i7 = i2 > 0 ? i2 : 1;
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            int intValue2 = ((Number) entry.getKey()).intValue();
            ((xt0) entry.getValue()).i = ((Number) linkedHashMap3.getOrDefault(Integer.valueOf(intValue2), Float.valueOf(0.0f))).floatValue() * (((float) ((Number) linkedHashMap.getOrDefault(Integer.valueOf(intValue2), 0)).intValue()) / ((float) i7));
        }
        ArrayList f2 = st0.f(linkedHashMap, linkedHashMap2);
        if (i <= 2) {
            f = 1.0f;
        } else {
            f = pq4.f8611a.v;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it3 = f2.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(((xt0) next).b));
            if (((float) (num != null ? num.intValue() : 0)) >= ((float) i2) * f) {
                arrayList.add(next);
            }
        }
        Integer valueOf = Integer.valueOf(pq4.f8611a.l);
        if (!(valueOf.intValue() >= 0)) {
            valueOf = null;
        }
        int intValue3 = valueOf != null ? valueOf.intValue() : 0;
        yzb.a("AndesEntityUtil", "[frequencyFilter] configFilterResult size: " + arrayList.size() + ", substituteSize: " + intValue3);
        boolean isEmpty = arrayList.isEmpty();
        Collection collection = arrayList;
        if (isEmpty) {
            collection = CollectionsKt.take(f2, intValue3);
        }
        k5l.d = CollectionsKt.toMutableList((Collection) ((List) collection));
    }
}
