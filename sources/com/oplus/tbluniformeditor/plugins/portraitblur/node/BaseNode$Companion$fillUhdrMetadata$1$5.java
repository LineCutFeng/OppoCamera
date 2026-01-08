package com.oplus.tbluniformeditor.plugins.portraitblur.node;

import android.graphics.Gainmap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: BaseNode.kt */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public /* synthetic */ class BaseNode$Companion$fillUhdrMetadata$1$5 extends FunctionReferenceImpl implements Function3<Float, Float, Float, Unit> {
    public BaseNode$Companion$fillUhdrMetadata$1$5(Object obj) {
        super(3, obj, Gainmap.class, "setEpsilonHdr", "setEpsilonHdr(FFF)V", 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3) {
        invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f, float f2, float f3) {
        ((Gainmap) this.receiver).setEpsilonHdr(f, f2, f3);
    }
}
