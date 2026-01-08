package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: TimelinePinchController.kt */
/* loaded from: classes8.dex */
public final class pcm extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.FloatRef $diffDistance;
    final /* synthetic */ Ref.FloatRef $velocity;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pcm(Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
        super(0);
        this.$velocity = floatRef;
        this.$diffDistance = floatRef2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onScaleRotate > after reduce velocity:" + this.$velocity.element + " diffDistance:" + this.$diffDistance.element;
    }
}
