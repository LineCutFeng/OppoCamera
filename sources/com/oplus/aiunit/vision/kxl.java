package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TextOcrFuncFactory.kt */
/* loaded from: classes8.dex */
public final class kxl extends Lambda implements Function0<String> {
    public static final kxl INSTANCE = new kxl();

    public kxl() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[shouldSuppressScanWhenCameraView] mediaItem is not sync yet, skip scan.";
    }
}
