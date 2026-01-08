package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* compiled from: DeleteRecycledActionBuilder.kt */
/* loaded from: classes8.dex */
public final class id5 extends os {
    public List<fue> d = CollectionsKt.emptyList();
    public Boolean e;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("file_path_list", this.d);
        hashMap.put("delete_all_recycled", this.e);
        hashMap.put("delete_cshot_collection", null);
        return hashMap;
    }
}
