package com.oplus.gallery.cshot_page.ui.section.cshotpagersection;

import com.oplus.aiunit.vision.gwk;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mn2;
import com.oplus.aiunit.vision.t7l;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.yq2;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotPhotoSlotLoadingProxy.kt */
/* loaded from: classes8.dex */
public final class g extends Lambda implements Function1<d.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(d dVar, t7l t7l) {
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
        vbb vbb = (vbb) this.this$0.f13914a.A.b(this.$reply.f10242a.b);
        if (vbb != null) {
            t7l t7l = this.$reply;
            d dVar = this.this$0;
            com.oplus.gallery.photopager.d dVar2 = t7l.f10242a;
            dVar2.g = new d.C0756d(dVar2.b, vbb);
            gwk gwk = dVar2.e;
            gwk.j = false;
            gwk.l = false;
            mn2 V = dVar.f13914a.V();
            V.getClass();
            Intrinsics.checkNotNullParameter(vbb, "itemViewData");
            if (V.e(vbb) != null) {
                t7l.f10242a.e().l = new yq2(dVar);
            }
            t7l.e();
            cVar.a();
            return;
        }
        t7l t7l2 = this.$reply;
        d dVar3 = this.this$0;
        kg8.e("CShotPhotoSlotLoadingProxy", "[shouldBindData] view data is null for slot[" + t7l2.f10242a.b + "], add to requests", null);
        dVar3.c.add(new d.a(t7l2.f10242a.b, t7l2));
    }
}
