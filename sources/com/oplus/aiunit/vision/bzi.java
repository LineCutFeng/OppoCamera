package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* compiled from: RestoreRecycledActionBuilder.kt */
/* loaded from: classes8.dex */
public final class bzi extends os {
    public List<fue> d = CollectionsKt.emptyList();
    public Boolean e;
    public Boolean f;
    public WeakReference<BaseActivity> g;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("file_path_list", this.d);
        hashMap.put("restore_cshot_collection", this.e);
        hashMap.put("restore_all_recycled", this.f);
        hashMap.put("activity", this.g);
        return hashMap;
    }
}
