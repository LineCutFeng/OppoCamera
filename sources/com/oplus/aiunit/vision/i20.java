package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class i20 extends Lambda implements Function0<String> {
    public static final i20 INSTANCE = new i20();

    public i20() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[SaveStyleTask] failed, style is null!";
    }
}
