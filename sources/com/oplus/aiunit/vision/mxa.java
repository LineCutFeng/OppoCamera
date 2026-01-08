package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: ImageResizeUtil.kt */
/* loaded from: classes9.dex */
public final class mxa extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.DoubleRef $newScaleImageH;
    final /* synthetic */ Ref.DoubleRef $newScaleImageW;
    final /* synthetic */ double $whRatio;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mxa(Ref.DoubleRef doubleRef, Ref.DoubleRef doubleRef2, double d) {
        super(0);
        this.$newScaleImageW = doubleRef;
        this.$newScaleImageH = doubleRef2;
        this.$whRatio = d;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getLimitLength newScaleImageW:" + this.$newScaleImageW.element + ", newScaleImageH:" + this.$newScaleImageH.element + ", whRatio:" + this.$whRatio;
    }
}
