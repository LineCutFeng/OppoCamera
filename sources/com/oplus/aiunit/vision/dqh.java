package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.aiunit.vision.qph;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationPhotoSlotLoadingProxy.kt */
/* loaded from: classes8.dex */
public final class dqh extends Lambda implements Function1<qph.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ qph this$0;

    /* compiled from: PresentationPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ t7l $reply;
        final /* synthetic */ qph.c $this_watchReplyMethod;
        final /* synthetic */ qph this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qph qph, t7l t7l, qph.c cVar) {
            super(1);
            this.this$0 = qph;
            this.$reply = t7l;
            this.$this_watchReplyMethod = cVar;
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
                qph qph = this.this$0;
                t7l t7l = this.$reply;
                qph.getClass();
                Drawable drawable = qph.p(t7l).d;
                if (drawable instanceof oj) {
                    Integer value = this.this$0.f9098a.z.f13742a.getValue();
                    int i = this.$reply.f10242a.b;
                    if (value != null && value.intValue() == i && !this.this$0.q(this.$reply)) {
                        this.this$0.f9098a.W().g(Long.valueOf(((oj) drawable).b.getCurrentPosition()));
                    } else {
                        this.this$0.f9098a.W().g(null);
                    }
                    kqh W = this.this$0.f9098a.W();
                    W.m.f5604a.k(((oj) drawable).b);
                    W.f();
                } else if (drawable instanceof e9m) {
                    c7m c7m = ((e9m) drawable).w;
                    d9m d9m = this.this$0.f9098a.V().j;
                    Intrinsics.checkNotNull(c7m, "null cannot be cast to non-null type com.oplus.gallery.business.contentloading.loader.tile.PhotoTileAdapter");
                    d9m.a((t0h) c7m);
                }
                this.$reply.e();
            } else {
                this.$reply.b("reply.failure.load_failed");
            }
            this.$this_watchReplyMethod.a();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dqh(t7l t7l, qph qph) {
        super(1);
        this.$reply = t7l;
        this.this$0 = qph;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(qph.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    public final void invoke(qph.c cVar) {
        Unit unit;
        Intrinsics.checkNotNullParameter(cVar, "$this$watchReplyMethod");
        t7l t7l = this.$reply;
        zv5<View, Drawable> zv5 = t7l.f10242a.k;
        if (zv5 != null) {
            zv5.N(new a(this.this$0, t7l, cVar));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.$reply.b("reply.failure.load_failed");
            cVar.a();
        }
    }
}
