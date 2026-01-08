package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineClimberStateMachine.kt */
/* loaded from: classes9.dex */
public final class h1m extends Lambda implements Function0<String> {
    public static final h1m INSTANCE = new h1m();

    public h1m() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[falloffToCorrectFailedAction]Fall off to idle to retry";
    }
}
