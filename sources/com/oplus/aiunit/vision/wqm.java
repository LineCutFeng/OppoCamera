package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.foundation.opengl.transform.AxisAngleTransform;
import com.oplus.gallery.foundation.opengl.transform.CompoundMatrixProxy;
import com.oplus.gallery.foundation.opengl.transform.TiltTransform;
import com.oplus.gallery.photoeditor.editingvvm.preview.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformRemember.kt */
/* loaded from: classes10.dex */
public final class wqm extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $onRemoved;
    final /* synthetic */ tqm $transformRecord;
    final /* synthetic */ yqm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wqm(yqm yqm, tqm tqm, Function0<Unit> function0) {
        super(0);
        this.this$0 = yqm;
        this.$transformRecord = tqm;
        this.$onRemoved = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        int i;
        yqm yqm = this.this$0;
        tqm tqm = this.$transformRecord;
        yqm.getClass();
        tqm a2 = vqm.a(tqm);
        z4a z4a = yqm.f12676a;
        mth mth = (mth) han.b(z4a, "PreviewVM/PreviewAnimationProperties");
        if (mth != null) {
            int i2 = a2.v ? a2.u : 0;
            if (a2.t) {
                boolean z = a2.q;
                i = a2.s;
                if (z) {
                    i = -i;
                }
            } else {
                i = 0;
            }
            c[] cVarArr = new c[5];
            cVarArr[0] = new c.j(f3b.c(a2.j));
            RectF c = f3b.c(a2.k);
            float width = c.width();
            float height = c.height();
            RectF rectF = mth.j;
            float j = ((float) 1) / oya.j(width, height, rectF.width(), rectF.height(), 2);
            CompoundMatrixProxy compoundMatrixProxy = new CompoundMatrixProxy();
            compoundMatrixProxy.set(a2.y);
            compoundMatrixProxy.scale(j, j, j);
            RectF rectF2 = new RectF(mth.g.a());
            AxisAngleTransform axisAngleTransform = a2.x;
            if (axisAngleTransform != null) {
                compoundMatrixProxy.setAxisAngleTransform(axisAngleTransform);
                compoundMatrixProxy.makeFinalMatrix(rectF2.centerX(), rectF2.centerY());
                compoundMatrixProxy.set(compoundMatrixProxy.getFinalMatrix());
            }
            compoundMatrixProxy.setTiltTransform(new TiltTransform(0.0f, 0.0f, c.width(), c.height(), false, 16, null));
            cVarArr[1] = new c.k(compoundMatrixProxy);
            cVarArr[2] = new c.i(-((float) i2), (float) i, 0.0f);
            cVarArr[3] = c.n.f14997a;
            cVarArr[4] = c.e.f14988a;
            for (int i3 = 0; i3 < 5; i3++) {
                han.e(z4a, "Preview/AnimationCommand", cVarArr[i3]);
            }
        }
        this.$onRemoved.invoke();
    }
}
