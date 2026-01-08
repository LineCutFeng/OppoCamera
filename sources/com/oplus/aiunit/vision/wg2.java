package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BurstCacheService.kt */
/* loaded from: classes8.dex */
public final class wg2 extends Lambda implements Function0<String> {
    final /* synthetic */ BitmapFactory.Options $options;
    final /* synthetic */ int $sampleSize;
    final /* synthetic */ int $targetSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wg2(int i, int i2, BitmapFactory.Options options) {
        super(0);
        this.$sampleSize = i;
        this.$targetSize = i2;
        this.$options = options;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[decodeFileDescriptorWithResizeIfNeeded] sampleSize: " + this.$sampleSize + ", targetSize: " + this.$targetSize + ", outWidth: " + this.$options.outWidth + ", outHeight: " + this.$options.outHeight;
    }
}
