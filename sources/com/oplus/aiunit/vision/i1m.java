package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineClimberStateMachine.kt */
/* loaded from: classes9.dex */
public final class i1m extends Lambda implements Function1<b, Unit> {
    final /* synthetic */ b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i1m(b bVar) {
        super(1);
        this.this$0 = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(b bVar) {
        invoke(bVar);
        return Unit.INSTANCE;
    }

    public final void invoke(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "it");
        this.this$0.g();
        b.p.release(this.this$0);
        i4m i4m = this.this$0.l;
        if (i4m != null) {
            i4m.f5348a = -1;
            i4m.b = null;
            i4m.c = null;
            i4m.d.release(i4m);
        }
        this.this$0.l = null;
    }
}
