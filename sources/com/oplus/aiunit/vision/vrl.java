package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TableMonitor.kt */
/* loaded from: classes9.dex */
public final class vrl extends Lambda implements Function0<String> {
    public static final vrl INSTANCE = new vrl();

    public vrl() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getUpdateDiffValues: content not change, return!";
    }
}
