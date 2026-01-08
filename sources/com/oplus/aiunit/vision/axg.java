package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.etk;
import com.oplus.aiunit.vision.vvg;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class axg extends Lambda implements Function1<vvg.c, Unit> {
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
            return cic.a(new StringBuilder("shouldReleaseThumbnail slot = "), this.$reply.f10242a.b, ", release = false");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public axg(vvg vvg, t7l t7l) {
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
        if (!vvg.j(this.this$0, this.$reply, new etk.b(3))) {
            this.this$0.getClass();
            kg8.i("PhotoSlotLoadingProxy", new a(this.$reply), 2);
            this.$reply.e();
            cVar.a();
            return;
        }
        vvg vvg = this.this$0;
        t7l t7l = this.$reply;
        vvg.getClass();
        o6m o6m = vvg.s(t7l).c;
        if (o6m != null) {
            o6m.g(false);
        }
        vvg vvg2 = this.this$0;
        t7l t7l2 = this.$reply;
        vvg2.getClass();
        PhotoItemViewData photoItemViewData = vvg.s(t7l2).b;
        if (photoItemViewData != null) {
            vvg vvg3 = this.this$0;
            vvg3.b.E().q(photoItemViewData, new etk.b(3));
            ConcurrentHashMap<String, dy2> r = vvg3.r();
            String str = photoItemViewData.c;
            dy2 dy2 = r.get(str);
            if (dy2 != null) {
                dy2.cancel();
            }
            vvg3.r().remove(str);
        }
        this.$reply.f10242a.v(null);
        vvg vvg4 = this.this$0;
        t7l t7l3 = this.$reply;
        vvg4.getClass();
        vvg.s(t7l3).c = null;
        this.$reply.e();
        cVar.a();
    }
}
