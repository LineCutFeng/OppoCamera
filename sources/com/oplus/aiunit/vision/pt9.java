package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: HdrTransitionScene.kt */
/* loaded from: classes10.dex */
public final class pt9 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ot9 this$0;

    /* compiled from: HdrTransitionScene.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[closeBrightenSession] close HDR session";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pt9(ot9 ot9) {
        super(0);
        this.this$0 = ot9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.i("HdrTransitionScene", a.INSTANCE, 2);
        ot9 ot9 = this.this$0;
        KProperty<Object>[] kPropertyArr = ot9.m;
        ot9.getClass();
        ot9.f.setValue(ot9, ot9.m[0], Boolean.FALSE);
        IBrightenSession iBrightenSession = this.this$0.j;
        if (iBrightenSession != null) {
            iBrightenSession.reset();
        }
        IBrightenSession iBrightenSession2 = this.this$0.j;
        if (iBrightenSession2 != null) {
            iBrightenSession2.close();
        }
        ot9 ot92 = this.this$0;
        ot92.j = null;
        ot92.l = false;
    }
}
