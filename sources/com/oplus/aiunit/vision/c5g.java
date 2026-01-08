package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class c5g extends Lambda implements Function0<String> {
    final /* synthetic */ FuncItem.State $state;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c5g(FuncItem.State state) {
        super(0);
        this.$state = state;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateGooglePassScanState] emit new state: " + this.$state;
    }
}
