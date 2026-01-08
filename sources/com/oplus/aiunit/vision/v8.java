package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class v8 extends Lambda implements Function0<String> {
    final /* synthetic */ wn7 $faceFrame;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v8(wn7 wn7) {
        super(0);
        this.$faceFrame = wn7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("updateFaceFrameSelectedState  faceFrame[");
        sb.append(this.$faceFrame.f11778a);
        sb.append("][");
        return kj1.a(sb, this.$faceFrame.b, ']');
    }
}
