package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SeamlessTransitionAnimation.kt */
/* loaded from: classes8.dex */
public final class lhj extends Lambda implements Function0<String> {
    public static final lhj INSTANCE = new lhj();

    public lhj() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "prepare seamlessTransitionAnimation failed, fragment`s view is null";
    }
}
