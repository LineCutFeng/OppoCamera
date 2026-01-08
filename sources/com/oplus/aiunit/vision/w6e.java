package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVideoSupportChecker.kt */
/* loaded from: classes8.dex */
public final class w6e extends Lambda implements Function0<String> {
    public static final w6e INSTANCE = new w6e();

    public w6e() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getOliveVideoDependInfo] failed to open uri fd";
    }
}
