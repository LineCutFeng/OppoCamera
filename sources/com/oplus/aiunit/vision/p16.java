package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.base.SizeChangeFrom;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditImpl.kt */
/* loaded from: classes10.dex */
public final class p16 extends Lambda implements Function0<vjn> {
    final /* synthetic */ m16 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p16(m16 m16) {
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
    public final vjn invoke() {
        m16 m16 = this.this$0;
        vjn vjn = new vjn(m16.f7000a, m16.c);
        vjn.c = new qum(this.this$0);
        return vjn;
    }
}
