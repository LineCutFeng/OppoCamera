package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.oplus.tbluniformeditor.common.opengl2.GlUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlCanvas.kt */
/* loaded from: classes12.dex */
public final class i61 extends ds7 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i61(es7 es7) {
        super(es7);
        Intrinsics.checkNotNullParameter(es7, "key");
    }

    @Override // com.oplus.aiunit.vision.ds7
    public final void e() {
        es7 es7 = this.b;
        GLES20.glDrawArrays(es7.e, 0, es7.f4860a);
        GlUtil.a();
    }
}
