package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class u8 extends Lambda implements Function0<String> {
    final /* synthetic */ y15 $cvFaceInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u8(y15 y15) {
        super(0);
        this.$cvFaceInfo = y15;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("updateFaceFrameSelectedState  cvFaceInfo[");
        sb.append(this.$cvFaceInfo.f12357a);
        sb.append("][");
        return kj1.a(sb, this.$cvFaceInfo.d, ']');
    }
}
