package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: RemoveWatermarkImagePack.kt */
/* loaded from: classes10.dex */
public final class kqi extends Lambda implements Function2<con, String, Unit> {
    final /* synthetic */ mqi $this_apply;
    final /* synthetic */ Ref.ObjectRef<jsn> $watermarkInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kqi(mqi mqi, Ref.ObjectRef<jsn> objectRef) {
        super(2);
        this.$this_apply = mqi;
        this.$watermarkInfo = objectRef;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(con con, String str) {
        invoke(con, str);
        return Unit.INSTANCE;
    }

    public final void invoke(con con, String str) {
        mqi mqi = this.$this_apply;
        jsn jsn = mqi.e;
        jsn jsn2 = null;
        if (jsn != null) {
            opn opn = this.$watermarkInfo.element.e;
            jsn2 = jsn.a(jsn, null, null, null, null, opn != null ? opn.a(opn, null, str, null, null, con, 59) : null, null, null, null, null, null, null, false, 8175);
        }
        mqi.e = jsn2;
    }
}
