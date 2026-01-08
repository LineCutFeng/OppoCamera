package com.oplus.aiunit.vision;

import androidx.lifecycle.ViewModelKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutViewModel.kt */
/* loaded from: classes8.dex */
public final class ue4 extends Lambda implements Function0<cih> {
    final /* synthetic */ ae4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ue4(ae4 ae4) {
        super(0);
        this.this$0 = ae4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final cih invoke() {
        ae4 ae4 = this.this$0;
        return new cih(ae4.k, ae4.b, ae4.c, ViewModelKt.getViewModelScope(ae4.f1884a));
    }
}
