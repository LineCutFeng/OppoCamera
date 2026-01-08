package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnsFrameExtractor.kt */
/* loaded from: classes8.dex */
public final class gsb extends Lambda implements Function0<String> {
    final /* synthetic */ Size $baseResSize;
    final /* synthetic */ Size $originBitmapSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gsb(Size size, Size size2) {
        super(0);
        this.$originBitmapSize = size;
        this.$baseResSize = size2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "extractFrame image originBitmapSize=" + this.$originBitmapSize + " baseResSize=" + this.$baseResSize;
    }
}
