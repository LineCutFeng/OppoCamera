package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* compiled from: RecycleActionBuilder.kt */
/* loaded from: classes8.dex */
public final class jji extends os {
    public List<fue> d = CollectionsKt.emptyList();
    public Boolean e;
    public Boolean f;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("file_path_list", this.d);
        hashMap.put("recycle_cshot_collection", this.e);
        hashMap.put("recycle_albums", this.f);
        return hashMap;
    }
}
