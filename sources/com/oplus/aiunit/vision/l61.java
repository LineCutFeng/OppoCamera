package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GlCanvas.kt */
/* loaded from: classes9.dex */
public final class l61 extends dgj {

    /* compiled from: GlCanvas.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ l61 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(l61 l61) {
            super(0);
            this.this$0 = l61;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            p8j p8j = this.this$0.b;
            GLES20.glDrawArrays(p8j.e, 0, p8j.f5283a);
            GlUtil.a();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l61(p8j p8j) {
        super(p8j);
        Intrinsics.checkNotNullParameter(p8j, "key");
    }

    @Override // com.oplus.aiunit.vision.dgj
    public final void d() {
        qi8.b("ArrayScreenGlCanvas.drawInternal", new a(this));
    }
}
