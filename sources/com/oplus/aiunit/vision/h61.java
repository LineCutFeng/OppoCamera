package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GlCanvas.kt */
/* loaded from: classes9.dex */
public final class h61 extends cs7 {

    /* compiled from: GlCanvas.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ h61 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(h61 h61) {
            super(0);
            this.this$0 = h61;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            fs7 fs7 = this.this$0.b;
            GLES20.glDrawArrays(fs7.e, 0, fs7.f5283a);
            GLES20.glFlush();
            GlUtil.a();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h61(fs7 fs7) {
        super(fs7);
        Intrinsics.checkNotNullParameter(fs7, "key");
    }

    @Override // com.oplus.aiunit.vision.cs7
    public final void e() {
        qi8.b("ArrayFboGlCanvas.drawInternal", new a(this));
    }
}
