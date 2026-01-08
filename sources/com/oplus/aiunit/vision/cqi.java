package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* compiled from: RemoveFavoritesActionBuilder.kt */
/* loaded from: classes8.dex */
public final class cqi extends os {
    public List<String> d = CollectionsKt.emptyList();

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("file_path_list", this.d);
        return hashMap;
    }
}
