package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportManager.kt */
/* loaded from: classes8.dex */
public final class gz3 extends Lambda implements Function0<String> {
    public static final gz3 INSTANCE = new gz3();

    public gz3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[requestCancel][exporting] exportWorker is null, did you have create it?";
    }
}
