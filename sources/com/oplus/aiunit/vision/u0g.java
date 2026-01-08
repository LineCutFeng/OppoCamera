package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSViewModel.kt */
/* loaded from: classes8.dex */
public final class u0g extends Lambda implements Function0<String> {
    public static final u0g INSTANCE = new u0g();

    public u0g() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[canResBeLnsDetected] lnsBitmap within the threshold, lns cannot be performed";
    }
}
