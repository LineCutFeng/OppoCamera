package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecycleBinAutoCleaner.kt */
/* loaded from: classes10.dex */
public final class cki extends Lambda implements Function0<String> {
    public static final cki INSTANCE = new cki();

    public cki() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "autoDeleteExpiredFile, not need delete, return";
    }
}
