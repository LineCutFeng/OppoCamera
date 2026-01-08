package com.oplus.gallery.cobox.technologies;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: ImageTechnology.kt */
/* loaded from: classes8.dex */
public final /* synthetic */ class n extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public n(Object obj) {
        super(1, obj, i.class, "updateDepthInternal", "updateDepthInternal(I)V", 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        i iVar = (i) this.receiver;
        c cVar = iVar.f;
        cVar.getClass();
        cVar.H.setValue(cVar, c.W[5], Integer.valueOf(i));
        f fVar = iVar.g;
        fVar.getClass();
        fVar.z.setValue(fVar, f.G[4], Integer.valueOf(i));
    }
}
