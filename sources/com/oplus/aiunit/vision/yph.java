package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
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
public final class yph extends Lambda implements Function1<qph.c, Unit> {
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
            return kj1.a(new StringBuilder("[shouldPrepareThumbnail] no viewData from replay("), this.$reply.f10242a.b, ')');
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yph(qph qph, t7l t7l) {
        super(1);
        this.this$0 = qph;
        this.$reply = t7l;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$3(qph.c cVar, t7l t7l, qph qph, Drawable drawable) {
        Unit unit;
        Intrinsics.checkNotNullParameter(cVar, "$this_watchReplyMethod");
        Intrinsics.checkNotNullParameter(t7l, "$reply");
        Intrinsics.checkNotNullParameter(qph, "this$0");
        if (drawable != null) {
            gwk gwk = t7l.f10242a.e;
            gwk.h = true;
            gwk.l();
            t7l.f10242a.v(drawable);
            qph.getClass();
            qph.p(t7l).c = drawable;
            t7l.e();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            t7l.b("reply.failure.load_failed");
        }
        cVar.a();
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
        qph.j(this.this$0, this.$reply);
        qph qph = this.this$0;
        t7l t7l = this.$reply;
        qph.getClass();
        PresentationContentViewModel.h hVar = qph.p(t7l).b;
        if (hVar == null) {
            t7l t7l2 = this.$reply;
            kg8.P("PresentationPhotoSlotLoadingProxy", null, new a(t7l2), 2);
            t7l2.b("reply.failure.invalid_data");
            cVar.a();
            return;
        }
        this.this$0.f9098a.V().g(hVar, new etk.b(3), new tv5(this.this$0, this.$reply, cVar) { // from class: com.oplus.aiunit.vision.xph

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ qph.c f12217a;
            public final /* synthetic */ t7l b;
            public final /* synthetic */ qph c;

            {
                this.f12217a = r3;
                this.b = r2;
                this.c = r1;
            }

            @Override // com.oplus.aiunit.vision.tv5
            public final void a(Drawable drawable) {
                yph.invoke$lambda$3(this.f12217a, this.b, this.c, drawable);
            }
        });
    }
}
