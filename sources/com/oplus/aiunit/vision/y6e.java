package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVideoSupportChecker.kt */
/* loaded from: classes8.dex */
public final class y6e extends Lambda implements Function0<String> {
    public static final y6e INSTANCE = new y6e();

    public y6e() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isVideoSupportByDecoder] dependInfo is null, return false";
    }
}
