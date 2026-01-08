package com.oplus.aiunit.vision;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HDRVideoTransformActionBuilder.kt */
@SourceDebugExtension({"SMAP\nHDRVideoTransformActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HDRVideoTransformActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/HDRVideoTransformActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,42:1\n1#2:43\n*E\n"})
/* loaded from: classes8.dex */
public final class vl9 extends os {
    public WeakReference<Activity> d;
    public qlc e;
    public t5o f;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("activity", this.d);
        hashMap.put("session", this.f);
        hashMap.put("video_item", this.e);
        return hashMap;
    }
}
