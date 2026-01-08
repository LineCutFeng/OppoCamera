package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: PersonCompletion.kt */
@SourceDebugExtension({"SMAP\nPersonCompletion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonCompletion.kt\ncom/oplus/gallery/framework/abilities/search/completion/PersonCompletion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,86:1\n1549#2:87\n1620#2,3:88\n1549#2:91\n1620#2,3:92\n1238#2,4:97\n453#3:95\n403#3:96\n*S KotlinDebug\n*F\n+ 1 PersonCompletion.kt\ncom/oplus/gallery/framework/abilities/search/completion/PersonCompletion\n*L\n40#1:87\n40#1:88,3\n41#1:91\n41#1:92,3\n67#1:97,4\n67#1:95\n67#1:96\n*E\n"})
/* loaded from: classes9.dex */
public final class qxe extends eo1 {
    public final qfb c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qxe(Context context, qfb qfb) {
        super(context, qfb);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qfb, "keywordCacheManager");
        this.c = qfb;
    }

    @Override // com.oplus.aiunit.vision.eo1, com.oplus.aiunit.vision.f7a
    public final List a(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        return c(str);
    }

    @Override // com.oplus.aiunit.vision.f7a
    public final int b() {
        return 5;
    }

    @Override // com.oplus.aiunit.vision.f7a
    public final ArrayList c(String str) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        List<ojk> e = e(str);
        StringBuilder a2 = yxh.a("[queryComplete] query:", str, ", completePersons:");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(e, 10));
        ArrayList arrayList2 = (ArrayList) e;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(((ojk) it.next()).b);
        }
        a2.append(arrayList);
        kg8.e("Search.PersonCompletion", a2.toString(), null);
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(e, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ojk ojk = (ojk) it2.next();
            arrayList3.add(new y9i(ojk.b, 144, String.valueOf(ojk.f8090a), str));
        }
        return arrayList3;
    }

    public final List<ojk> e(String str) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        qi8.d("Person.complete");
        long currentTimeMillis = System.currentTimeMillis();
        mfb mfb = this.b;
        ConcurrentHashMap<Integer, String> concurrentHashMap = mfb.g;
        boolean z3 = false;
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.c.e(true);
        }
        ArrayList arrayList = new ArrayList();
        if (str.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (StringsKt.trim((CharSequence) str).toString().length() > 0) {
                z3 = true;
            }
            if (z3) {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String obj = StringsKt.trim((CharSequence) lowerCase).toString();
                wij d = d(str);
                ConcurrentHashMap<Integer, String> concurrentHashMap2 = mfb.g;
                if (concurrentHashMap2 != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(concurrentHashMap2.size()));
                    Iterator<T> it = concurrentHashMap2.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        Object key = entry.getKey();
                        int intValue = ((Number) entry.getKey()).intValue();
                        String str2 = (String) entry.getValue();
                        String lowerCase2 = str2.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        if (d.b(lowerCase2, obj)) {
                            ojk ojk = new ojk();
                            ojk.f8090a = intValue;
                            ojk.b = str2;
                            arrayList.add(ojk);
                        }
                        linkedHashMap.put(key, Unit.INSTANCE);
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("[complete] costTime:");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.e("Search.PersonCompletion", sb.toString(), null);
        qi8.g();
        return arrayList;
    }
}
