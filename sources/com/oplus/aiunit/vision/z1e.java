package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveSection.kt */
/* loaded from: classes10.dex */
public final class z1e extends Lambda implements Function0<String> {
    public static final z1e INSTANCE = new z1e();

    public z1e() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onSeekCapturedFrame] scaleBitmap is null, return seekBoxFrameBitmap";
    }
}
