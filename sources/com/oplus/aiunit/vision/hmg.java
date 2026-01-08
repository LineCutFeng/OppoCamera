package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransitionManager.kt */
/* loaded from: classes8.dex */
public final class hmg extends Lambda implements Function0<String> {
    public static final hmg INSTANCE = new hmg();

    public hmg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doExitPositionTransition] end animation rect is empty , calculate it again";
    }
}
