package com.oplus.aiunit.vision;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SetWallpaperActionBuilder.kt */
@SourceDebugExtension({"SMAP\nSetWallpaperActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetWallpaperActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/SetWallpaperActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,36:1\n1#2:37\n*E\n"})
/* loaded from: classes8.dex */
public final class p1k extends os {
    public WeakReference<Activity> d;
    public fue e;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("activity", this.d);
        hashMap.put("img_path", this.e);
        return hashMap;
    }
}
