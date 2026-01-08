package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.aiunit.vision.t34;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class s0 extends Lambda implements Function2<Boolean, Boolean, Unit> {
    final /* synthetic */ c.o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s0(c.o oVar) {
        super(2);
        this.this$0 = oVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
        invoke(bool.booleanValue(), bool2.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, boolean z2) {
        this.this$0.f13802a.f().e.invoke((t34.b) Boolean.valueOf(z), Boolean.valueOf(z2));
    }
}
