package com.oplus.aiunit.vision;

import androidx.media.MediaBrowserServiceCompat;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* compiled from: SharedMediaUploadFailedTipActionBuilder.kt */
/* loaded from: classes8.dex */
public final class rik extends os {
    public WeakReference<BaseActivity> d;
    public nik e;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("activity", this.d);
        hashMap.put(MediaBrowserServiceCompat.KEY_MEDIA_ITEM, this.e);
        return hashMap;
    }
}
