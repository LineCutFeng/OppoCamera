package com.oplus.gallery.cobox.technologies;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: ImageTechnology.kt */
/* loaded from: classes8.dex */
public final /* synthetic */ class o extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public o(Object obj) {
        super(1, obj, i.class, "updateDualBufferHdrInternal", "updateDualBufferHdrInternal(Z)V", 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        i iVar = (i) this.receiver;
        iVar.f.O = z;
        iVar.g.getClass();
    }
}
