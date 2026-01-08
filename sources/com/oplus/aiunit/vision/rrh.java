package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationSystem.kt */
/* loaded from: classes8.dex */
public final class rrh extends Lambda implements Function0<String> {
    final /* synthetic */ float $bufferHeight;
    final /* synthetic */ float $bufferWidth;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rrh(float f, float f2) {
        super(0);
        this.$bufferWidth = f;
        this.$bufferHeight = f2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        float f = this.$bufferWidth;
        float f2 = this.$bufferHeight;
        return "[8][Presentation][onUpdateEntities][exporting] renderTarget outsize: " + f + "x" + f2 + " not more than 0, skip";
    }
}
