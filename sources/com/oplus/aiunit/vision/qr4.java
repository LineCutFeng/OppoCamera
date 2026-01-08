package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Constants.kt */
/* loaded from: classes9.dex */
public final class qr4 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f9131a;
    public static final String b;

    static {
        StringBuilder sb = new StringBuilder();
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        sb.append(context.getFilesDir().getAbsoluteFile().toString());
        sb.append("/all_album_order");
        f9131a = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        Context context3 = zt4.f13129a;
        if (context3 != null) {
            context2 = context3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        sb2.append(context2.getFilesDir().getAbsoluteFile().toString());
        sb2.append("/other_album_order");
        b = sb2.toString();
    }
}
