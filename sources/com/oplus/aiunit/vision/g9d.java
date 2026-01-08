package com.oplus.aiunit.vision;

import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MoveToActionBuilder.kt */
@SourceDebugExtension({"SMAP\nMoveToActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoveToActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/MoveToActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
/* loaded from: classes8.dex */
public final class g9d extends os {
    public WeakReference<Fragment> e;
    public int g;
    public boolean h;
    public boolean j;
    public List<fue> d = CollectionsKt.emptyList();
    public String f = "";
    public int i = -1;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("path_list", this.d);
        hashMap.put("fragment_ref", this.e);
        hashMap.put("album_set_path", this.f);
        hashMap.put("items_media_type", Integer.valueOf(this.g));
        hashMap.put("is_from_timeline", Boolean.valueOf(this.h));
        hashMap.put("is_start_activity", Boolean.valueOf(this.j));
        hashMap.put("from_page", Integer.valueOf(this.i));
        return hashMap;
    }

    public final void e(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.e = new WeakReference<>(fragment);
    }
}
