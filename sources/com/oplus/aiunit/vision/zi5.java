package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DiffStage.kt */
/* loaded from: classes9.dex */
public final class zi5 extends Lambda implements Function0<String> {
    public static final zi5 INSTANCE = new zi5();

    public zi5() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[close] already close ! should not close it again .";
    }
}
