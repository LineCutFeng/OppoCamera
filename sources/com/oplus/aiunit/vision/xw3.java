package com.oplus.aiunit.vision;

import android.view.animation.AnimationUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBox.kt */
/* loaded from: classes8.dex */
public final class xw3 extends Lambda implements Function0<Long> {
    public static final xw3 INSTANCE = new xw3();

    public xw3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(AnimationUtils.currentAnimationTimeMillis());
    }
}
