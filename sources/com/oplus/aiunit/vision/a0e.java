package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveFrameFillerChecker.kt */
/* loaded from: classes8.dex */
public final class a0e extends Lambda implements Function0<String> {
    public static final a0e INSTANCE = new a0e();

    public a0e() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getOliveVideoInfo] failed to open uri fd";
    }
}
