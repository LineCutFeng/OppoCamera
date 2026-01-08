package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.List;

/* compiled from: AlbumHideOnTimeLinePageActionBuilder.kt */
/* loaded from: classes8.dex */
public final class qg0 extends os {
    public Integer d;
    public List<Integer> e;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("album_id", this.d);
        hashMap.put("album_ids", this.e);
        return hashMap;
    }
}
