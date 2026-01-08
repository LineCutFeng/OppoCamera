package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class n04 extends Lambda implements Function0<String> {
    public static final n04 INSTANCE = new n04();

    public n04() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[enqueueFrame][exporting] preview to cover is not completed, wait next loop";
    }
}
