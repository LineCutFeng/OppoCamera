package com.oplus.aiunit.vision;

import android.opengl.EGLConfig;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxEnvironmentImpl.kt */
/* loaded from: classes8.dex */
public final class uh9 extends Lambda implements Function0<String> {
    final /* synthetic */ EGLConfig[] $eglConfigs;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uh9(EGLConfig[] eGLConfigArr) {
        super(0);
        this.$eglConfigs = eGLConfigArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return onb.a("[chooseConfig] ", this.$eglConfigs.length, " configs matched, pick first one to use");
    }
}
