package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class t10 extends Lambda implements Function0<String> {
    public static final t10 INSTANCE = new t10();

    public t10() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[LoadAiFiltersTask] failed, origin AiFilterEntry is null!";
    }
}
