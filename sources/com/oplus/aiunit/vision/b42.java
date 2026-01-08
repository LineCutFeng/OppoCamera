package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BitmapExt.kt */
/* loaded from: classes9.dex */
public final class b42 extends Lambda implements Function0<String> {
    public static final b42 INSTANCE = new b42();

    public b42() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[cropBitmap] Config.HARDWARE is unsupported.";
    }
}
