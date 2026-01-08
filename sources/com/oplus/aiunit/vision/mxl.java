package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TextOcrFuncFactory.kt */
/* loaded from: classes8.dex */
public final class mxl extends Lambda implements Function0<String> {
    public static final mxl INSTANCE = new mxl();

    public mxl() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[shouldSuppressScanWhenCameraView] no scene type. permit scan.";
    }
}
