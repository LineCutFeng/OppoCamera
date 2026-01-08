package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditMultipleVideoActionBuilder.kt */
@SourceDebugExtension({"SMAP\nEditMultipleVideoActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditMultipleVideoActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/EditMultipleVideoActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1#2:52\n*E\n"})
/* loaded from: classes8.dex */
public final class p26 extends os {
    public List<fue> d = CollectionsKt.emptyList();
    public WeakReference<BaseFragment> e;
    public String f;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("path_list", this.d);
        hashMap.put("fragment_ref", this.e);
        hashMap.put("current_page", this.f);
        return hashMap;
    }
}
