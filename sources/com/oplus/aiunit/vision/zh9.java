package com.oplus.aiunit.vision;

import android.opengl.EGL14;
import com.oplus.aiunit.vision.kh9;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxEnvironmentImpl.kt */
/* loaded from: classes8.dex */
public final class zh9 extends Lambda implements Function0<String> {
    final /* synthetic */ kh9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zh9(kh9 kh9) {
        super(0);
        this.this$0 = kh9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        kh9 kh9 = this.this$0;
        int eglGetError = EGL14.eglGetError();
        List<kh9.b> list = kh9.b;
        kh9.getClass();
        return lda.b("[createEglEnvironment] EGL pixel buffer surface cannot be created, because ", eglGetError != 12288 ? eglGetError != 12297 ? eglGetError != 12291 ? eglGetError != 12292 ? onb.a("unknown reason(", eglGetError, ")") : "EGLConfig is invalid, guess it doesn't support 0x0 size" : "no enough Graphic memory" : "EGLSurface, EGLConfig and local window system are incompatible" : "success");
    }
}
