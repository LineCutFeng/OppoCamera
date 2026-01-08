package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContentLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class nkf extends Lambda implements Function0<String> {
    final /* synthetic */ etb $loaderOptions;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nkf(etb etb) {
        super(0);
        this.$loaderOptions = etb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[tryLoadFocusThumbnail] startLoadContent:4, " + this.$loaderOptions;
    }
}
