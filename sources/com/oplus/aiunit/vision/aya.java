package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageSpecChecker.kt */
/* loaded from: classes11.dex */
public final class aya extends Lambda implements Function0<String> {
    final /* synthetic */ long $fileSize;
    final /* synthetic */ int $height;
    final /* synthetic */ long $totalPixels;
    final /* synthetic */ int $width;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aya(int i, int i2, long j, long j2) {
        super(0);
        this.$width = i;
        this.$height = i2;
        this.$totalPixels = j;
        this.$fileSize = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[checkSpecification] image specification check passed: ");
        sb.append(this.$width);
        sb.append('x');
        sb.append(this.$height);
        sb.append(", pixels: ");
        sb.append(this.$totalPixels);
        sb.append(", fileSize: ");
        return tmc.a(sb, this.$fileSize, " bytes");
    }
}
