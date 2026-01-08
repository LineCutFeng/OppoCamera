package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ContentDraggingManager.kt */
/* loaded from: classes8.dex */
public final class cy3 extends Lambda implements Function1<pv5, Boolean> {
    final /* synthetic */ boolean $isLongPressed;
    final /* synthetic */ ra7 $srcEntity;
    final /* synthetic */ float $x;
    final /* synthetic */ float $y;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cy3(ra7 ra7, float f, float f2, boolean z) {
        super(1);
        this.$srcEntity = ra7;
        this.$x = f;
        this.$y = f2;
        this.$isLongPressed = z;
    }

    public final Boolean invoke(pv5 pv5) {
        Intrinsics.checkNotNullParameter(pv5, "$this$setupDraggingStrategy");
        return Boolean.valueOf(pv5.f(this.$srcEntity, this.$x, this.$y, this.$isLongPressed));
    }
}
