package com.oplus.gallery.cobox.technologies;

import com.oplus.aiunit.vision.tii;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageTechnology.kt */
/* loaded from: classes8.dex */
public final /* synthetic */ class q extends FunctionReferenceImpl implements Function1<tii, Unit> {
    public q(Object obj) {
        super(1, obj, i.class, "updateViewportInternal", "updateViewportInternal(Lcom/oplus/gallery/cobox/math3d/geometry/Rect;)V", 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(tii tii) {
        invoke(tii);
        return Unit.INSTANCE;
    }

    public final void invoke(tii tii) {
        Intrinsics.checkNotNullParameter(tii, "p0");
        i iVar = (i) this.receiver;
        c cVar = iVar.f;
        cVar.getClass();
        Intrinsics.checkNotNullParameter(tii, "<set-?>");
        cVar.C.setValue(cVar, c.W[0], tii);
        f fVar = iVar.g;
        fVar.getClass();
        Intrinsics.checkNotNullParameter(tii, "<set-?>");
        fVar.v.setValue(fVar, f.G[0], tii);
    }
}
