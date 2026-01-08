package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vvg;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class qwg extends Lambda implements Function1<vvg.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ vvg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qwg(t7l t7l, vvg vvg) {
        super(1);
        this.$reply = t7l;
        this.this$0 = vvg;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(vvg.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    public final void invoke(vvg.c cVar) {
        PhotoItemViewData a2;
        Intrinsics.checkNotNullParameter(cVar, "$this$watchReplyMethod");
        int i = this.$reply.f10242a.b;
        if (!(i >= 0 && i < e7j.j(this.this$0.b.H()))) {
            this.$reply.b("reply.failure.invalid_data");
            cVar.a();
            return;
        }
        v2h i2 = e7j.i(this.this$0.b.H());
        if (i2 == null || (a2 = i2.a(this.$reply.f10242a.b)) == null) {
            vvg vvg = this.this$0;
            t7l t7l = this.$reply;
            vvg.getClass();
            kg8.e("PhotoSlotLoadingProxy", "[shouldBindData] view data is null for slot[" + t7l.f10242a.b + "], add to requests", null);
            vvg.d.add(new vvg.b(t7l, cVar));
            return;
        }
        this.this$0.u(this.$reply, a2, cVar);
    }
}
