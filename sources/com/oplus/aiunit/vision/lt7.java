package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FestivalCompletion.kt */
@SourceDebugExtension({"SMAP\nFestivalCompletion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FestivalCompletion.kt\ncom/oplus/gallery/framework/abilities/search/completion/FestivalCompletion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1549#2:95\n1620#2,3:96\n*S KotlinDebug\n*F\n+ 1 FestivalCompletion.kt\ncom/oplus/gallery/framework/abilities/search/completion/FestivalCompletion\n*L\n47#1:95\n47#1:96,3\n*E\n"})
/* loaded from: classes9.dex */
public final class lt7 extends eo1 {
    public final nt7 c;
    public final qfb d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lt7(Context context, nt7 nt7, qfb qfb) {
        super(context, qfb);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nt7, "festivalSelector");
        Intrinsics.checkNotNullParameter(qfb, "keywordCacheManager");
        this.c = nt7;
        this.d = qfb;
    }

    @Override // com.oplus.aiunit.vision.eo1, com.oplus.aiunit.vision.f7a
    public final List a(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        return c(str);
    }

    @Override // com.oplus.aiunit.vision.f7a
    public final int b() {
        return 2;
    }

    @Override // com.oplus.aiunit.vision.f7a
    public final ArrayList c(String str) {
        boolean z;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        qi8.d("Festival.complete");
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ArrayList<Pair> b = this.c.b(str);
        boolean z2 = false;
        if (b == null || b.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ConcurrentHashMap<String, q65> concurrentHashMap = this.b.j;
            if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                z2 = true;
            }
            if (z2) {
                qfb qfb = this.d;
                qfb.getClass();
                qfb.d.j = new ConcurrentHashMap<>(qfb.c.e(k25.f()));
                qfb.a();
            }
            if (concurrentHashMap != null) {
                for (Pair pair : b) {
                    if (concurrentHashMap.get(pair.first) != null) {
                        arrayList.add(pair);
                    }
                }
                StringBuilder sb = new StringBuilder("[complete] costTime:");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                kg8.e("Search.FestivalCompletion", sb.toString(), null);
                qi8.g();
            }
        }
        kg8.e("Search.FestivalCompletion", "[queryComplete] query:" + str + ", completeFestivals:" + arrayList, null);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair2 = (Pair) it.next();
            if (pair2 != null) {
                str2 = (String) pair2.first;
            } else {
                str2 = null;
            }
            if (pair2 != null) {
                str3 = (String) pair2.second;
            } else {
                str3 = null;
            }
            arrayList2.add(new y9i(str2, 10, str3, str));
        }
        return arrayList2;
    }
}
