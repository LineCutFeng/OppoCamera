package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SetupSystem.kt */
/* loaded from: classes8.dex */
public final class i4k extends Lambda implements Function0<String> {
    final /* synthetic */ zri $renderTarget;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i4k(zri zri) {
        super(0);
        this.$renderTarget = zri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        zri zri = this.$renderTarget;
        float f = zri.b;
        float f2 = zri.c;
        tii tii = zri.g;
        boolean z = zri.k;
        boolean z2 = zri.l;
        float f3 = zri.n;
        float f4 = zri.o;
        StringBuilder a2 = d0f.a("[setupRenderTarget] preview: sinkSize=", f, "x", f2, ", constraintArea=");
        a2.append(tii);
        a2.append(", isImageHdrEnabled=");
        a2.append(z);
        a2.append(", isVideoHdrEnabled=");
        a2.append(z2);
        a2.append(", imageRenderingHdrSdrRatio=");
        a2.append(f3);
        a2.append(", videoRenderingHdrSdrRatio=");
        a2.append(f4);
        return a2.toString();
    }
}
