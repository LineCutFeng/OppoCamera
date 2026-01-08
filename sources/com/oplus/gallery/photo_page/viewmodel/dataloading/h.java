package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataLoadingDecider.kt */
/* loaded from: classes7.dex */
public final class h extends Lambda implements Function0<String> {
    final /* synthetic */ a.C0871a $oldState;
    final /* synthetic */ a.e $stateEvent;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h(a.e eVar, a aVar, a.C0871a aVar2) {
        super(0);
        this.$stateEvent = eVar;
        this.this$0 = aVar;
        this.$oldState = aVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateDataLoadingState]event dispatched : " + this.$stateEvent + " , new state : " + this.this$0.d + " , old state : " + this.$oldState;
    }
}
