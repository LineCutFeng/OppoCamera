package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.config.c;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSystem.kt */
/* loaded from: classes8.dex */
public final class wrm extends Lambda implements Function0<Float> {
    final /* synthetic */ orm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wrm(orm orm) {
        super(0);
        this.this$0 = orm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        c.t e;
        t1 m = this.this$0.m();
        return Float.valueOf((m == null || (e = m.e()) == null) ? 1.0f : e.c());
    }
}
