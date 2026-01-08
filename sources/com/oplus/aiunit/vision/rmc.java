package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: MediaSelectEngine.kt */
@SourceDebugExtension({"SMAP\nMediaSelectEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaSelectEngine.kt\ncom/oplus/gallery/framework/abilities/scan/seniorselect/engine/MediaSelectEngine\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,312:1\n766#2:313\n857#2,2:314\n766#2:316\n857#2,2:317\n1549#2:319\n1620#2,3:320\n819#2:323\n847#2,2:324\n1549#2:326\n1620#2,3:327\n766#2:330\n857#2,2:331\n1549#2:333\n1620#2,3:334\n1549#2:341\n1620#2,3:342\n1603#2,9:345\n1855#2:354\n1856#2:356\n1612#2:357\n1855#2:358\n1549#2:360\n1620#2,3:361\n1856#2:364\n1549#2:367\n1620#2,2:368\n1549#2:370\n1620#2,3:371\n1622#2:374\n1855#2,2:375\n125#3:337\n152#3,3:338\n215#3,2:365\n1#4:355\n1#4:359\n*S KotlinDebug\n*F\n+ 1 MediaSelectEngine.kt\ncom/oplus/gallery/framework/abilities/scan/seniorselect/engine/MediaSelectEngine\n*L\n124#1:313\n124#1:314,2\n127#1:316\n127#1:317,2\n127#1:319\n127#1:320,3\n137#1:323\n137#1:324,2\n155#1:326\n155#1:327,3\n184#1:330\n184#1:331,2\n187#1:333\n187#1:334,3\n195#1:341\n195#1:342,3\n214#1:345,9\n214#1:354\n214#1:356\n214#1:357\n222#1:358\n227#1:360\n227#1:361,3\n222#1:364\n263#1:367\n263#1:368,2\n264#1:370\n264#1:371,3\n263#1:374\n275#1:375,2\n190#1:337\n190#1:338,3\n244#1:365,2\n214#1:355\n*E\n"})
/* loaded from: classes9.dex */
public final class rmc {

    /* renamed from: a  reason: collision with root package name */
    public boolean f9535a;
    public final fxj b;
    public final fnk c;
    public final xab d;
    public final a6l e;
    public String f;

    /* compiled from: MediaSelectEngine.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "filter. Can't get senior result. Skip.";
        }
    }

    public rmc(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        axj axj = axj.INSTANCE;
        Intrinsics.checkNotNullParameter(axj, PluginConfig.XML_ATTR_CREATOR);
        Intrinsics.checkNotNull(axj);
        this.b = axj.invoke((axj) context);
        Intrinsics.checkNotNullParameter(context, "context");
        enk enk = enk.INSTANCE;
        Intrinsics.checkNotNullParameter(enk, PluginConfig.XML_ATTR_CREATOR);
        Intrinsics.checkNotNull(enk);
        this.c = enk.invoke((enk) context);
        Intrinsics.checkNotNullParameter(context, "context");
        wab wab = wab.INSTANCE;
        Intrinsics.checkNotNullParameter(wab, PluginConfig.XML_ATTR_CREATOR);
        Intrinsics.checkNotNull(wab);
        this.d = wab.invoke((wab) context);
        Intrinsics.checkNotNullParameter(context, "context");
        z5l z5l = z5l.INSTANCE;
        Intrinsics.checkNotNullParameter(z5l, PluginConfig.XML_ATTR_CREATOR);
        Intrinsics.checkNotNull(z5l);
        this.e = z5l.invoke((z5l) context);
    }

    public static LinkedHashMap a(Map map, Set set, float f) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            float floatValue = ((Number) entry.getValue()).floatValue();
            if (floatValue >= f && set.contains(str)) {
                floatValue = RangesKt.coerceAtMost(floatValue + 0.5f, 5.0f);
            }
            linkedHashMap.put(str, Float.valueOf(floatValue));
        }
        return linkedHashMap;
    }

    public static LinkedHashMap b(ArrayList arrayList, ArrayList arrayList2) {
        Integer num;
        int i;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (true) {
            Pair pair = null;
            if (!it.hasNext()) {
                break;
            }
            qlc qlc = (qlc) it.next();
            if (qlc instanceof a5h) {
                a5h a5h = (a5h) qlc;
                if (a5h.s0 != -1) {
                    pair = TuplesKt.to(a5h.j, qlc);
                }
            }
            if (pair != null) {
                arrayList3.add(pair);
            }
        }
        Map map = MapsKt.toMap(arrayList3);
        uwj.f11008a.getClass();
        int d = uwj.d() + 1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Ref.IntRef intRef = new Ref.IntRef();
            List<String> list = (List) it2.next();
            Iterator it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    num = null;
                    break;
                }
                a5h a5h2 = (a5h) map.get((String) it3.next());
                if (a5h2 != null) {
                    num = Integer.valueOf(a5h2.s0);
                    continue;
                } else {
                    num = null;
                    continue;
                }
                if (num != null) {
                    break;
                }
            }
            if (num != null) {
                i = num.intValue();
            } else {
                i = -1;
            }
            intRef.element = i;
            if (i < 0) {
                intRef.element = d;
                d++;
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (String str : list) {
                arrayList4.add(TuplesKt.to(str, Integer.valueOf(intRef.element)));
            }
            MapsKt__MapsKt.putAll(linkedHashMap, arrayList4);
        }
        return linkedHashMap;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:157:0x0491 */
    /* JADX WARN: Type inference failed for: r4v5, types: [T, java.util.HashMap] */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x02e4  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x02f8  */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x05fc  */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x0601  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x01ac  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x01b8  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x01c3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.aiunit.vision.ywj> c(java.util.List<? extends com.oplus.aiunit.vision.qlc> r33) {
        /*
        // Method dump skipped, instructions count: 2254
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rmc.c(java.util.List):java.util.List");
    }
}
