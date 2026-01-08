package com.oplus.aiunit.vision;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EglSource.kt */
/* loaded from: classes8.dex */
public interface d07 {

    /* compiled from: EglSource.kt */
    /* loaded from: classes8.dex */
    public interface a {

        /* renamed from: a  reason: collision with root package name */
        public static final C0143a f3068a = C0143a.f3069a;

        /* compiled from: EglSource.kt */
        /* renamed from: com.oplus.aiunit.vision.d07$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0143a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ C0143a f3069a = new C0143a();
            public static final b07 b;

            static {
                EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
                Intrinsics.checkNotNullExpressionValue(eGLContext, "EGL_NO_CONTEXT");
                Intrinsics.checkNotNullParameter(eGLContext, "eglContext");
                b = new b07(eGLContext);
            }
        }

        EGLContext a();
    }

    a a();

    void release();
}
