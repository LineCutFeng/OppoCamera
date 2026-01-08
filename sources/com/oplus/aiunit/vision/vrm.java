package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.config.c;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSystem.kt */
/* loaded from: classes8.dex */
public final class vrm extends Lambda implements Function0<Unit> {
    final /* synthetic */ orm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vrm(orm orm) {
        super(0);
        this.this$0 = orm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        t1 m = this.this$0.m();
        c.k T0 = m != null ? m.T0() : null;
        if (T0 != null) {
            T0.a();
        }
    }
}
