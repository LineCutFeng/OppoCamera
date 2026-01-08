package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVideoSupportChecker.kt */
/* loaded from: classes8.dex */
public final class x6e extends Lambda implements Function0<String> {
    public static final x6e INSTANCE = new x6e();

    public x6e() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isVideoSupportByDecoder] not original photo, return false";
    }
}
