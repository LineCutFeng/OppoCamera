package com.oplus.gallery.cshot_page.ui.section.cshotpagersection;

import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.etk;
import com.oplus.aiunit.vision.hq2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.t7l;
import com.oplus.aiunit.vision.vbb;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotPhotoSlotLoadingProxy.kt */
/* loaded from: classes8.dex */
public final class m extends Lambda implements Function1<d.c, Unit> {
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
            return cic.a(new StringBuilder("[shouldReleaseThumbnail] slot = "), this.$reply.f10242a.b, ", release = false");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m(d dVar, t7l t7l) {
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
        if (!d.j(this.this$0, this.$reply, new etk.b(3))) {
            kg8.i("CShotPhotoSlotLoadingProxy", new a(this.$reply), 2);
            this.$reply.e();
            cVar.a();
            return;
        }
        d dVar = this.this$0;
        com.oplus.gallery.photopager.d dVar2 = this.$reply.f10242a;
        dVar.getClass();
        Object obj = dVar2.g;
        d.C0756d dVar3 = obj instanceof d.C0756d ? (d.C0756d) obj : null;
        if (dVar3 != null) {
            hq2 hq2 = dVar3.d;
            dVar3.d = null;
            if (hq2 != null) {
                dVar2.d(hq2);
                dVar.b.b(hq2);
            }
        }
        d dVar4 = this.this$0;
        t7l t7l = this.$reply;
        dVar4.getClass();
        vbb vbb = d.o(t7l).b;
        if (vbb != null) {
            this.this$0.f13914a.V().h(vbb, new etk.b(3));
        }
        this.$reply.f10242a.v(null);
        d dVar5 = this.this$0;
        t7l t7l2 = this.$reply;
        dVar5.getClass();
        d.o(t7l2).c = null;
        this.$reply.e();
        cVar.a();
    }
}
