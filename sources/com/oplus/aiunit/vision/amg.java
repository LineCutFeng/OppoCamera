package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransitionManager.kt */
/* loaded from: classes8.dex */
public final class amg extends Lambda implements Function0<String> {
    public static final amg INSTANCE = new amg();

    public amg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doCancelAnimationIfExitRunning] transitionState is exit running, cancel the exit transition and exit photoPage immediately";
    }
}
