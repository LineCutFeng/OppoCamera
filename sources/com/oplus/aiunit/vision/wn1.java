package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseCloudStatusPref.kt */
/* loaded from: classes9.dex */
public final class wn1 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f11772a;

    static {
        StringBuilder sb = new StringBuilder();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        sb.append(context.getPackageName());
        sb.append("_cloud_sync_info");
        f11772a = sb.toString();
    }
}
