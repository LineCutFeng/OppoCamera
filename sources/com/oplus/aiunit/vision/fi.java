package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.core.data.SceneData;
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

/* compiled from: AIUnitSceneDataHandler.kt */
@SourceDebugExtension({"SMAP\nAIUnitSceneDataHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIUnitSceneDataHandler.kt\ncom/oplus/gallery/framework/abilities/config/configWriter/AIUnitSceneDataHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n800#2,11:103\n1549#2:114\n1620#2,3:115\n1855#2,2:118\n1855#2,2:120\n*S KotlinDebug\n*F\n+ 1 AIUnitSceneDataHandler.kt\ncom/oplus/gallery/framework/abilities/config/configWriter/AIUnitSceneDataHandler\n*L\n33#1:103,11\n34#1:114\n34#1:115,3\n37#1:118,2\n50#1:120,2\n*E\n"})
/* loaded from: classes9.dex */
public final class fi implements k7a<SceneData> {

    /* renamed from: a  reason: collision with root package name */
    public final List<Class<? extends gfj>> f4150a = CollectionsKt.listOf((Object[]) new Class[]{w5n.class, au5.class});

    /* Return type fixed from 'java.util.List<java.lang.Class<? extends com.oplus.aiunit.vision.gfj>>' to match base method */
    @Override // com.oplus.aiunit.vision.k7a
    public final List<Class<? extends yp4<SceneData>>> a() {
        return this.f4150a;
    }

    @Override // com.oplus.aiunit.vision.k7a
    public final void b(Context context, m7a m7a, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(m7a, "configAbility");
        Intrinsics.checkNotNullParameter(arrayList, "configs");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof gfj) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((gfj) it.next()).b);
        }
        Set<String> set = CollectionsKt.toSet(arrayList3);
        long currentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : set) {
            SceneData sceneData$default = AISettings.getSceneData$default(context, str, null, 4, null);
            if (sceneData$default != null) {
                linkedHashMap.put(sceneData$default.getSceneName(), sceneData$default);
                kg8.e("AIUnitSceneDataHandler", "[process] sceneData:{sceneName=" + sceneData$default.getSceneName() + ", support=" + sceneData$default.getSupport() + ", downloadType=" + sceneData$default.getDownloadType() + ", fullDownloadSize=" + sceneData$default.getFullDownloadSize() + '}', null);
            }
        }
        StringBuilder sb = new StringBuilder("[process] process cost time:");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(" ms");
        kg8.e("AIUnitSceneDataHandler", sb.toString(), null);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            gfj gfj = (gfj) it2.next();
            SceneData sceneData = (SceneData) linkedHashMap.get(gfj.b);
            if (sceneData != null) {
                gfj.a(m7a, sceneData);
            }
        }
    }
}
