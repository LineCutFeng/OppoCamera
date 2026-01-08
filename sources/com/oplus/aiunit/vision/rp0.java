package com.oplus.aiunit.vision;

import com.oplus.andes.photos.kit.search.data.a;
import com.oplus.andes.photos.kit.search.data.b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AllResultSearchCompositeStrategy.kt */
@SourceDebugExtension({"SMAP\nAllResultSearchCompositeStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AllResultSearchCompositeStrategy.kt\ncom/oplus/andes/photos/kit/search/strategy/AllResultSearchCompositeStrategy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,34:1\n766#2:35\n857#2,2:36\n1855#2,2:38\n*S KotlinDebug\n*F\n+ 1 AllResultSearchCompositeStrategy.kt\ncom/oplus/andes/photos/kit/search/strategy/AllResultSearchCompositeStrategy\n*L\n26#1:35\n26#1:36,2\n27#1:38,2\n*E\n"})
/* loaded from: classes7.dex */
public final class rp0 implements lo4 {

    /* renamed from: a  reason: collision with root package name */
    public final pma f9563a;

    public rp0(pma pma) {
        Intrinsics.checkNotNullParameter(pma, "sqliteAbility");
        this.f9563a = pma;
    }

    @Override // com.oplus.aiunit.vision.lo4
    public final a a(String str, gbi gbi) {
        Intrinsics.checkNotNullParameter(gbi, "response");
        a aVar = new a();
        b bVar = new b(str);
        bVar.q = this.f9563a;
        Iterator it = gbi.f4511a.iterator();
        while (it.hasNext()) {
            ArrayList arrayList = ((add) it.next()).f1877a;
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (!((ev1) next).d.isEmpty()) {
                    arrayList2.add(next);
                }
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                bVar.f((ev1) it3.next());
            }
        }
        yzb.a("AllResultSearchCompositeStrategy", "[composite] andesSingleQueryResult: " + bVar);
        aVar.b(bVar);
        return aVar;
    }
}
