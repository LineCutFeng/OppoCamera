package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutAnimationViewBinder.kt */
/* loaded from: classes8.dex */
public final class ad4 extends Lambda implements Function0<String> {
    final /* synthetic */ hd4 $disturbanceAnimation;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ad4(hd4 hd4) {
        super(0);
        this.$disturbanceAnimation = hd4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onPopoutAnimationStop] stop " + this.$disturbanceAnimation;
    }
}
