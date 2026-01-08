package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: StudyScanner.kt */
/* loaded from: classes9.dex */
public final class dgl extends Lambda implements Function0<String> {
    public static final dgl INSTANCE = new dgl();

    public dgl() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[scanData], prepareScanData fail.";
    }
}
