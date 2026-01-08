package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkFileOperation.kt */
/* loaded from: classes9.dex */
public final class jrn extends Lambda implements Function0<String> {
    public static final jrn INSTANCE = new jrn();

    public jrn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[exportToDstUri] resultFile not found.";
    }
}
