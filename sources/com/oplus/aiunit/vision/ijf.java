package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class ijf extends Lambda implements Function0<String> {
    public static final ijf INSTANCE = new ijf();

    public ijf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateBrightnessStateIfNeed] isSupportBrightenUniformity=true, no need control brightness in photo page";
    }
}
