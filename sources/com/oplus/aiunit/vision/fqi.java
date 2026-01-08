package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RemoveFromLabelActionBuilder.kt */
@SourceDebugExtension({"SMAP\nRemoveFromLabelActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoveFromLabelActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/RemoveFromLabelActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
/* loaded from: classes8.dex */
public final class fqi extends os {
    public List<fue> d = CollectionsKt.emptyList();
    public int e = -1;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("path_list", this.d);
        hashMap.put("label_id", Integer.valueOf(this.e));
        return hashMap;
    }
}
