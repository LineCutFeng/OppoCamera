package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.aiunit.vision.auk;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlidingShowPhotoPagerLoadingProxy.kt */
/* loaded from: classes10.dex */
public final class cuk extends Lambda implements Function1<auk.a, Unit> {
    final /* synthetic */ t7l $reply;

    /* compiled from: SlidingShowPhotoPagerLoadingProxy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ t7l $reply;
        final /* synthetic */ auk.a $this_watchReplyMethod;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(t7l t7l, auk.a aVar) {
            super(1);
            this.$reply = t7l;
            this.$this_watchReplyMethod = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            if (z) {
                this.$reply.e();
            } else {
                this.$reply.b("reply.failure.load_failed");
            }
            this.$this_watchReplyMethod.a();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cuk(t7l t7l) {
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
        Unit unit;
        Intrinsics.checkNotNullParameter(aVar, "$this$watchReplyMethod");
        t7l t7l = this.$reply;
        zv5<View, Drawable> zv5 = t7l.f10242a.k;
        if (zv5 != null) {
            zv5.H(new a(t7l, aVar));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.$reply.b("reply.failure.load_failed");
            aVar.a();
        }
    }
}
