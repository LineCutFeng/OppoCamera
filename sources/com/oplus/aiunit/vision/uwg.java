package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.aiunit.vision.etk;
import com.oplus.aiunit.vision.vvg;
import com.oplus.gallery.business.contentloading.LayerType;
import com.oplus.gallery.business.contentloading.PresentType;
import com.oplus.gallery.business.renderer.olive.OLiveRenderer;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photopager.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoSlotLoadingProxy.kt */
@SourceDebugExtension({"SMAP\nPhotoSlotLoadingProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSlotLoadingProxy.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoSlotLoadingProxy$shouldPrepareContentRenderer$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1556:1\n1#2:1557\n*E\n"})
/* loaded from: classes9.dex */
public final class uwg extends Lambda implements Function1<vvg.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ vvg this$0;

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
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

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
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
    public uwg(vvg vvg, t7l t7l) {
        super(1);
        this.this$0 = vvg;
        this.$reply = t7l;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$4(zv5 zv5, vvg vvg, t7l t7l, PhotoItemViewData photoItemViewData, vvg.c cVar, zv5 zv52) {
        String str;
        String str2;
        OLiveRenderer oLiveRenderer;
        Intrinsics.checkNotNullParameter(vvg, "this$0");
        Intrinsics.checkNotNullParameter(t7l, "$reply");
        Intrinsics.checkNotNullParameter(photoItemViewData, "$itemViewData");
        Intrinsics.checkNotNullParameter(cVar, "$this_watchReplyMethod");
        Unit unit = null;
        if (zv5 != null && !Intrinsics.areEqual(zv5, zv52)) {
            vvg.getClass();
            kg8.i("PhotoSlotLoadingProxy", new a(t7l, zv5), 2);
            vvg.z(vvg.e.PREPARE_CONTENT_RENDERER, t7l);
            zv5.t(null);
            PhotoViewModel photoViewModel = vvg.b;
            photoViewModel.E().q(photoItemViewData, new etk.a());
            photoViewModel.E().getClass();
            Intrinsics.checkNotNullParameter(zv5, "recyclableRenderer");
            kg8.b("PhotoContentLoadingViewModel", 3, "[recycleContentRenderer] recyclableRenderer=" + zv5);
        }
        vvg.getClass();
        vvg.s(t7l).e = zv52;
        PhotoItemViewData f = e7j.f(vvg.b.H());
        d dVar = t7l.f10242a;
        if (!(f == null || (str = f.c) == null)) {
            PhotoItemViewData photoItemViewData2 = vvg.s(t7l).b;
            if (photoItemViewData2 != null) {
                str2 = photoItemViewData2.c;
            } else {
                str2 = null;
            }
            boolean areEqual = Intrinsics.areEqual(str, str2);
            if (zv52 instanceof OLiveRenderer) {
                oLiveRenderer = (OLiveRenderer) zv52;
            } else {
                oLiveRenderer = null;
            }
            if (oLiveRenderer != null) {
                int i = dVar.b;
                if (i != oLiveRenderer.l) {
                    oLiveRenderer.l = i;
                    kg8.i("OLiveRenderer", new vpd(i, oLiveRenderer), 2);
                }
                oLiveRenderer.G(areEqual);
            }
        }
        dVar.q(zv52);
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
    public /* bridge */ /* synthetic */ Unit invoke(vvg.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    public final void invoke(vvg.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "$this$watchReplyMethod");
        vvg.p(this.this$0, this.$reply);
        vvg vvg = this.this$0;
        t7l t7l = this.$reply;
        vvg.getClass();
        PhotoItemViewData photoItemViewData = vvg.s(t7l).b;
        String str = null;
        if (photoItemViewData == null) {
            vvg vvg2 = this.this$0;
            t7l t7l2 = this.$reply;
            vvg2.getClass();
            kg8.P("PhotoSlotLoadingProxy", null, new b(t7l2), 2);
            t7l2.b("reply.failure.invalid_data");
            cVar.a();
            return;
        }
        vvg vvg3 = this.this$0;
        t7l t7l3 = this.$reply;
        vvg3.getClass();
        zv5<View, Drawable> zv5 = vvg.s(t7l3).e;
        tjf E = this.this$0.b.E();
        vvg vvg4 = this.this$0;
        t7l t7l4 = this.$reply;
        twg twg = new Object(zv5, vvg4, t7l4, photoItemViewData, cVar) { // from class: com.oplus.aiunit.vision.twg

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ vvg.c f10559a;

            {
                this.f10559a = r5;
            }
        };
        E.getClass();
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(twg, "rendererCallback");
        if (E.s) {
            kg8.x("PhotoContentLoadingViewModel", 3, ikf.INSTANCE);
            invoke$lambda$4(zv5, vvg4, t7l4, photoItemViewData, cVar, null);
            return;
        }
        tt4 m = E.m(photoItemViewData);
        zv5<View, Drawable> a2 = m != null ? ((jsi) E.l.getValue()).a(E.c.getContext(), m, PresentType.Unspecified, LayerType.Unspecified) : null;
        if (zv5 != null) {
            String D = zv5.D();
            if (a2 != null) {
                str = a2.D();
            }
            if (Intrinsics.areEqual(D, str)) {
                kg8.b("PhotoContentLoadingViewModel", 3, "[startLoadContentRenderer] reusing renderer, viewData=" + photoItemViewData + ", reusableRenderer=" + zv5);
                Intrinsics.checkNotNullParameter(a2, "recyclableRenderer");
                StringBuilder sb = new StringBuilder("[recycleContentRenderer] recyclableRenderer=");
                sb.append(a2);
                kg8.b("PhotoContentLoadingViewModel", 3, sb.toString());
                invoke$lambda$4(zv5, vvg4, t7l4, photoItemViewData, cVar, zv5);
                return;
            }
        }
        invoke$lambda$4(zv5, vvg4, t7l4, photoItemViewData, cVar, a2);
    }
}
