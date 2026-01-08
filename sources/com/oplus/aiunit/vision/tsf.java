package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFuncViewModel.kt */
/* loaded from: classes8.dex */
public final class tsf extends Lambda implements Function0<String> {
    public static final tsf INSTANCE = new tsf();

    public tsf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkShowOliveSlowMotionRecommend] Olive video resolution is greater than 2K, no slow motion is recommended";
    }
}
