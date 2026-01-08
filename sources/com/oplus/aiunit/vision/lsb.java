package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* compiled from: LnsShareActionBuilder.kt */
/* loaded from: classes8.dex */
public final class lsb extends os {
    public Uri d;
    public WeakReference<BaseFragment> e;
    public String f;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("action_lns_share_file_uri", this.d);
        hashMap.put("action_lns_share_fragment_ref", this.e);
        hashMap.put("action_lns_share_mine_type", this.f);
        return hashMap;
    }
}
