package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConciseMaskTipsSection.kt */
/* loaded from: classes8.dex */
public final class fef extends Lambda implements Function0<String> {
    public static final fef INSTANCE = new fef();

    public fef() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[shouldHidePageWhenMaskHided] skip, isSwitchingDisplay=true";
    }
}
