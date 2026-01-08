package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSViewModel.kt */
/* loaded from: classes8.dex */
public final class v1g extends Lambda implements Function0<String> {
    public static final v1g INSTANCE = new v1g();

    public v1g() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyLnsViewDataToShow] lnsBitmap or viewDataId is null";
    }
}
