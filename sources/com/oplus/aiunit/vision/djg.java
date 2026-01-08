package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageLensManager.kt */
/* loaded from: classes8.dex */
public final class djg extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ cjg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public djg(cjg cjg) {
        super(1);
        this.this$0 = cjg;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        this.this$0.c.postValue(Boolean.valueOf(z));
    }
}
