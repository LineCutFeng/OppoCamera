package com.oplus.aiunit.vision;

import androidx.fragment.app.Fragment;
import androidx.media.MediaBrowserServiceCompat;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SetOliveStatusActionBuilder.kt */
@SourceDebugExtension({"SMAP\nSetOliveStatusActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetOliveStatusActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/SetOliveStatusActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
/* loaded from: classes8.dex */
public final class l1k extends os {
    public WeakReference<Fragment> d;
    public boolean e = true;
    public qlc f;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put(MediaBrowserServiceCompat.KEY_MEDIA_ITEM, this.f);
        hashMap.put("olive_enable", Boolean.valueOf(this.e));
        hashMap.put("fragment_ref", this.d);
        return hashMap;
    }
}
