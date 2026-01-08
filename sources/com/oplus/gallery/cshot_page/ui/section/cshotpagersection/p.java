package com.oplus.gallery.cshot_page.ui.section.cshotpagersection;

import com.oplus.aiunit.vision.t7l;
import com.oplus.aiunit.vision.zyj;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotPhotoSlotLoadingProxy.kt */
/* loaded from: classes8.dex */
public final class p extends Lambda implements Function1<d.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ d this$0;

    /* compiled from: CShotPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<d.a, Boolean> {
        final /* synthetic */ t7l $reply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(t7l t7l) {
            super(1);
            this.$reply = t7l;
        }

        public final Boolean invoke(d.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
            return Boolean.valueOf(aVar.f13915a == this.$reply.f10242a.b);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p(d dVar, t7l t7l) {
        super(1);
        this.this$0 = dVar;
        this.$reply = t7l;
    }

    public static final boolean invoke$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(d.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    public final void invoke(d.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "$this$watchReplyMethod");
        this.this$0.c.removeIf(new zyj(new a(this.$reply), 2));
        this.$reply.f10242a.v(null);
        t7l t7l = this.$reply;
        t7l.f10242a.g = null;
        t7l.e();
        cVar.a();
    }
}
