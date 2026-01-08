package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureManager.kt */
/* loaded from: classes8.dex */
public final class fr7 extends Lambda implements Function0<String> {
    final /* synthetic */ int $originalBitmapHeight;
    final /* synthetic */ int $originalBitmapWidth;
    final /* synthetic */ int $sharedBitmapOrientation;
    final /* synthetic */ int $targetBitmapHeight;
    final /* synthetic */ int $targetBitmapWidth;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fr7(int i, int i2, int i3, int i4, int i5) {
        super(0);
        this.$originalBitmapWidth = i;
        this.$originalBitmapHeight = i2;
        this.$targetBitmapWidth = i3;
        this.$targetBitmapHeight = i4;
        this.$sharedBitmapOrientation = i5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[tryGetSharedBitmap] got, originalBitmapSize=" + this.$originalBitmapWidth + " x " + this.$originalBitmapHeight + ", targetBitmapSize=" + this.$targetBitmapWidth + " x " + this.$targetBitmapHeight + ", sharedBitmapOrientation=" + this.$sharedBitmapOrientation;
    }
}
