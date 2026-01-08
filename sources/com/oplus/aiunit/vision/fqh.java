package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.qph;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationPhotoSlotLoadingProxy.kt */
/* loaded from: classes8.dex */
public final class fqh extends Lambda implements Function1<qph.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ qph this$0;

    /* compiled from: PresentationPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<qph.b, Boolean> {
        final /* synthetic */ t7l $reply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(t7l t7l) {
            super(1);
            this.$reply = t7l;
        }

        public final Boolean invoke(qph.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "it");
            return Boolean.valueOf(bVar.f9099a == this.$reply.f10242a.b);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fqh(qph qph, t7l t7l) {
        super(1);
        this.this$0 = qph;
        this.$reply = t7l;
    }

    /* access modifiers changed from: private */
    public static final boolean invoke$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(qph.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    public final void invoke(qph.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "$this$watchReplyMethod");
        this.this$0.b.removeIf(new eqh(new a(this.$reply), 0));
        t7l t7l = this.$reply;
        t7l.f10242a.g = null;
        t7l.e();
        cVar.a();
    }
}
