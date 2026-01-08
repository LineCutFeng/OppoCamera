package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class m extends Lambda implements Function2<Integer, Integer, Unit> {
    final /* synthetic */ c.b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m(c.b bVar) {
        super(2);
        this.this$0 = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2) {
        c.b bVar = this.this$0;
        KProperty<Object>[] kPropertyArr = c.b.m;
        bVar.e(i2);
    }
}
