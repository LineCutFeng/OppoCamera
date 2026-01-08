package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFuncViewModel.kt */
/* loaded from: classes8.dex */
public final class ssf extends Lambda implements Function0<String> {
    public static final ssf INSTANCE = new ssf();

    public ssf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkShowOliveSlowMotionRecommend] Olive video frame rate is greater than 32, no slow motion is recommended";
    }
}
