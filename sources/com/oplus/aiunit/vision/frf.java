package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsViewModel.kt */
/* loaded from: classes7.dex */
public final class frf extends Lambda implements Function0<String> {
    final /* synthetic */ int $cachedIndex;
    final /* synthetic */ int $index;
    final /* synthetic */ brf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public frf(int i, int i2, brf brf) {
        super(0);
        this.$index = i;
        this.$cachedIndex = i2;
        this.this$0 = brf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getPhotoInfoLoaderByIndex] index is out of bound, index=" + this.$index + ", cacheIndex=" + this.$cachedIndex + ", cacheSize=" + this.this$0.d;
    }
}
