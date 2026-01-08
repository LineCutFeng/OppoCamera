package com.oplus.aiunit.vision;

import com.oplus.nearx.track.internal.record.TrackBean;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;

/* compiled from: TrackRecordManager.kt */
/* loaded from: classes11.dex */
public final class nnm extends Lambda implements Function4<Integer, Boolean, Boolean, Integer, Unit> {
    final /* synthetic */ Function5 $callBack;
    final /* synthetic */ TrackBean $filterResult;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nnm(Function5 function5, TrackBean trackBean) {
        super(4);
        this.$callBack = function5;
        this.$filterResult = trackBean;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool, Boolean bool2, Integer num2) {
        invoke(num.intValue(), bool.booleanValue(), bool2.booleanValue(), num2.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, boolean z, boolean z2, int i2) {
        this.$callBack.invoke(this.$filterResult, Integer.valueOf(i), Boolean.valueOf(z2), Boolean.valueOf(z), Integer.valueOf(i2));
    }
}
