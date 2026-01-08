package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DoublePathModelLoadingTemplate.kt */
/* loaded from: classes9.dex */
public abstract class ls5 extends hm4 {
    public final String s = "";
    public tt7 t;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ls5(Context context, y1d y1d) {
        super(context, y1d, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(y1d, "modelConfig");
    }

    @Override // com.oplus.aiunit.vision.rn
    public void f() {
        kg8.e(c(), "onSuccess", null);
        tt7 tt7 = this.t;
        y1d y1d = this.d;
        if (tt7 != null) {
            String f = tt7.f();
            Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
            y1d.p(f);
        }
        y1d.q(n());
        this.t = null;
    }

    @Override // com.oplus.aiunit.vision.b3d
    public final String l() {
        return this.s;
    }

    @Override // com.oplus.aiunit.vision.hm4
    public final tt7 r() {
        boolean z;
        tt7 tt7 = this.t;
        if (tt7 == null) {
            y1d y1d = this.d;
            tt7 f = y1d.f();
            pv7.r(f);
            boolean z2 = false;
            if (f.e()) {
                String[] list = f.b.list();
                Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                if (list.length == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    z2 = true;
                }
            }
            if (z2) {
                if (Intrinsics.areEqual(f.f(), y1d.d())) {
                    tt7 = y1d.j();
                    pv7.r(tt7);
                    this.t = tt7;
                }
            }
            tt7 = f;
            this.t = tt7;
        }
        return tt7;
    }

    @Override // com.oplus.aiunit.vision.hm4
    public final tt7 s() {
        return new tt7(this.d.d());
    }
}
