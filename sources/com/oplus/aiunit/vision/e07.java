package com.oplus.aiunit.vision;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import com.oplus.aiunit.vision.d07;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EglSourceImpl.kt */
/* loaded from: classes8.dex */
public final class e07 implements d07 {

    /* renamed from: a  reason: collision with root package name */
    public kh9 f3493a;

    /* compiled from: EglSourceImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createEGLContext] create EGL environment for EGL Source";
        }
    }

    /* compiled from: EglSourceImpl.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[release] release EGL environment of EGL Source";
        }
    }

    @Override // com.oplus.aiunit.vision.d07
    public final d07.a a() {
        EGLContext eGLContext;
        b07 b07;
        synchronized (this) {
            if (this.f3493a == null) {
                cj.e("EglSourceImpl", a.INSTANCE);
                kh9 kh9 = new kh9();
                this.f3493a = kh9;
                kh9.g(null);
            }
            d07.a.C0143a aVar = d07.a.f3068a;
            kh9 kh92 = this.f3493a;
            if (kh92 != null) {
                eGLContext = kh92.c();
            } else {
                eGLContext = EGL14.EGL_NO_CONTEXT;
                Intrinsics.checkNotNull(eGLContext);
            }
            aVar.getClass();
            Intrinsics.checkNotNullParameter(eGLContext, "eglContext");
            b07 = new b07(eGLContext);
        }
        return b07;
    }

    @Override // com.oplus.aiunit.vision.d07
    public final void release() {
        cj.e("EglSourceImpl", b.INSTANCE);
        kh9 kh9 = this.f3493a;
        if (kh9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sourceEnvironment");
            kh9 = null;
        }
        kh9.i();
    }
}
