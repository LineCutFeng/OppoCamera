package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.vfxsdk.common.Animator;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnalyzingAnimation.kt */
/* loaded from: classes10.dex */
public final class gt0 extends gl {
    public final Bitmap b;
    public final up9 c = null;
    public final Function0<Unit> d;
    public boolean e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gt0(Bitmap bitmap) {
        super("loading");
        ft0 ft0 = ft0.INSTANCE;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(ft0, "onAnimateStart");
        this.b = bitmap;
        this.d = ft0;
    }

    @Override // com.oplus.aiunit.vision.gl
    public final void a(xi2 xi2) {
        Intrinsics.checkNotNullParameter(xi2, "params");
        float[] fArr = xi2.b;
        Bitmap bitmap = this.b;
        fArr[0] = (float) bitmap.getWidth();
        xi2.b[1] = (float) bitmap.getHeight();
    }

    @Override // com.oplus.aiunit.vision.gl
    public final void c() {
        this.d.invoke();
    }

    @Override // com.oplus.aiunit.vision.gl
    public final void d(fj2 fj2, aj2 aj2) {
        Intrinsics.checkNotNullParameter(fj2, "coeViewWrapper");
        Intrinsics.checkNotNullParameter(aj2, "result");
        gl.g(fj2, aj2);
        fj2.d("uPicTex1", fj2.a(this.b, this.e));
        COERenderer renderer = fj2.f4161a.getRenderer();
        if (renderer != null) {
            Animator.AnimMode animMode = Animator.AnimMode.ONCE;
            String str = this.f4621a;
            renderer.setAnimMode(str, animMode);
            renderer.playAnim(str);
        }
    }

    @Override // com.oplus.aiunit.vision.gl
    public final void f(fj2 fj2, aj2 aj2) {
        Intrinsics.checkNotNullParameter(fj2, "coeViewWrapper");
        Intrinsics.checkNotNullParameter(aj2, "result");
        this.e = false;
        up9 up9 = this.c;
        if (up9 != null) {
            gl.e(fj2, aj2, "1", up9);
        }
        boolean z = this.e;
        Intrinsics.checkNotNullParameter(fj2, "coeViewWrapper");
        Intrinsics.checkNotNullParameter(aj2, "result");
        fj2.getClass();
        Intrinsics.checkNotNullParameter("useHDR", "paraName");
        COERenderer renderer = fj2.f4161a.getRenderer();
        if (renderer != null) {
            renderer.setParameter(1, "useHDR", Integer.valueOf(z ? 1 : 0));
        }
    }
}
