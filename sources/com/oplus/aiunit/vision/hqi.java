package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RemoveFromWidgetListBuilder.kt */
@SourceDebugExtension({"SMAP\nRemoveFromWidgetListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoveFromWidgetListBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/RemoveFromWidgetListBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,31:1\n1#2:32\n*E\n"})
/* loaded from: classes8.dex */
public final class hqi extends os {
    public List<fue> d = CollectionsKt.emptyList();
    public String e;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("path_list", this.d);
        hashMap.put("display_list_id", this.e);
        return hashMap;
    }
}
