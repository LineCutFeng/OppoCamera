package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class b04 extends Lambda implements Function5<Integer, Integer, Float, Integer, Boolean, Integer> {
    final /* synthetic */ m71 $assetMgr;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b04(m71 m71) {
        super(5);
        this.$assetMgr = m71;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2, Float f, Integer num3, Boolean bool) {
        return invoke(num.intValue(), num2.intValue(), f.floatValue(), num3.intValue(), bool.booleanValue());
    }

    public final Integer invoke(int i, int i2, float f, int i3, boolean z) {
        return Integer.valueOf(this.$assetMgr.L0(i, i2, f, i3, z));
    }
}
