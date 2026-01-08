package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenViewModel.kt */
/* loaded from: classes7.dex */
public final class haf extends Lambda implements Function0<Unit> {
    final /* synthetic */ wrf $photoEnterHdrImageArgument;
    final /* synthetic */ i9f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public haf(i9f i9f, wrf wrf) {
        super(0);
        this.this$0 = i9f;
        this.$photoEnterHdrImageArgument = wrf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        bd2.f(this.this$0.p, this.$photoEnterHdrImageArgument);
    }
}
