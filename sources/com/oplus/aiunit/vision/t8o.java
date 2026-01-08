package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: YUVDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class t8o extends Lambda implements Function0<String> {
    public static final t8o INSTANCE = new t8o();

    public t8o() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "requestContentBitmap. Failed. yuvData is null.";
    }
}
