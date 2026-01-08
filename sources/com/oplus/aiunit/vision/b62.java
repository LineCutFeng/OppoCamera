package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BlendBitmapAnimation.kt */
/* loaded from: classes9.dex */
public final class b62 extends Lambda implements Function0<String> {
    public static final b62 INSTANCE = new b62();

    public b62() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "animation already running. skip start...";
    }
}
