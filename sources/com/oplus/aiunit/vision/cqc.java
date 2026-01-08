package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MeicamExportVideoEngine.kt */
/* loaded from: classes6.dex */
public final class cqc extends Lambda implements Function0<String> {
    public static final cqc INSTANCE = new cqc();

    public cqc() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "Failed to apply 2D transform: videoClip or transform2D is null";
    }
}
