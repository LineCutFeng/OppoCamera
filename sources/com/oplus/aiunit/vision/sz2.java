package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CapsuleTitleView.kt */
/* loaded from: classes10.dex */
public final class sz2 extends Lambda implements Function0<String> {
    public static final sz2 INSTANCE = new sz2();

    public sz2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculateMaxTextWidth] view is not a childView,unable to calculate result";
    }
}
