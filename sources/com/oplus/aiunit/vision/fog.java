package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class fog extends Lambda implements Function0<String> {
    public static final fog INSTANCE = new fog();

    public fog() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[handleTouchEventForIntegrationUITransition] hasIntegrationUI transition, but no integrationUIGestureToken!!!";
    }
}
