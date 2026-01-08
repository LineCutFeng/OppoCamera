package com.oplus.gallery.cobox.technologies;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: ImageTechnology.kt */
/* loaded from: classes8.dex */
public final /* synthetic */ class j extends FunctionReferenceImpl implements Function1<Float, Unit> {
    public j(Object obj) {
        super(1, obj, i.class, "updateAlphaInternal", "updateAlphaInternal(F)V", 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        i iVar = (i) this.receiver;
        c cVar = iVar.f;
        cVar.getClass();
        cVar.G.setValue(cVar, c.W[4], Float.valueOf(f));
        f fVar = iVar.g;
        fVar.getClass();
        fVar.y.setValue(fVar, f.G[3], Float.valueOf(f));
    }
}
