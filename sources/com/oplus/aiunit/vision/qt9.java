package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrTransitionScene.kt */
/* loaded from: classes10.dex */
public final class qt9 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ ot9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qt9(ot9 ot9) {
        super(0);
        this.this$0 = ot9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        this.this$0.e.b();
        ot9 ot9 = this.this$0;
        IBrightenSession iBrightenSession = ot9.j;
        if (iBrightenSession != null) {
            return Boolean.valueOf(IBrightenSession.a.a(iBrightenSession, ot9.e, null, 6));
        }
        return null;
    }
}
