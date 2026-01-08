package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVideoSupportChecker.kt */
/* loaded from: classes8.dex */
public final class v6e extends Lambda implements Function0<String> {
    public static final v6e INSTANCE = new v6e();

    public v6e() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getCodecType] not original photo, return false";
    }
}
