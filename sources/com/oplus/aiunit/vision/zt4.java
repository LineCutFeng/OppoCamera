package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContextGetter.kt */
@SuppressLint({"StaticFieldLeak"})
/* loaded from: classes10.dex */
public final class zt4 {

    /* renamed from: a  reason: collision with root package name */
    public static Context f13129a;

    public static Context a() {
        Context context = f13129a;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }
}
