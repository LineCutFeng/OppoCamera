package com.oplus.aiunit.vision;

import android.app.Activity;
import android.net.Uri;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OpenInSystemPlayerActionBuilder.kt */
@SourceDebugExtension({"SMAP\nOpenInSystemPlayerActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenInSystemPlayerActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/OpenInSystemPlayerActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
/* loaded from: classes8.dex */
public final class bde extends os {
    public WeakReference<Activity> d;
    public long e;
    public Uri f;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("activity", this.d);
        hashMap.put("current_play_time", Long.valueOf(this.e));
        hashMap.put("video_uri", this.f);
        return hashMap;
    }
}
