package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsViewModel.kt */
/* loaded from: classes7.dex */
public final class irf extends Lambda implements Function1<Integer, Integer> {
    final /* synthetic */ brf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public irf(brf brf) {
        super(1);
        this.this$0 = brf;
    }

    public final Integer invoke(int i) {
        return Integer.valueOf(i % this.this$0.d);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
        return invoke(num.intValue());
    }
}
