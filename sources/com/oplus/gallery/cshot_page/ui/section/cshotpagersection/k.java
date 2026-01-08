package com.oplus.gallery.cshot_page.ui.section.cshotpagersection;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.etk;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.t7l;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.vja;
import com.oplus.aiunit.vision.zv5;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CShotPhotoSlotLoadingProxy.kt */
@SourceDebugExtension({"SMAP\nCShotPhotoSlotLoadingProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotPhotoSlotLoadingProxy.kt\ncom/oplus/gallery/cshot_page/ui/section/cshotpagersection/CShotPhotoSlotLoadingProxy$shouldRecycleContentRenderer$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,621:1\n1#2:622\n*E\n"})
/* loaded from: classes8.dex */
public final class k extends Lambda implements Function1<d.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ d this$0;

    /* compiled from: CShotPhotoSlotLoadingProxy.kt */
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
            return cic.a(new StringBuilder("[shouldRecycleContentRenderer] slot = "), this.$reply.f10242a.b, ", release = false");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k(d dVar, t7l t7l) {
        super(1);
        this.this$0 = dVar;
        this.$reply = t7l;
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
        if (!d.j(this.this$0, this.$reply, new etk.a())) {
            kg8.i("CShotPhotoSlotLoadingProxy", new a(this.$reply), 2);
            this.$reply.e();
            cVar.a();
            return;
        }
        d dVar = this.this$0;
        t7l t7l = this.$reply;
        dVar.getClass();
        vbb vbb = d.o(t7l).b;
        if (vbb != null) {
            this.this$0.f13914a.V().getClass();
            Intrinsics.checkNotNullParameter(vbb, "viewData");
            kg8.e("CShotContentLoadingViewModel", "[releaseLoadContentRenderer] viewData=" + vbb, null);
        }
        d.e(this.this$0, this.$reply);
        zv5<View, Drawable> zv5 = this.$reply.f10242a.k;
        vja vja = zv5 instanceof vja ? (vja) zv5 : null;
        if (vja != null) {
            vja.u(true);
        }
        this.$reply.f10242a.q(null);
        d dVar2 = this.this$0;
        t7l t7l2 = this.$reply;
        dVar2.getClass();
        d.o(t7l2).f = null;
        d dVar3 = this.this$0;
        t7l t7l3 = this.$reply;
        dVar3.getClass();
        d.o(t7l3).e = null;
        this.$reply.e();
        cVar.a();
    }
}
