package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TechnologyRenderer.kt */
/* loaded from: classes8.dex */
public final class hul extends Lambda implements Function0<String> {
    final /* synthetic */ pri.j $stencilTest;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hul(pri.j jVar) {
        super(0);
        this.$stencilTest = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        pri.j jVar = this.$stencilTest;
        return "[applyStencilTest] stencilTest=" + jVar;
    }
}
