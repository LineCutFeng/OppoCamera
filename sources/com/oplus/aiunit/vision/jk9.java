package com.oplus.aiunit.vision;

import androidx.opengl.EGLExt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GxSyncFencer.kt */
/* loaded from: classes8.dex */
public final class jk9 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5930a;

    public jk9(jh9 jh9) {
        boolean z;
        Intrinsics.checkNotNullParameter(jh9, "gxEnv");
        if (!jh9.a().contains(EGLExt.EGL_KHR_FENCE_SYNC) || !jh9.a().contains(EGLExt.EGL_ANDROID_NATIVE_FENCE_SYNC)) {
            z = false;
        } else {
            z = true;
        }
        this.f5930a = z;
    }
}
