package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBox.kt */
/* loaded from: classes8.dex */
public final class yw3 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ cx3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yw3(cx3 cx3) {
        super(1);
        this.this$0 = cx3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        c.k kVar = this.this$0.c.p;
        kVar.b.setValue(kVar, c.k.f[0], Boolean.valueOf(z));
    }
}
