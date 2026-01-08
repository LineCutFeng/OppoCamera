package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.aiunit.vision.auk;
import com.oplus.gallery.photopager.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlidingShowPhotoPagerLoadingProxy.kt */
/* loaded from: classes10.dex */
public final class duk extends Lambda implements Function1<auk.a, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ auk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public duk(t7l t7l, auk auk) {
        super(1);
        this.$reply = t7l;
        this.this$0 = auk;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(auk.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(auk.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$watchReplyMethod");
        this.$reply.f10242a.q(null);
        this.$reply.f10242a.q(new ftk(this.this$0.f2095a));
        d dVar = this.$reply.f10242a;
        zv5<View, Drawable> zv5 = dVar.k;
        if (zv5 != null) {
            zv5.t(dVar.i);
        }
        this.$reply.e();
        aVar.a();
    }
}
