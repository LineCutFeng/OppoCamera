package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.kh9;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxEnvironmentImpl.kt */
/* loaded from: classes8.dex */
public final class yh9 extends Lambda implements Function0<String> {
    final /* synthetic */ kh9.b $pixelConfig;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yh9(kh9.b bVar) {
        super(0);
        this.$pixelConfig = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return if3.a("[createEglEnvironment] EGL config choose failed! no matched config for ", this.$pixelConfig.f6315a, " in OpenGLES3.0");
    }
}
