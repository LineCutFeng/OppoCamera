package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.saf;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBubbleWindowDecoration.kt */
/* loaded from: classes9.dex */
public final class raf extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ saf.a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public raf(saf.a aVar) {
        super(1);
        this.this$0 = aVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke(th);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        this.this$0.f.invoke();
    }
}
