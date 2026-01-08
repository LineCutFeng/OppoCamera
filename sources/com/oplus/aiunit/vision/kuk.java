package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.auk;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlidingShowPhotoPagerLoadingProxy.kt */
/* loaded from: classes10.dex */
public final class kuk extends Lambda implements Function1<auk.a, Unit> {
    final /* synthetic */ t7l $reply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kuk(t7l t7l) {
        super(1);
        this.$reply = t7l;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(auk.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(auk.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$watchReplyMethod");
        t7l t7l = this.$reply;
        t7l.f10242a.g = null;
        t7l.e();
        aVar.a();
    }
}
