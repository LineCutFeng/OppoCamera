package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageBlobCacheService.kt */
/* loaded from: classes8.dex */
public final class nra {

    /* renamed from: a  reason: collision with root package name */
    public final String f7733a;
    public final String b;
    public final g62 c;

    public nra(Context context, String str, int i, int i2, int i3, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "cacheName");
        Intrinsics.checkNotNullParameter(str2, TriggerEvent.NOTIFICATION_TAG);
        this.f7733a = str;
        this.b = str2;
        this.c = bl5.d(context, str, i, i2, i3);
    }
}
