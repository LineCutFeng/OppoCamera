package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class u7g extends Lambda implements Function0<String> {
    public static final u7g INSTANCE = new u7g();

    public u7g() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[handleHdrImageResult] skip , cause HDR present not supported";
    }
}
