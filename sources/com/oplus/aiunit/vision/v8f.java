package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class v8f extends Lambda implements Function0<String> {
    public static final v8f INSTANCE = new v8f();

    public v8f() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[startHdrImageAnimationIfNeed] session is null, return！";
    }
}
