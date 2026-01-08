package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewAnimControllerImpl.kt */
/* loaded from: classes11.dex */
public final class wsh extends Lambda implements Function1<mx0, Unit> {
    final /* synthetic */ RectF $displayRect;
    final /* synthetic */ RectF $previewRect;
    final /* synthetic */ rsh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wsh(RectF rectF, RectF rectF2, rsh rsh) {
        super(1);
        this.$displayRect = rectF;
        this.$previewRect = rectF2;
        this.this$0 = rsh;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(mx0 mx0) {
        invoke(mx0);
        return Unit.INSTANCE;
    }

    public final void invoke(mx0 mx0) {
        Intrinsics.checkNotNullParameter(mx0, "$this$runAnimationWithPublishControl");
        mx0.q(this.$displayRect);
        mx0.t(this.$previewRect);
        RectF value = this.this$0.k.getValue();
        boolean z = false;
        if (value != null && !value.isEmpty()) {
            z = true;
        }
        if (z) {
            mx0.z();
        } else {
            mx0.h();
        }
        this.this$0.d();
        mx0.e();
    }
}
