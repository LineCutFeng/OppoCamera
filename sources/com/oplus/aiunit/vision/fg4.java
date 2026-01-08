package com.oplus.aiunit.vision;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageSession.kt */
/* loaded from: classes9.dex */
public interface fg4 extends AutoCloseable {

    /* compiled from: CollageSession.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final EGLContext f4118a;

        public a() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.areEqual(this.f4118a, ((a) obj).f4118a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f4118a.hashCode();
        }

        public final String toString() {
            return "Config(sharedEGLContext=" + this.f4118a + ')';
        }

        public a(int i) {
            EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
            Intrinsics.checkNotNullExpressionValue(eGLContext, "EGL_NO_CONTEXT");
            Intrinsics.checkNotNullParameter(eGLContext, "sharedEGLContext");
            this.f4118a = eGLContext;
        }
    }

    String getId();
}
