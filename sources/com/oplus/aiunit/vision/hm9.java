package com.oplus.aiunit.vision;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HEIFImageTransformActionBuilder.kt */
@SourceDebugExtension({"SMAP\nHEIFImageTransformActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HEIFImageTransformActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/HEIFImageTransformActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
/* loaded from: classes8.dex */
public final class hm9 extends os {
    public WeakReference<Activity> d;
    public qlc e;
    public t5o f;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("activity", this.d);
        hashMap.put("img_item", this.e);
        hashMap.put("session", this.f);
        return hashMap;
    }
}
