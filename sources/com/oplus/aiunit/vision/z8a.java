package com.oplus.aiunit.vision;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import com.oplus.gallery.photoeditor.editingvvm.olive.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IEditingAbility.kt */
/* loaded from: classes9.dex */
public interface z8a extends AutoCloseable {

    /* compiled from: IEditingAbility.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static c9a a(z8a z8a, e3a e3a, h.f fVar, Function1 function1, int i) {
            EGLContext eGLContext;
            if ((i & 1) != 0) {
                eGLContext = EGL14.EGL_NO_CONTEXT;
                Intrinsics.checkNotNullExpressionValue(eGLContext, "EGL_NO_CONTEXT");
            } else {
                eGLContext = null;
            }
            if ((i & 2) != 0) {
                e3a = new b9a();
            }
            a9a a9a = fVar;
            if ((i & 4) != 0) {
                a9a = a9a.INSTANCE;
            }
            return z8a.P4(eGLContext, e3a, a9a, function1);
        }
    }

    r96 P4(EGLContext eGLContext, e3a e3a, Function1 function1, Function1 function12);

    void r2(int i);
}
