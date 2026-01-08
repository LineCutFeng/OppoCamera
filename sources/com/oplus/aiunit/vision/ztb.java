package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LoadingStage.kt */
/* loaded from: classes9.dex */
public final class ztb extends Lambda implements Function0<String> {
    public static final ztb INSTANCE = new ztb();

    public ztb() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[process] failed to process , cause paging is closed";
    }
}
