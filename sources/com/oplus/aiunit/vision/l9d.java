package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* compiled from: MoveToCardCaseActionBuilder.kt */
/* loaded from: classes8.dex */
public final class l9d extends os {
    public WeakReference<BaseFragment> d;
    public y53 e;
    public List<fue> f = CollectionsKt.emptyList();

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("fragment_ref", this.d);
        hashMap.put("movable_count_set", this.e);
        hashMap.put("movable_paths", this.f);
        return hashMap;
    }
}
