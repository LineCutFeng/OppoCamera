package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* compiled from: CreateShareAlbumActionBuilder.kt */
/* loaded from: classes8.dex */
public final class by4 extends os {
    public WeakReference<BaseActivity> d;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("activity_ref", this.d);
        return hashMap;
    }
}
