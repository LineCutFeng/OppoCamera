package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.meicam.sdk.NvsStreamingContext;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.base.SizeChangeFrom;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditImpl.kt */
/* loaded from: classes10.dex */
public final class r16 extends Lambda implements Function0<pkn> {
    final /* synthetic */ m16 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r16(m16 m16) {
        super(0);
        this.this$0 = m16;
    }

    public static final void invoke$lambda$1$lambda$0(m16 m16, SizeChangeFrom sizeChangeFrom, int i, int i2) {
        Intrinsics.checkNotNullParameter(m16, "this$0");
        Intrinsics.checkNotNullParameter(sizeChangeFrom, TypedValues.TransitionType.S_FROM);
        jbe jbe = m16.k;
        if (jbe != null) {
            jbe.f(sizeChangeFrom, i, i2);
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final pkn invoke() {
        m16 m16 = this.this$0;
        NvsStreamingContext nvsStreamingContext = m16.f7000a;
        wam wam = m16.c;
        fgn fgn = m16.d.f4582a;
        pkn pkn = new pkn(nvsStreamingContext, wam, fgn.b, qxi.d(fgn.f), this.this$0.d.f4582a.d.floatValue());
        pkn.h = new mok(this.this$0, 7);
        return pkn;
    }
}
