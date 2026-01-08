package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class n1 extends Lambda implements Function2<Integer, Integer, Unit> {
    final /* synthetic */ c.t this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n1(c.t tVar) {
        super(2);
        this.this$0 = tVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2) {
        this.this$0.f13807a.e().b.invoke(Integer.valueOf(i), Integer.valueOf(i2));
    }
}
