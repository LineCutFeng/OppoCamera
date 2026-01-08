package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIGraffitiSection.kt */
/* loaded from: classes10.dex */
public final class wc extends Lambda implements Function0<String> {
    public static final wc INSTANCE = new wc();

    public wc() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[ensureEffectView] can't create effect's view because context from fragment is null";
    }
}
