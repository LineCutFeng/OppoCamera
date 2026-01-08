package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.aiunit.vision.etk;
import com.oplus.aiunit.vision.vvg;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoSlotLoadingProxy.kt */
@SourceDebugExtension({"SMAP\nPhotoSlotLoadingProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSlotLoadingProxy.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoSlotLoadingProxy$shouldRecycleContentRenderer$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1556:1\n1#2:1557\n*E\n"})
/* loaded from: classes9.dex */
public final class xwg extends Lambda implements Function1<vvg.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ vvg this$0;

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ t7l $reply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(t7l t7l) {
            super(0);
            this.$reply = t7l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("shouldRecycleContentRenderer slot = "), this.$reply.f10242a.b, ", release = false");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xwg(vvg vvg, t7l t7l) {
        super(1);
        this.this$0 = vvg;
        this.$reply = t7l;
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
        vja vja = null;
        if (!vvg.j(this.this$0, this.$reply, new etk.a())) {
            this.this$0.getClass();
            kg8.i("PhotoSlotLoadingProxy", new a(this.$reply), 2);
            zv5<View, Drawable> zv5 = this.$reply.f10242a.k;
            if (zv5 instanceof vja) {
                vja = (vja) zv5;
            }
            if (vja != null) {
                vja.u(false);
            }
            this.$reply.e();
            cVar.a();
            return;
        }
        vvg vvg = this.this$0;
        t7l t7l = this.$reply;
        vvg.getClass();
        PhotoItemViewData photoItemViewData = vvg.s(t7l).b;
        if (photoItemViewData != null) {
            this.this$0.b.E().getClass();
            Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
            kg8.b("PhotoContentLoadingViewModel", 3, "[releaseLoadContentRenderer] viewData=" + photoItemViewData);
        }
        vvg.b(this.this$0, this.$reply);
        zv5<View, Drawable> zv52 = this.$reply.f10242a.k;
        vja vja2 = zv52 instanceof vja ? (vja) zv52 : null;
        if (vja2 != null) {
            vja2.u(true);
        }
        this.$reply.f10242a.q(null);
        vvg vvg2 = this.this$0;
        t7l t7l2 = this.$reply;
        vvg2.getClass();
        vvg.s(t7l2).e = null;
        vvg vvg3 = this.this$0;
        t7l t7l3 = this.$reply;
        vvg3.getClass();
        vvg.s(t7l3).d = null;
        this.$reply.e();
        cVar.a();
    }
}
