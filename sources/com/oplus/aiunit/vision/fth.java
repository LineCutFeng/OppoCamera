package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewAnimControllerImpl.kt */
/* loaded from: classes11.dex */
public final class fth extends Lambda implements Function1<mx0, Unit> {
    final /* synthetic */ int $height;
    final /* synthetic */ int $width;
    final /* synthetic */ boolean $withAnimation;
    final /* synthetic */ rsh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fth(int i, int i2, rsh rsh, boolean z) {
        super(1);
        this.$width = i;
        this.$height = i2;
        this.this$0 = rsh;
        this.$withAnimation = z;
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
        mx0.r(this.$width, this.$height, true);
        rsh rsh = this.this$0;
        rsh.d.h();
        rsh.d();
        if (!this.$withAnimation) {
            mx0.e();
        }
    }
}
