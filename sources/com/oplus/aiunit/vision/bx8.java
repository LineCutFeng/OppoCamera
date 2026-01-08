package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GeoUpdateJob.kt */
/* loaded from: classes8.dex */
public final class bx8 extends Lambda implements Function0<String> {
    public static final bx8 INSTANCE = new bx8();

    public bx8() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[GeoUpdateJob] locale has changed, reschedule a job";
    }
}
