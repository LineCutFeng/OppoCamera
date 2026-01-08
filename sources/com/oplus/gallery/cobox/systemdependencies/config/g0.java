package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class g0 extends Lambda implements Function2<Float, Float, Unit> {
    final /* synthetic */ c.j this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g0(c.j jVar) {
        super(2);
        this.this$0 = jVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
        invoke(f.floatValue(), f2.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f, float f2) {
        this.this$0.f13797a.j().f9251a.invoke(Float.valueOf(f), Float.valueOf(f2));
    }
}
