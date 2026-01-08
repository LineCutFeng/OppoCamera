package com.oplus.aiunit.vision;

import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationStrategyLookup.kt */
/* loaded from: classes8.dex */
public final class vqh extends Lambda implements Function0<String> {
    final /* synthetic */ PresentationContentViewModel.h $focusItemViewData;
    final /* synthetic */ PresentationContentViewModel.h $slotItemViewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vqh(PresentationContentViewModel.h hVar, PresentationContentViewModel.h hVar2) {
        super(0);
        this.$slotItemViewData = hVar;
        this.$focusItemViewData = hVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[shouldLimitToThumbState] focus greater than 4K, slotItemViewData=" + this.$slotItemViewData + ", focusItemViewData=" + this.$focusItemViewData;
    }
}
