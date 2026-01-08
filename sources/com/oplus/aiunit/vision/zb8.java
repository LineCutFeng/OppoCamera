package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FreeFromGroupActionBuilder.kt */
@SourceDebugExtension({"SMAP\nFreeFromGroupActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FreeFromGroupActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/FreeFromGroupActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
/* loaded from: classes8.dex */
public final class zb8 extends os {
    public List<fue> d = CollectionsKt.emptyList();
    public long e = -1;
    public int f = -1;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("path_list", this.d);
        hashMap.put("group_id", Long.valueOf(this.e));
        hashMap.put("album_set_type", Integer.valueOf(this.f));
        return hashMap;
    }
}
