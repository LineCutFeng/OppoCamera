package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxHardwareBufferWorkerImpl.kt */
/* loaded from: classes8.dex */
public final class yi9 extends Lambda implements Function0<String> {
    final /* synthetic */ int $format;
    final /* synthetic */ int $height;
    final /* synthetic */ int $layers;
    final /* synthetic */ long $usage;
    final /* synthetic */ int $width;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yi9(int i, int i2, int i3, int i4, long j) {
        super(0);
        this.$width = i;
        this.$height = i2;
        this.$format = i3;
        this.$layers = i4;
        this.$usage = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        int i = this.$width;
        int i2 = this.$height;
        int i3 = this.$format;
        int i4 = this.$layers;
        long j = this.$usage;
        StringBuilder a2 = bl2.a("[createHardwareBuffer] Failed to create hwBuffer(width=", i, ", height=", i2, ", format=");
        u61.b(a2, i3, ", layers=", i4, ", usage=");
        return tmc.a(a2, j, ")");
    }
}
