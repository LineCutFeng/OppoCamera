package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BlurButtonWrapperView.kt */
/* loaded from: classes8.dex */
public final class l72 extends Lambda implements Function0<String> {
    public static final l72 INSTANCE = new l72();

    public l72() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "button layout was not defined, make sure this is under expectation";
    }
}
