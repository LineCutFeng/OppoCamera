package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class oz3 extends Lambda implements Function0<String> {
    public static final oz3 INSTANCE = new oz3();

    public oz3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkAllComplete][exporting] video already export success but the image is not export, please check is eof begin image export";
    }
}
