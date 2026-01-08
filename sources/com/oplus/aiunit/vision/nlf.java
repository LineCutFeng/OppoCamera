package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class nlf extends Lambda implements Function0<String> {
    final /* synthetic */ ij5 $diffedPhotoFocusHint;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nlf(ij5 ij5) {
        super(0);
        this.$diffedPhotoFocusHint = ij5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[dispatchFocusHintIfNeed] dispatch focus hint : " + this.$diffedPhotoFocusHint;
    }
}
