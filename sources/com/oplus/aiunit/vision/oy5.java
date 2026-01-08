package com.oplus.aiunit.vision;

import android.view.SurfaceControl;
import com.oplus.aiunit.vision.px6;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DualImageHdrMode.kt */
/* loaded from: classes10.dex */
public final class oy5 extends Lambda implements Function0<Unit> {
    final /* synthetic */ SurfaceControl.Transaction $transaction;
    final /* synthetic */ ey5 this$0;

    /* compiled from: DualImageHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;
        final /* synthetic */ ey5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, ey5 ey5) {
            super(0);
            this.$it = z;
            this.this$0 = ey5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateEdrParams] setEdrParameters result " + this.$it + ", params : " + this.this$0.d;
        }
    }

    /* compiled from: DualImageHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateEdrParams] brightenSession is null.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oy5(ey5 ey5, SurfaceControl.Transaction transaction) {
        super(0);
        this.this$0 = ey5;
        this.$transaction = transaction;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        ey5 ey5 = this.this$0;
        IBrightenSession iBrightenSession = ey5.g;
        if (iBrightenSession == null) {
            kg8.H("DualImageHdrMode", 3, b.INSTANCE);
        } else {
            kg8.c("DualImageHdrMode", 3, new a(iBrightenSession.Z3(ey5.d, this.$transaction, px6.c.f8729a), this.this$0));
        }
    }
}
