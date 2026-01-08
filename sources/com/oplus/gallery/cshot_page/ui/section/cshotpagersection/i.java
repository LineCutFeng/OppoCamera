package com.oplus.gallery.cshot_page.ui.section.cshotpagersection;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.aiunit.vision.etk;
import com.oplus.aiunit.vision.fr2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.mn2;
import com.oplus.aiunit.vision.t7l;
import com.oplus.aiunit.vision.tt4;
import com.oplus.aiunit.vision.un2;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.zv5;
import com.oplus.gallery.business.contentloading.LayerType;
import com.oplus.gallery.business.contentloading.PresentType;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CShotPhotoSlotLoadingProxy.kt */
@SourceDebugExtension({"SMAP\nCShotPhotoSlotLoadingProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotPhotoSlotLoadingProxy.kt\ncom/oplus/gallery/cshot_page/ui/section/cshotpagersection/CShotPhotoSlotLoadingProxy$shouldPrepareContentRenderer$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,621:1\n1#2:622\n*E\n"})
/* loaded from: classes8.dex */
public final class i extends Lambda implements Function1<d.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ d this$0;

    /* compiled from: CShotPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ zv5<View, Drawable> $oldRenderer;
        final /* synthetic */ t7l $reply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(t7l t7l, zv5<View, Drawable> zv5) {
            super(0);
            this.$reply = t7l;
            this.$oldRenderer = zv5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[shouldPrepareContentRenderer] slot=" + this.$reply.f10242a.b + ", renderer changed, recycle oldRenderer(" + this.$oldRenderer + ')';
        }
    }

    /* compiled from: CShotPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ t7l $reply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(t7l t7l) {
            super(0);
            this.$reply = t7l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return kj1.a(new StringBuilder("[shouldPrepareContentRenderer] no viewData from replay("), this.$reply.f10242a.b, ')');
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i(d dVar, t7l t7l) {
        super(1);
        this.this$0 = dVar;
        this.$reply = t7l;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$2(zv5 zv5, d dVar, vbb vbb, t7l t7l, d.c cVar, zv5 zv52) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        Intrinsics.checkNotNullParameter(vbb, "$itemViewData");
        Intrinsics.checkNotNullParameter(t7l, "$reply");
        Intrinsics.checkNotNullParameter(cVar, "$this_watchReplyMethod");
        Unit unit = null;
        if (zv5 != null && !Intrinsics.areEqual(zv5, zv52)) {
            kg8.i("CShotPhotoSlotLoadingProxy", new a(t7l, zv5), 2);
            zv5.t(null);
            dVar.f13914a.V().h(vbb, new etk.a());
            dVar.f13914a.V().getClass();
            Intrinsics.checkNotNullParameter(zv5, "recyclableRenderer");
            kg8.e("CShotContentLoadingViewModel", "[recycleContentRenderer] recyclableRenderer=" + zv5, null);
        }
        d.b bVar = d.e;
        dVar.getClass();
        d.o(t7l).f = zv52;
        t7l.f10242a.q(zv52);
        if (zv52 != null) {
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
    public /* bridge */ /* synthetic */ Unit invoke(d.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    public final void invoke(d.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "$this$watchReplyMethod");
        d dVar = this.this$0;
        t7l t7l = this.$reply;
        d.b bVar = d.e;
        dVar.getClass();
        vbb vbb = d.o(t7l).b;
        if (vbb == null) {
            t7l t7l2 = this.$reply;
            kg8.i("CShotPhotoSlotLoadingProxy", new b(t7l2), 2);
            t7l2.b("reply.failure.invalid_data");
            cVar.a();
            return;
        }
        d dVar2 = this.this$0;
        t7l t7l3 = this.$reply;
        dVar2.getClass();
        zv5<View, Drawable> zv5 = d.o(t7l3).f;
        mn2 V = this.this$0.f13914a.V();
        d dVar3 = this.this$0;
        t7l t7l4 = this.$reply;
        fr2 fr2 = new Object(zv5, dVar3, vbb, t7l4, cVar) { // from class: com.oplus.aiunit.vision.fr2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ d.c f4247a;

            {
                this.f4247a = r5;
            }
        };
        V.getClass();
        Intrinsics.checkNotNullParameter(vbb, "itemViewData");
        Intrinsics.checkNotNullParameter(fr2, "rendererCallback");
        PhotoItemViewData e = V.e(vbb);
        if (e == null) {
            kg8.P("CShotContentLoadingViewModel", null, new un2(vbb), 2);
            return;
        }
        tt4 g = V.g(e);
        zv5<View, Drawable> a2 = g != null ? V.j.a(V.c.getContext(), g, PresentType.Unspecified, LayerType.Unspecified) : null;
        if (zv5 != null) {
            if (Intrinsics.areEqual(zv5.D(), a2 != null ? a2.D() : null)) {
                kg8.e("CShotContentLoadingViewModel", "[startLoadContentRenderer] reusing renderer, itemViewData=" + vbb + ", reusableRenderer=" + zv5, null);
                Intrinsics.checkNotNullParameter(a2, "recyclableRenderer");
                StringBuilder sb = new StringBuilder("[recycleContentRenderer] recyclableRenderer=");
                sb.append(a2);
                kg8.e("CShotContentLoadingViewModel", sb.toString(), null);
                invoke$lambda$2(zv5, dVar3, vbb, t7l4, cVar, zv5);
                return;
            }
        }
        invoke$lambda$2(zv5, dVar3, vbb, t7l4, cVar, a2);
    }
}
