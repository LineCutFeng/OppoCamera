package com.oplus.aiunit.vision;

import android.graphics.PointF;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSystem.kt */
/* loaded from: classes8.dex */
public final class dsm extends Lambda implements Function2<Float, Float, PointF> {
    final /* synthetic */ orm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dsm(orm orm) {
        super(2);
        this.this$0 = orm;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ PointF invoke(Float f, Float f2) {
        return invoke(f.floatValue(), f2.floatValue());
    }

    public final PointF invoke(float f, float f2) {
        return this.this$0.u.d(f, f2);
    }
}
