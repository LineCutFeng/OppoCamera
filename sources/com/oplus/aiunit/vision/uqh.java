package com.oplus.aiunit.vision;

import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationStrategyLookup.kt */
/* loaded from: classes8.dex */
public final class uqh extends Lambda implements Function0<String> {
    final /* synthetic */ PresentationContentViewModel.h $slotItemViewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uqh(PresentationContentViewModel.h hVar) {
        super(0);
        this.$slotItemViewData = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[shouldLimitToThumbState] isSingleCodecDevice, itemViewData=" + this.$slotItemViewData;
    }
}
