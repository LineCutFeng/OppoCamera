package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MemoryCompletion.kt */
@SourceDebugExtension({"SMAP\nMemoryCompletion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemoryCompletion.kt\ncom/oplus/gallery/framework/abilities/search/completion/MemoryCompletion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1549#2:83\n1620#2,3:84\n1549#2:87\n1620#2,3:88\n1855#2,2:91\n*S KotlinDebug\n*F\n+ 1 MemoryCompletion.kt\ncom/oplus/gallery/framework/abilities/search/completion/MemoryCompletion\n*L\n40#1:83\n40#1:84,3\n41#1:87\n41#1:88,3\n64#1:91,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ewc extends eo1 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ewc(Context context, qfb qfb) {
        super(context, qfb);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qfb, "keywordCacheManager");
    }

    @Override // com.oplus.aiunit.vision.eo1, com.oplus.aiunit.vision.f7a
    public final List a(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        return c(str);
    }

    @Override // com.oplus.aiunit.vision.f7a
    public final int b() {
        return 7;
    }

    @Override // com.oplus.aiunit.vision.f7a
    public final ArrayList c(String str) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        List<tsc> e = e(str);
        StringBuilder a2 = yxh.a("[queryComplete] query:", str, ", completeMemories:");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(e, 10));
        ArrayList arrayList2 = (ArrayList) e;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(((tsc) it.next()).c);
        }
        a2.append(arrayList);
        kg8.e("Search.MemoryCompletion", a2.toString(), null);
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(e, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            tsc tsc = (tsc) it2.next();
            arrayList3.add(new y9i(tsc.c, 160, String.valueOf(tsc.b), str));
        }
        return arrayList3;
    }

    public final List<tsc> e(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        qi8.d("Memory.complete");
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        List<tsc> list = this.b.l;
        if (list != null) {
            wij d = d(str);
            for (tsc tsc : list) {
                String str2 = tsc.c;
                if (str2 == null || str2.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    String lowerCase = str2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (d.b(lowerCase, str)) {
                        arrayList.add(tsc);
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("[complete] costTime:");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.e("Search.MemoryCompletion", sb.toString(), null);
        qi8.g();
        return arrayList;
    }
}
