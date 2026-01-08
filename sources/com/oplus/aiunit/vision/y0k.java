package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* compiled from: SetAlbumCoverActionBuilder.kt */
/* loaded from: classes8.dex */
public final class y0k extends os {
    public String d;
    public ee0 e;
    public WeakReference<BaseFragment> f;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("cover_path", this.d);
        hashMap.put("album_cover_changeable", this.e);
        hashMap.put("fragment_ref", this.f);
        return hashMap;
    }
}
