package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HealthScanner.kt */
/* loaded from: classes9.dex */
public final class lw9 extends Lambda implements Function0<String> {
    public static final lw9 INSTANCE = new lw9();

    public lw9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[init], health_file_classify plugin not download, can't use scanner!";
    }
}
