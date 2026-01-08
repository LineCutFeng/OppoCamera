package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LookUpTable.kt */
@SourceDebugExtension({"SMAP\nLookUpTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookUpTable.kt\ncom/oplus/andes/photos/kit/search/data/SqliteMetaInfoLookUpTable\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 Timing.kt\nkotlin/system/TimingKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,383:1\n800#2,11:384\n766#2:395\n857#2,2:396\n1963#2,14:398\n1855#2,2:412\n800#2,11:414\n1855#2,2:425\n800#2,11:427\n1855#2,2:438\n800#2,11:440\n766#2:451\n857#2,2:452\n1855#2,2:454\n1747#2,3:456\n372#3,7:459\n372#3,7:466\n372#3,7:473\n372#3,7:480\n17#4,6:487\n1#5:493\n*S KotlinDebug\n*F\n+ 1 LookUpTable.kt\ncom/oplus/andes/photos/kit/search/data/SqliteMetaInfoLookUpTable\n*L\n86#1:384,11\n92#1:395\n92#1:396,2\n96#1:398,14\n105#1:412,2\n119#1:414,11\n120#1:425,2\n135#1:427,11\n136#1:438,2\n141#1:440,11\n141#1:451\n141#1:452,2\n146#1:454,2\n158#1:456,3\n166#1:459,7\n194#1:466,7\n228#1:473,7\n254#1:480,7\n371#1:487,6\n*E\n"})
/* loaded from: classes7.dex */
public final class f5l implements oyc {

    /* renamed from: a  reason: collision with root package name */
    public final pma f4001a;
    public final ExecutorService b;
    public final LinkedHashMap c = new LinkedHashMap();

    public f5l(pma pma, ExecutorService executorService) {
        Intrinsics.checkNotNullParameter(pma, "sqliteAbility");
        Intrinsics.checkNotNullParameter(executorService, "executorService");
        this.f4001a = pma;
        this.b = executorService;
    }

    public static void b(acd acd, LinkedHashMap linkedHashMap, boolean z) {
        int i;
        int size = acd.d.size();
        for (int i2 = 0; i2 < size; i2++) {
            xt0 xt0 = (xt0) acd.d.get(i2);
            int i3 = xt0.f12256a;
            float f = xt0.h;
            Integer valueOf = Integer.valueOf(i3);
            Object obj = linkedHashMap.get(valueOf);
            if (obj == null) {
                obj = new nyc(i3);
                linkedHashMap.put(valueOf, obj);
            }
            nyc nyc = (nyc) obj;
            if (z) {
                i = 32;
            } else {
                i = 16;
            }
            nyc.a(f, i, i2);
        }
    }

    public final nyc a(int i) {
        return (nyc) this.c.get(Integer.valueOf(i));
    }
}
