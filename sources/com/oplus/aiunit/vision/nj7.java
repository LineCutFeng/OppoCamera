package com.oplus.aiunit.vision;

import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ExportVideoActionBuilder.kt */
@SourceDebugExtension({"SMAP\nExportVideoActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportVideoActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/ExportVideoActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
/* loaded from: classes8.dex */
public final class nj7 extends os {
    public WeakReference<Fragment> e;
    public boolean g;
    public List<fue> d = CollectionsKt.emptyList();
    public String f = "";

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("path", null);
        hashMap.put("path_list", this.d);
        hashMap.put("fragment_ref", this.e);
        hashMap.put("album_set_path", this.f);
        hashMap.put("is_from_photo_page", Boolean.valueOf(this.g));
        return hashMap;
    }
}
