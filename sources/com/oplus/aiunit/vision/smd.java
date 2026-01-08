package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: NotifyingStage.kt */
/* loaded from: classes9.dex */
public final class smd extends Lambda implements Function0<String> {
    public static final smd INSTANCE = new smd();

    public smd() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[performNotifyDataResult] failed to notify , cause listeners is empty";
    }
}
