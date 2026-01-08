package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: NotifyingStage.kt */
/* loaded from: classes9.dex */
public final class vmd extends Lambda implements Function0<String> {
    public static final vmd INSTANCE = new vmd();

    public vmd() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[process] failed to process , cause result is null";
    }
}
