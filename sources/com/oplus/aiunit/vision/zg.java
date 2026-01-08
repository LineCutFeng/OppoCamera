package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.core.data.DetectData;
import com.oplus.aiunit.toolkits.AISettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIUnitDetectDataHandler.kt */
@SourceDebugExtension({"SMAP\nAIUnitDetectDataHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIUnitDetectDataHandler.kt\ncom/oplus/gallery/framework/abilities/config/configWriter/AIUnitDetectDataHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n800#2,11:120\n1549#2:131\n1620#2,3:132\n1855#2,2:135\n1855#2,2:137\n*S KotlinDebug\n*F\n+ 1 AIUnitDetectDataHandler.kt\ncom/oplus/gallery/framework/abilities/config/configWriter/AIUnitDetectDataHandler\n*L\n35#1:120,11\n36#1:131\n36#1:132,3\n39#1:135,2\n44#1:137,2\n*E\n"})
/* loaded from: classes9.dex */
public final class zg implements k7a<DetectData> {

    /* renamed from: a  reason: collision with root package name */
    public final List<Class<? extends dg5>> f12981a = CollectionsKt.listOf((Object[]) new Class[]{ii.class, kg5.class});

    /* Return type fixed from 'java.util.List<java.lang.Class<? extends com.oplus.aiunit.vision.dg5>>' to match base method */
    @Override // com.oplus.aiunit.vision.k7a
    public final List<Class<? extends yp4<DetectData>>> a() {
        return this.f12981a;
    }

    @Override // com.oplus.aiunit.vision.k7a
    public final void b(Context context, m7a m7a, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(m7a, "configAbility");
        Intrinsics.checkNotNullParameter(arrayList, "configs");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof dg5) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((dg5) it.next()).b);
        }
        Set set = CollectionsKt.toSet(arrayList3);
        long currentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (DetectData detectData : AISettings.INSTANCE.getDetectDataList(context, new ArrayList<>(CollectionsKt.toList(set)), null)) {
            linkedHashMap.put(detectData.getDetectName(), detectData);
            kg8.b("AIUnitDetectDataHandler", 3, "[process] detectData:" + detectData);
        }
        StringBuilder sb = new StringBuilder("[process] cost time:");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(" ms");
        kg8.e("AIUnitDetectDataHandler", sb.toString(), null);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            dg5 dg5 = (dg5) it2.next();
            DetectData detectData2 = (DetectData) linkedHashMap.get(dg5.b);
            if (detectData2 != null) {
                dg5.a(m7a, detectData2);
            }
        }
    }
}
