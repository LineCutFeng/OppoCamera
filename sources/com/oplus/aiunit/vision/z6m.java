package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailTransitionDrawable.kt */
/* loaded from: classes9.dex */
public final class z6m extends Lambda implements Function0<String> {
    public static final z6m INSTANCE = new z6m();

    public z6m() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateTransitionContentWhenTransitionEnd] transitionState is not TRANSITION_END ,return";
    }
}
