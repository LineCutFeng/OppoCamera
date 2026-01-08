package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TechnologyRenderer.kt */
/* loaded from: classes8.dex */
public final class eul extends Lambda implements Function0<String> {
    final /* synthetic */ pri.e $depthTest;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eul(pri.e eVar) {
        super(0);
        this.$depthTest = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        pri.e eVar = this.$depthTest;
        return "[applyDepthTest] depthTest=" + eVar;
    }
}
