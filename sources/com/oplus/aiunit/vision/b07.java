package com.oplus.aiunit.vision;

import android.opengl.EGLContext;
import com.oplus.aiunit.vision.d07;

/* compiled from: EglSource.kt */
/* loaded from: classes8.dex */
public final class b07 implements d07.a {
    public final EGLContext b;

    public b07(EGLContext eGLContext) {
        this.b = eGLContext;
    }

    @Override // com.oplus.aiunit.vision.d07.a
    public final EGLContext a() {
        return this.b;
    }
}
