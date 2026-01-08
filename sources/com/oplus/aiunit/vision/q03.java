package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CaptionEngineProxy.kt */
@SourceDebugExtension({"SMAP\nCaptionEngineProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionEngineProxy.kt\ncom/oplus/andes/photos/kit/search/component/CaptionEngineProxy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,289:1\n1477#2:290\n1502#2,3:291\n1505#2,3:301\n1549#2:304\n1620#2,3:305\n1549#2:308\n1620#2,3:309\n1655#2,8:313\n1549#2:321\n1620#2,3:322\n372#3,7:294\n1#4:312\n*S KotlinDebug\n*F\n+ 1 CaptionEngineProxy.kt\ncom/oplus/andes/photos/kit/search/component/CaptionEngineProxy\n*L\n122#1:290\n122#1:291,3\n122#1:301,3\n175#1:304\n175#1:305,3\n176#1:308\n176#1:309,3\n237#1:313,8\n237#1:321\n237#1:322,3\n122#1:294,7\n*E\n"})
/* loaded from: classes7.dex */
public final class q03 {
    public static final Lazy<q03> e = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public m5a f8765a;
    public pma b;
    public float c = 1.0f;
    public boolean d;

    /* compiled from: CaptionEngineProxy.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<q03> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final q03 invoke() {
            return new q03();
        }
    }

    /* compiled from: CaptionEngineProxy.kt */
    /* loaded from: classes7.dex */
    public static final class b {
        public static q03 a() {
            return q03.e.getValue();
        }
    }

    public final void a(o03 o03, skj skj, List list, ArrayList arrayList, int i) {
        String str;
        Integer num;
        p03 p03 = new p03();
        Intrinsics.checkNotNullParameter(o03, "<set-?>");
        p03.c = o03;
        if (i == 1) {
            str = eq.a(o03.d, "_original");
        } else {
            str = eq.a(o03.d, "_location_time");
        }
        p03.b = str;
        p03.f3857a = o03.b;
        p03.e = this.b;
        List<Pair> list2 = list;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (Pair pair : list2) {
            arrayList2.add(Long.valueOf(((Number) pair.getFirst()).longValue() % ((long) 100000000)));
        }
        long[] longArray = CollectionsKt.toLongArray(arrayList2);
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (Pair pair2 : list2) {
            arrayList3.add(Float.valueOf(((Number) pair2.getSecond()).floatValue()));
        }
        float[] floatArray = CollectionsKt.toFloatArray(arrayList3);
        Intrinsics.checkNotNullParameter(longArray, "idArray");
        Intrinsics.checkNotNullParameter(floatArray, "scoreArray");
        Intrinsics.checkNotNullParameter(skj.d, "textEmbedding");
        if (longArray == null || floatArray == null || longArray.length != floatArray.length) {
            Integer num2 = null;
            if (longArray != null) {
                num = Integer.valueOf(longArray.length);
            } else {
                num = null;
            }
            if (floatArray != null) {
                num2 = Integer.valueOf(floatArray.length);
            }
            yzb.h("CaptionEngineProxy", "[convertEmbeddingResult] imgIdsSize: " + num + ", imgScoreSize: " + num2);
        } else {
            Function1[] function1Arr = {r03.INSTANCE, s03.INSTANCE};
            HashSet hashSet = new HashSet();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : CollectionsKt.sortedWith(CollectionsKt.zip(ArraysKt.toList(longArray), ArraysKt.toList(floatArray)), ComparisonsKt.compareBy(function1Arr))) {
                if (hashSet.add(Long.valueOf(((Number) ((Pair) obj).getFirst()).longValue()))) {
                    arrayList4.add(obj);
                }
            }
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                Pair pair3 = (Pair) it.next();
                arrayList5.add(new xt0((int) ((Number) pair3.getFirst()).longValue(), 1, ((Number) pair3.getSecond()).floatValue(), st0.c(((Number) pair3.getSecond()).floatValue(), 262144), 3706));
            }
            String str2 = pq4.f8611a.h;
            p03.d.addAll(arrayList5);
        }
        String simpleName = o03.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        ng1.a(simpleName, "query = " + o03.c + ",contentType = " + i, p03.d);
        arrayList.add(p03);
    }

    public final float b() {
        boolean z;
        Float Q;
        long currentTimeMillis = System.currentTimeMillis();
        float f = 1.0f;
        if (this.c == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            m5a m5a = this.f8765a;
            if (!(m5a == null || (Q = m5a.Q()) == null)) {
                f = Q.floatValue();
            }
            this.c = f;
        }
        float f2 = this.c;
        String f3 = yzb.f(currentTimeMillis);
        yzb.a("CaptionEngineProxy", "[getThreshold] embeddingThreshold: " + f2 + ", cost time: " + f3);
        return this.c;
    }
}
