package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSystem.kt */
/* loaded from: classes8.dex */
public final class urm extends Lambda implements Function2<Float, Float, ra7> {
    final /* synthetic */ orm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public urm(orm orm) {
        super(2);
        this.this$0 = orm;
    }

    public final ra7 invoke(float f, float f2) {
        return orm.i(this.this$0, f, f2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ ra7 invoke(Float f, Float f2) {
        return invoke(f.floatValue(), f2.floatValue());
    }
}
