package com.oplus.aiunit.vision;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GxTools.kt */
/* loaded from: classes8.dex */
public final class uk9 {
    public static final boolean a(EGLContext eGLContext) {
        Intrinsics.checkNotNullParameter(eGLContext, "<this>");
        if (Intrinsics.areEqual(eGLContext, EGL14.EGL_NO_CONTEXT) || eGLContext.getNativeHandle() == 0) {
            return false;
        }
        return true;
    }
}
