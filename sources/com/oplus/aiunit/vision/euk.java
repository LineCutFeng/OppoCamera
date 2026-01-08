package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.auk;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlidingShowPhotoPagerLoadingProxy.kt */
/* loaded from: classes10.dex */
public final class euk extends Lambda implements Function1<auk.a, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ auk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public euk(auk auk, t7l t7l) {
        super(1);
        this.this$0 = auk;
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
        Unit unit;
        Intrinsics.checkNotNullParameter(aVar, "$this$watchReplyMethod");
        Drawable invoke = this.this$0.c.invoke(Integer.valueOf(this.$reply.f10242a.b));
        if (invoke != null) {
            t7l t7l = this.$reply;
            t7l.f10242a.v(invoke);
            t7l.e();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.$reply.b("reply.failure.load_failed");
        }
        aVar.a();
    }
}
