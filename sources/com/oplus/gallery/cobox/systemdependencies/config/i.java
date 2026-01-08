package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class i extends Lambda implements Function3<Integer, Integer, Integer, Unit> {
    final /* synthetic */ c.b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i(c.b bVar) {
        super(3);
        this.this$0 = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Integer num3) {
        invoke(num.intValue(), num2.intValue(), num3.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2, int i3) {
        this.this$0.f13789a.k().h.invoke(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }
}
