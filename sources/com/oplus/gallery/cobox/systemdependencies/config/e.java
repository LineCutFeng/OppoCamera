package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class e extends Lambda implements Function3<Integer, Float, Float, Unit> {
    final /* synthetic */ c.b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(c.b bVar) {
        super(3);
        this.this$0 = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Float f, Float f2) {
        invoke(num.intValue(), f.floatValue(), f2.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, float f, float f2) {
        this.this$0.f13789a.k().f13786a.invoke(Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
    }
}
