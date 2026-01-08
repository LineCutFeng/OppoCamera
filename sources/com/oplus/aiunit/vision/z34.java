package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vyl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxRenderingManager.kt */
/* loaded from: classes8.dex */
public final class z34 extends Lambda implements Function0<String> {
    final /* synthetic */ vyl.b.j $resultFormat;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z34(vyl.b.j jVar) {
        super(0);
        this.$resultFormat = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        vyl.b.j jVar = this.$resultFormat;
        return "[calculateRenderingFormat] resultFormat=" + jVar;
    }
}
