package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.watermark.conifg.RestrictWatermarkResourceType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RestrictWatermarkResourcesLoadingTemplate.kt */
@SourceDebugExtension({"SMAP\nRestrictWatermarkResourcesLoadingTemplate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestrictWatermarkResourcesLoadingTemplate.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/net/ResourceDownloadListener$styleDownloadMap$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,608:1\n215#2:609\n216#2:612\n1855#3,2:610\n*S KotlinDebug\n*F\n+ 1 RestrictWatermarkResourcesLoadingTemplate.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/net/ResourceDownloadListener$styleDownloadMap$2\n*L\n559#1:609\n559#1:612\n561#1:610,2\n*E\n"})
/* loaded from: classes9.dex */
public final class lxi extends Lambda implements Function0<Map<String, Map<String, Integer>>> {
    final /* synthetic */ mxi this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lxi(mxi mxi) {
        super(0);
        this.this$0 = mxi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Map<String, Map<String, Integer>> invoke() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ArrayList<f3j>> entry : this.this$0.b.entrySet()) {
            String key = entry.getKey();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (f3j f3j : entry.getValue()) {
                if (f3j.c != RestrictWatermarkResourceType.NONE.getValue() && !mxi.b(f3j)) {
                    linkedHashMap2.put(f3j.d, 0);
                }
            }
            linkedHashMap.put(key, linkedHashMap2);
        }
        return linkedHashMap;
    }
}
