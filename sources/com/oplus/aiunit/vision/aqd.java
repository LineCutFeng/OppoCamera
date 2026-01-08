package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveSaveFileTask.kt */
/* loaded from: classes10.dex */
public final class aqd extends Lambda implements Function0<String> {
    public static final aqd INSTANCE = new aqd();

    public aqd() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<onRun> srcFile is not exists, return failed!";
    }
}
