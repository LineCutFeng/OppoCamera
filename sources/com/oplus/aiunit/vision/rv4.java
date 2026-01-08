package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CopyResourceFileToDataDirTask.kt */
/* loaded from: classes10.dex */
public final class rv4 extends Lambda implements Function0<String> {
    final /* synthetic */ rba $hdrContent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rv4(rba rba) {
        super(0);
        this.$hdrContent = rba;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[processUHDR] write gainmap " + this.$hdrContent.f().getWidth() + " x " + this.$hdrContent.f().getHeight();
    }
}
