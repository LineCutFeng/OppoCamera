package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.aiunit.vision.qph;
import com.oplus.gallery.business.contentloading.LayerType;
import com.oplus.gallery.business.contentloading.PresentType;
import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PresentationPhotoSlotLoadingProxy.kt */
@SourceDebugExtension({"SMAP\nPresentationPhotoSlotLoadingProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationPhotoSlotLoadingProxy.kt\ncom/oplus/gallery/cast_page/ui/PresentationPhotoSlotLoadingProxy$shouldPrepareContentRenderer$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,479:1\n1#2:480\n*E\n"})
/* loaded from: classes8.dex */
public final class wph extends Lambda implements Function1<qph.c, Unit> {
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
            return kj1.a(new StringBuilder("[shouldPrepareContentRenderer] no viewData from replay("), this.$reply.f10242a.b, ')');
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wph(qph qph, t7l t7l) {
        super(1);
        this.this$0 = qph;
        this.$reply = t7l;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: com.oplus.gallery.photopager.d */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    public static final void invoke$lambda$3(t7l t7l, qph.c cVar, qph qph, zv5 zv5) {
        zv5 zv52;
        Intrinsics.checkNotNullParameter(t7l, "$reply");
        Intrinsics.checkNotNullParameter(cVar, "$this_watchReplyMethod");
        Intrinsics.checkNotNullParameter(qph, "this$0");
        Unit unit = null;
        if (zv5 == null) {
            zv52 = null;
        } else {
            zv52 = zv5;
        }
        if (zv52 != null) {
            qph.getClass();
            qph.p(t7l).e = zv52;
            t7l.f10242a.q(zv52);
        }
        if (zv5 != null) {
            t7l.e();
            unit = Unit.INSTANCE;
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
        zv5<View, Drawable> zv5 = null;
        if (hVar == null) {
            t7l t7l2 = this.$reply;
            kg8.P("PresentationPhotoSlotLoadingProxy", null, new a(t7l2), 2);
            t7l2.b("reply.failure.invalid_data");
            cVar.a();
            return;
        }
        snh V = this.this$0.f9098a.V();
        t7l t7l3 = this.$reply;
        qph qph2 = this.this$0;
        vph vph = new Object(qph2, t7l3, cVar) { // from class: com.oplus.aiunit.vision.vph

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ qph.c f11369a;

            {
                this.f11369a = r3;
            }
        };
        V.getClass();
        Intrinsics.checkNotNullParameter(hVar, "viewData");
        Intrinsics.checkNotNullParameter(vph, "rendererCallback");
        tt4 e = snh.e(hVar);
        if (e != null) {
            zv5 = V.l.a(V.c.getContext(), e, PresentType.Unspecified, LayerType.Unspecified);
        }
        invoke$lambda$3(t7l3, cVar, qph2, zv5);
    }
}
