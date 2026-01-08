package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class uog extends Lambda implements Function0<String> {
    public static final uog INSTANCE = new uog();

    public uog() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[photoPageTransitionStateObserver] surface will unbind ";
    }
}
