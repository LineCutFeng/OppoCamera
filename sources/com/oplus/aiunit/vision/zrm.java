package com.oplus.aiunit.vision;

import android.view.animation.AnimationUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSystem.kt */
/* loaded from: classes8.dex */
public final class zrm extends Lambda implements Function0<Long> {
    public static final zrm INSTANCE = new zrm();

    public zrm() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(AnimationUtils.currentAnimationTimeMillis());
    }
}
