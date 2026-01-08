package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CreateAlbumActionBuilder.kt */
/* loaded from: classes8.dex */
public final class yw4 extends os {
    public WeakReference<BaseFragment> d;
    public String e;
    public String f;
    public Integer g;
    public Integer h;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("fragment_ref", this.d);
        hashMap.put("target_album_name", this.e);
        hashMap.put("mime_type", this.f);
        hashMap.put("current_bucketid", this.g);
        hashMap.put("from_card_case_type", this.h);
        return hashMap;
    }

    public final void e(BaseFragment baseFragment) {
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        this.d = new WeakReference<>(baseFragment);
    }
}
