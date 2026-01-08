package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PopoutProgressMocker.kt */
/* loaded from: classes8.dex */
public final class yih extends Lambda implements Function0<Unit> {
    final /* synthetic */ zih this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yih(zih zih) {
        super(0);
        this.this$0 = zih;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        zih zih = this.this$0;
        ValueAnimator valueAnimator = zih.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            zih.e = zih.b * 100.0f;
        }
    }
}
