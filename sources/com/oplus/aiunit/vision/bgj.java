package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GlCanvas.kt */
/* loaded from: classes9.dex */
public final class bgj extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $fboId;
    final /* synthetic */ dgj this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bgj(int i, dgj dgj) {
        super(0);
        this.$fboId = i;
        this.this$0 = dgj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        GLES20.glBindFramebuffer(36160, this.$fboId);
        p8j p8j = this.this$0.b;
        GLES20.glViewport(0, 0, p8j.b, p8j.c);
        boolean z = GLES20.glCheckFramebufferStatus(36160) == 36053;
        GlUtil.b(z, "bindFBO: Buffer binding failed! " + GLES20.glGetError());
        GlUtil.a();
        this.this$0.d();
        GLES20.glBindFramebuffer(36160, 0);
        GlUtil.a();
    }
}
