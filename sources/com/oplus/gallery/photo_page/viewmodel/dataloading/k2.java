package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFrequencyCalculator.kt */
/* loaded from: classes7.dex */
public final class k2 extends Lambda implements Function0<String> {
    final /* synthetic */ a.e $stateEvent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k2(a.e eVar) {
        super(0);
        this.$stateEvent = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateFrequencyState] stateEvent:" + this.$stateEvent;
    }
}
