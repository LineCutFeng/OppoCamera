package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkImagePack.kt */
/* loaded from: classes10.dex */
public final class gsn extends Lambda implements Function2<con, String, Unit> {
    final /* synthetic */ isn $imagePack;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gsn(isn isn) {
        super(2);
        this.$imagePack = isn;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(con con, String str) {
        invoke(con, str);
        return Unit.INSTANCE;
    }

    public final void invoke(con con, String str) {
        isn isn = this.$imagePack;
        jsn jsn = isn.e;
        jsn jsn2 = null;
        opn opn = null;
        if (jsn != null) {
            opn opn2 = jsn.e;
            if (opn2 != null) {
                opn = opn.a(opn2, null, str, null, null, con, 59);
            }
            jsn2 = jsn.a(jsn, null, null, null, null, opn, null, null, null, null, null, null, false, 8175);
        }
        isn.e = jsn2;
    }
}
