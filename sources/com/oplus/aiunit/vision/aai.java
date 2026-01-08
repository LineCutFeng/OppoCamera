package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.MatrixCursor;
import com.oplus.gallery.framework.abilities.search.cvgraph.bean.LabelQueryEntry;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: QueryDispatcher.kt */
@SourceDebugExtension({"SMAP\nQueryDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QueryDispatcher.kt\ncom/oplus/gallery/framework/abilities/search/query/QueryDispatcher\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,354:1\n13309#2,2:355\n13309#2,2:360\n13309#2,2:364\n1864#3,3:357\n37#4,2:362\n*S KotlinDebug\n*F\n+ 1 QueryDispatcher.kt\ncom/oplus/gallery/framework/abilities/search/query/QueryDispatcher\n*L\n113#1:355,2\n295#1:360,2\n323#1:364,2\n194#1:357,3\n308#1:362,2\n*E\n"})
/* loaded from: classes9.dex */
public final class aai {

    /* renamed from: a  reason: collision with root package name */
    public final qfb f1840a;
    public final xgi b;
    public final hw8 c;
    public final vjb d;
    public final nt7 e;
    public final xka f;

    public aai(qfb qfb, xgi xgi, hw8 hw8, vjb vjb, nt7 nt7, xka xka) {
        Intrinsics.checkNotNullParameter(qfb, "keywordCacheManager");
        Intrinsics.checkNotNullParameter(xgi, "searchRecommendCacheManager");
        Intrinsics.checkNotNullParameter(hw8, "geoCacheService");
        Intrinsics.checkNotNullParameter(vjb, "labelSelector");
        Intrinsics.checkNotNullParameter(nt7, "festivalSelector");
        Intrinsics.checkNotNullParameter(xka, "iSearch");
        this.f1840a = qfb;
        this.b = xgi;
        this.c = hw8;
        this.d = vjb;
        this.e = nt7;
        this.f = xka;
    }

    public static int a(String str) {
        if (StringsKt__StringsJVMKt.startsWith$default(str, amj.s, false, 2, null)) {
            return 16;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, amj.u, false, 2, null)) {
            return 32;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, amj.y, false, 2, null)) {
            return 8;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "recommend/filter/child_label", false, 2, null)) {
            return 64;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, amj.z, false, 2, null)) {
            return 128;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, amj.B, false, 2, null)) {
            return 1;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, amj.A, false, 2, null)) {
            return 2;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, amj.D, false, 2, null)) {
            return 4;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, amj.E, false, 2, null)) {
            return 1024;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, amj.C, false, 2, null)) {
            return 16384;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, amj.F, false, 2, null)) {
            return 2048;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, amj.G, false, 2, null)) {
            return 256;
        }
        return -1;
    }

    public static MatrixCursor b(Context context, String str) {
        ucd ucd = new ucd();
        long currentTimeMillis = System.currentTimeMillis();
        gsk gsk = new gsk(str);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (pib.b(context)) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "singleKeyword");
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            if (pib.b == null) {
                kg8.l("LabelGraphSearchAbility", 3, "fuzzySearchForKit cvDatabase is null ", null);
            } else {
                kg8.b("LabelGraphSearchAbility", 3, "fuzzySearchForKit Start fuzzySearch. " + str);
                long currentTimeMillis2 = System.currentTimeMillis();
                LabelQueryEntry labelQueryEntry = new LabelQueryEntry(str);
                pib pib = pib.f8516a;
                pib.c(context, labelQueryEntry, linkedHashSet2);
                kg8.i("LabelGraphSearchAbility", new oib(str, currentTimeMillis2), 2);
            }
            linkedHashSet.addAll(linkedHashSet2);
        }
        if (bi8.V()) {
            kg8.e("Search.QueryDispatcher", "[getSuggestionWordResult] singleKeyword:" + str + ", labelNames:" + linkedHashSet, null);
        }
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        int i = 0;
        for (Object obj : linkedHashSet) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str2 = (String) obj;
            if (i < 3) {
                linkedHashSet3.add(str2);
            }
            i = i2;
        }
        gsk.b(linkedHashSet3);
        ucd.a(gsk);
        kg8.e("Search.QueryDispatcher", "[getSuggestionWordResult] costTime:" + (System.currentTimeMillis() - currentTimeMillis), null);
        return ucd.d();
    }
}
