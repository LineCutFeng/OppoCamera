package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFrequencyCalculator.kt */
/* loaded from: classes7.dex */
public final class j2 extends Lambda implements Function0<String> {
    final /* synthetic */ a.e $stateEvent;
    final /* synthetic */ e2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j2(a.e eVar, e2 e2Var) {
        super(0);
        this.$stateEvent = eVar;
        this.this$0 = e2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateDebounceTime] stateEvent:" + this.$stateEvent + " debounceTime:" + this.this$0.d + " frequencyState:" + this.this$0.e;
    }
}
