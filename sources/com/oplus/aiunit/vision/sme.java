package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OutputVM.kt */
/* loaded from: classes10.dex */
public final class sme extends Lambda implements Function0<String> {
    public static final sme INSTANCE = new sme();

    public sme() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[executeSaveTaskAsync] no saveType, can not create SaveTask";
    }
}
