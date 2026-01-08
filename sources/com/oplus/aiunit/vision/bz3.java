package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportManager.kt */
/* loaded from: classes8.dex */
public final class bz3 extends Lambda implements Function0<String> {
    public static final bz3 INSTANCE = new bz3();

    public bz3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[enqueueFrame][exporting] playback has exportCompleted, notify eof";
    }
}
