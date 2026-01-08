package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.etk;
import com.oplus.aiunit.vision.qph;
import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationPhotoSlotLoadingProxy.kt */
/* loaded from: classes8.dex */
public final class bqh extends Lambda implements Function1<qph.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ qph this$0;

    /* compiled from: PresentationPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ t7l $reply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(t7l t7l) {
            super(0);
            this.$reply = t7l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("shouldReleaseThumbnail slot = "), this.$reply.f10242a.b, ", release = false");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bqh(qph qph, t7l t7l) {
        super(1);
        this.this$0 = qph;
        this.$reply = t7l;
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
        if (!qph.e(this.this$0, this.$reply, new etk.b(3))) {
            this.this$0.getClass();
            kg8.i("PresentationPhotoSlotLoadingProxy", new a(this.$reply), 2);
            this.$reply.e();
            cVar.a();
            return;
        }
        qph qph = this.this$0;
        t7l t7l = this.$reply;
        qph.getClass();
        PresentationContentViewModel.h hVar = qph.p(t7l).b;
        if (hVar != null) {
            this.this$0.f9098a.V().f(hVar, new etk.b(3));
        }
        this.$reply.f10242a.v(null);
        qph qph2 = this.this$0;
        t7l t7l2 = this.$reply;
        qph2.getClass();
        qph.p(t7l2).c = null;
        this.$reply.e();
        cVar.a();
    }
}
