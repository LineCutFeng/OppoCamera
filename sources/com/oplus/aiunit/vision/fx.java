package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.foundation.opengl.transform.AxisAngleTransform;
import com.oplus.gallery.foundation.opengl.transform.CompoundMatrixProxy;
import com.oplus.gallery.photoeditor.editingvvm.preview.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionEnterOrExitAnimation.kt */
/* loaded from: classes10.dex */
public final class fx extends Lambda implements Function0<Unit> {
    final /* synthetic */ tqm $it;
    final /* synthetic */ Function0<Unit> $onNoTransformTextureUpdated;
    final /* synthetic */ hx this$0;

    /* compiled from: AiCompositionEnterOrExitAnimation.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "enterAnimation. No transform texture updated.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fx(hx hxVar, tqm tqm, Function0<Unit> function0) {
        super(0);
        this.this$0 = hxVar;
        this.$it = tqm;
        this.$onNoTransformTextureUpdated = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        mth mth;
        kg8.c("AiCompositionEnterOrExitAnimation", 3, a.INSTANCE);
        hx hxVar = this.this$0;
        tqm tqm = this.$it;
        hxVar.getClass();
        tqm a2 = vqm.a(tqm);
        xpa xpa = hxVar.b;
        if (!(xpa == null || (mth = (mth) han.b(xpa, "PreviewVM/PreviewAnimationProperties")) == null)) {
            c[] cVarArr = new c[4];
            cVarArr[0] = new c.j(f3b.c(a2.j));
            RectF c = f3b.c(a2.k);
            float width = c.width();
            float height = c.height();
            RectF rectF = mth.j;
            float j = ((float) 1) / oya.j(width, height, rectF.width(), rectF.height(), 2);
            CompoundMatrixProxy compoundMatrixProxy = new CompoundMatrixProxy();
            compoundMatrixProxy.set(a2.i);
            compoundMatrixProxy.scale(j, j, j);
            RectF rectF2 = new RectF(mth.g.a());
            AxisAngleTransform axisAngleTransform = a2.x;
            if (axisAngleTransform != null) {
                compoundMatrixProxy.setAxisAngleTransform(axisAngleTransform);
                compoundMatrixProxy.makeFinalMatrix(rectF2.centerX(), rectF2.centerY());
                compoundMatrixProxy.set(compoundMatrixProxy.getFinalMatrix());
            }
            cVarArr[1] = new c.k(compoundMatrixProxy);
            cVarArr[2] = c.n.f14997a;
            cVarArr[3] = c.e.f14988a;
            for (int i = 0; i < 4; i++) {
                han.e(xpa, "Preview/AnimationCommand", cVarArr[i]);
            }
        }
        xpa xpa2 = this.this$0.b;
        if (xpa2 != null) {
            han.e(xpa2, "Preview/AnimationCommand", c.f.f14989a);
        }
        this.$onNoTransformTextureUpdated.invoke();
    }
}
