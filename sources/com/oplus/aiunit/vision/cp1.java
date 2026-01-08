package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseEffectComponent.kt */
/* loaded from: classes10.dex */
public final class cp1 extends Lambda implements Function0<RectF> {
    final /* synthetic */ ep1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cp1(ep1 ep1) {
        super(0);
        this.this$0 = ep1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final RectF invoke() {
        j3a<RectF> j3a;
        mth mth = (mth) han.b(this.this$0.f3788a.K(), "PreviewVM/PreviewAnimationProperties");
        if (mth == null || (j3a = mth.e) == null) {
            return null;
        }
        return j3a.a();
    }
}
