package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotContract.kt */
/* loaded from: classes9.dex */
public final class lvg extends Lambda implements Function0<String> {
    public static final lvg INSTANCE = new lvg();

    public lvg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onTransitionValueUpdate] changed TransitionDirection by transitionPercent form >1 to <1 ";
    }
}
