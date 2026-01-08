package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MergeGroupActionBuilder.kt */
@SourceDebugExtension({"SMAP\nMergeGroupActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MergeGroupActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/MergeGroupActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,42:1\n1#2:43\n*E\n"})
/* loaded from: classes8.dex */
public final class eyc extends os {
    public boolean d;
    public List<fue> e = CollectionsKt.emptyList();

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("path_list", this.e);
        hashMap.put("show_enable", Boolean.valueOf(this.d));
        return hashMap;
    }
}
