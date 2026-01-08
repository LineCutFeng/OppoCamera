package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFrequencyCalculator.kt */
/* loaded from: classes7.dex */
public final class f2 extends Lambda implements Function0<String> {
    final /* synthetic */ a.e.C0874a $stateEvent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f2(a.e.C0874a aVar) {
        super(0);
        this.$stateEvent = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[changeFrequencyByChainFrom] stateEvent:" + this.$stateEvent;
    }
}
