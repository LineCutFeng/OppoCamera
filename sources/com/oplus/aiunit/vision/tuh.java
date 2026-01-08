package com.oplus.aiunit.vision;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import androidx.graphics.opengl.egl.EGLConfigAttributes;
import androidx.graphics.opengl.egl.EGLManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewSection.kt */
/* loaded from: classes10.dex */
public final class tuh extends Lambda implements Function1<EGLManager, EGLConfig> {
    public static final tuh INSTANCE = new tuh();

    public tuh() {
        super(1);
    }

    public final EGLConfig invoke(EGLManager eGLManager) {
        EGLConfigAttributes eGLConfigAttributes;
        Intrinsics.checkNotNullParameter(eGLManager, "$this$initGlConfig");
        if (ps7.i()) {
            eGLConfigAttributes = EGLConfigAttributes.RGBA_1010102;
        } else {
            eGLConfigAttributes = EGLConfigAttributes.RGBA_8888;
        }
        EGLConfig loadConfig = eGLManager.loadConfig(eGLConfigAttributes);
        if (loadConfig != null) {
            return loadConfig;
        }
        kg8.G(3, "PreviewSection", "[initRenderer] loadConfigError, errorCode:" + EGL14.eglGetError());
        EGLConfig loadConfig2 = eGLManager.loadConfig(EGLConfigAttributes.RGBA_8888);
        Intrinsics.checkNotNull(loadConfig2);
        return loadConfig2;
    }
}
