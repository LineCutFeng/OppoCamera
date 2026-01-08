package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriverUtil.kt */
/* loaded from: classes9.dex */
public final class g98 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap.Config $config;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g98(Bitmap.Config config) {
        super(0);
        this.$config = config;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[allocateOutputSource] CPUFrame config = " + this.$config.name();
    }
}
