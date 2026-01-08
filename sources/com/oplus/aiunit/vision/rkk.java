package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ShowGroupActionBuilder.kt */
@SourceDebugExtension({"SMAP\nShowGroupActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShowGroupActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/ShowGroupActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
/* loaded from: classes8.dex */
public final class rkk extends os {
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
