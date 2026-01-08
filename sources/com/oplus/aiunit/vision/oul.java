package com.oplus.aiunit.vision;

import android.opengl.GLU;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TechnologyRenderer.kt */
/* loaded from: classes8.dex */
public final class oul extends Lambda implements Function0<String> {
    final /* synthetic */ int $error;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oul(int i) {
        super(0);
        this.$error = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        int i = this.$error;
        return dl2.a("[clearGlError] error=", i, ", msg=", GLU.gluErrorString(i));
    }
}
