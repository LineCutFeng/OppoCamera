package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.Size;
import android.view.SurfaceControl;
import com.oplus.aiunit.vision.px6;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrTransitionScene.kt */
/* loaded from: classes10.dex */
public final class st9 extends Lambda implements Function0<Unit> {
    final /* synthetic */ SurfaceControl.Transaction $transaction;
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
            return "[updateEdrParams] displayStatus is not inited.";
        }
    }

    /* compiled from: HdrTransitionScene.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;
        final /* synthetic */ ot9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, ot9 ot9) {
            super(0);
            this.$it = z;
            this.this$0 = ot9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateEdrParams] setEdrParameters result " + this.$it + " , params : " + this.this$0.e;
        }
    }

    /* compiled from: HdrTransitionScene.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateEdrParams] ignore for brightenSession is null.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public st9(ot9 ot9, SurfaceControl.Transaction transaction) {
        super(0);
        this.this$0 = ot9;
        this.$transaction = transaction;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        ot9 ot9 = this.this$0;
        IBrightenSession iBrightenSession = ot9.j;
        if (iBrightenSession == null) {
            kg8.i("HdrTransitionScene", c.INSTANCE, 2);
        } else if (!ot9.c().b) {
            kg8.s("HdrTransitionScene", 3, null, a.INSTANCE, 4);
        } else {
            ca5 ca5 = this.this$0.c;
            if (ca5 != null) {
                ux6 ux6 = new ux6(0);
                ot9 ot92 = this.this$0;
                SurfaceControl.Transaction transaction = this.$transaction;
                ux6.b = ot92.e.b;
                Size a2 = ca5.a();
                Intrinsics.checkNotNullParameter(a2, "<set-?>");
                ux6.f11012a = a2;
                ca5.b(ux6.c);
                ca5.d(ux6.d);
                ca5.c(ux6.e);
                Rect rect = ot92.c().f8215a;
                if (!Intrinsics.areEqual(ot92.e, ux6) && !rect.isEmpty()) {
                    ot92.e = ux6;
                    kg8.c("HdrTransitionScene", 3, new b(iBrightenSession.Z3(ux6, transaction, px6.e.f8731a), ot92));
                }
            }
        }
    }
}
