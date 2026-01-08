package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TechnologyRenderer.kt */
/* loaded from: classes8.dex */
public final class gul extends Lambda implements Function0<String> {
    final /* synthetic */ pri.h $drawingColorBuffers;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gul(pri.h hVar) {
        super(0);
        this.$drawingColorBuffers = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        pri.h hVar = this.$drawingColorBuffers;
        return "[applyDrawingColorBuffers] drawingColorBuffers=" + hVar;
    }
}
