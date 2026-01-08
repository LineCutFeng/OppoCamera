package com.oplus.aiunit.vision;

import com.oplus.vfxsdk.common.Animator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: RenderUpdateListener.kt */
/* loaded from: classes4.dex */
public final class esi extends Lambda implements Function1<Animator, Boolean> {
    public static final esi INSTANCE = new esi();

    public esi() {
        super(1);
    }

    public final Boolean invoke(Animator animator) {
        return Boolean.valueOf(!animator.isPlay());
    }
}
