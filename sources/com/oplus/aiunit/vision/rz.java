package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiCompositionTrackHelper.kt */
/* loaded from: classes10.dex */
public final class rz {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f9698a;

    public static final void a(String str, int i) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        r8j.j(context, "pref_cast_file_name", str, i);
    }

    public static int b(String str) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return r8j.d(context, "pref_cast_file_name", str, 0);
    }
}
