package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Statistics.kt */
@SourceDebugExtension({"SMAP\nStatistics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Statistics.kt\ncom/oplus/gallery/foundation/util/debug/logger/Statistics\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n526#2:92\n511#2,6:93\n1054#3:99\n1208#3,2:100\n1238#3,4:102\n*S KotlinDebug\n*F\n+ 1 Statistics.kt\ncom/oplus/gallery/foundation/util/debug/logger/Statistics\n*L\n77#1:92\n77#1:93,6\n80#1:99\n80#1:100,2\n80#1:102,4\n*E\n"})
/* loaded from: classes9.dex */
public final class f8l {

    /* renamed from: a  reason: collision with root package name */
    public final int f4040a = 600;
    public final int b = 100;
    public final HashMap<String, Integer> c = new HashMap<>();
    public final Timer d;
    public int e;

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 Statistics.kt\ncom/oplus/gallery/foundation/util/debug/logger/Statistics\n*L\n1#1,328:1\n80#2:329\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Integer) ((Map.Entry) t2).getValue(), (Integer) ((Map.Entry) t).getValue());
        }
    }

    public f8l() {
        Timer timer = new Timer();
        this.d = timer;
        timer.schedule(new g8l(this), 0, 1000);
    }

    public final synchronized void a(String str) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        HashMap<String, Integer> hashMap = this.c;
        Integer num = hashMap.get(str);
        if (num == null) {
            num = 0;
        }
        hashMap.put(str, Integer.valueOf(num.intValue() + 1));
        this.e++;
    }

    public final void b() {
        boolean z;
        HashMap<String, Integer> hashMap = this.c;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
            if (entry.getValue().intValue() > this.b) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        List<Map.Entry> sortedWith = CollectionsKt.sortedWith(linkedHashMap.entrySet(), new a());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(z53.a(sortedWith, 16));
        for (Map.Entry entry2 : sortedWith) {
            linkedHashMap2.put((String) entry2.getKey(), Integer.valueOf(((Number) entry2.getValue()).intValue()));
        }
    }
}
