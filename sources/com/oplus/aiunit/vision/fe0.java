package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumCreateMemoryActionBuilder.kt */
@SourceDebugExtension({"SMAP\nAlbumCreateMemoryActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumCreateMemoryActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/AlbumCreateMemoryActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,40:1\n1#2:41\n*E\n"})
/* loaded from: classes8.dex */
public final class fe0 extends os {
    public dh0 d;
    public WeakReference<BaseActivity> e;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("album_model", this.d);
        hashMap.put("activity", this.e);
        return hashMap;
    }
}
