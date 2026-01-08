package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: NotifyingStage.kt */
/* loaded from: classes9.dex */
public final class tmd extends Lambda implements Function0<String> {
    public static final tmd INSTANCE = new tmd();

    public tmd() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[process] failed to process , cause paging is closed";
    }
}
