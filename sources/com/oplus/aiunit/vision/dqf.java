package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsOverlayTouchEventHandler.kt */
/* loaded from: classes9.dex */
public final class dqf extends Lambda implements Function0<String> {
    public static final dqf INSTANCE = new dqf();

    public dqf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<updateCanInterceptDetailsSlideDown> touch down in statusBar area, wont intercept slide down event.";
    }
}
