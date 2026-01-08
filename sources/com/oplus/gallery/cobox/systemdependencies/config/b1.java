package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class b1 extends Lambda implements Function2<Boolean, Boolean, Unit> {
    final /* synthetic */ c.r this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b1(c.r rVar) {
        super(2);
        this.this$0 = rVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
        invoke(bool.booleanValue(), bool2.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, boolean z2) {
        this.this$0.b.b(z2);
    }
}
