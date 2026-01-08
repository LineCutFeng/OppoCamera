package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotContentLoadingViewModel.kt */
/* loaded from: classes8.dex */
public final class sn2 extends Lambda implements Function0<String> {
    final /* synthetic */ tt4 $guessedContentType;
    final /* synthetic */ etk $sizeType;
    final /* synthetic */ vbb $viewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sn2(etk etk, tt4 tt4, vbb vbb) {
        super(0);
        this.$sizeType = etk;
        this.$guessedContentType = tt4;
        this.$viewData = vbb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[startLoadContent] sizeType=" + this.$sizeType.b() + ", contentType=" + this.$guessedContentType + ", viewData=" + this.$viewData;
    }
}
