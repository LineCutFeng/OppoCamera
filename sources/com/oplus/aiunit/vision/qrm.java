package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.orm;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSystem.kt */
/* loaded from: classes8.dex */
public final class qrm extends Lambda implements Function2<Float, Float, Object> {
    final /* synthetic */ Function2<Float, Float, Object> $onResult;
    final /* synthetic */ orm.a this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Float, ? super java.lang.Float, java.lang.Object> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qrm(orm.a aVar, Function2<? super Float, ? super Float, Object> function2) {
        super(2);
        this.this$0 = aVar;
        this.$onResult = function2;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Float f, Float f2) {
        return invoke(f.floatValue(), f2.floatValue());
    }

    public final Object invoke(float f, float f2) {
        ipm invoke = this.this$0.f8188a.invoke();
        return orm.a.c("RenderTarget", invoke != null ? invoke.d : null, f, f2, this.$onResult);
    }
}
