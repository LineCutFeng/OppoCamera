package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.menuoperation.MoveAlbumAction$OperationType;
import com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* compiled from: MoveAlbumActionBuilder.kt */
/* loaded from: classes8.dex */
public final class h8d extends os {
    public List<fue> d = CollectionsKt.emptyList();
    public AlbumMovable e;
    public MoveAlbumAction$OperationType f;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("album_index_list", this.d);
        hashMap.put("operation_type", this.f);
        hashMap.put("album_movable", this.e);
        return hashMap;
    }
}
