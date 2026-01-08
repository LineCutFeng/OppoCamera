package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.basebiz.R$string;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumSelectFileActionBuilder.kt */
@SourceDebugExtension({"SMAP\nSharedAlbumSelectFileActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumSelectFileActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/SharedAlbumSelectFileActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,64:1\n1#2:65\n*E\n"})
/* loaded from: classes8.dex */
public final class bfk extends os {
    public WeakReference<Activity> d;
    public int e;
    public long f;
    public int g = R$string.base_select_max_count_limit_toast;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("activity_ref", this.d);
        hashMap.put("max-count-limit", Integer.valueOf(this.e));
        hashMap.put("max-size-limit", Long.valueOf(this.f));
        hashMap.put("single-image-max-size-limit", 52428800L);
        hashMap.put("single-video-max-size-limit", 209715200L);
        hashMap.put("count_limit_hint_maximum", Integer.valueOf(this.g));
        return hashMap;
    }
}
