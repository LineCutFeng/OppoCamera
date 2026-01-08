package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnsFrameExtractor.kt */
/* loaded from: classes8.dex */
public final class dsb extends Lambda implements Function0<String> {
    final /* synthetic */ Size $originBitmapSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dsb(Size size) {
        super(0);
        this.$originBitmapSize = size;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "extractFrame config invalid originBitmapSize=" + this.$originBitmapSize;
    }
}
