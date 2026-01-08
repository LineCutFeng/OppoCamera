package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoStrategyLookup.kt */
/* loaded from: classes9.dex */
public final class wxg extends Lambda implements Function0<Boolean> {
    public static final wxg INSTANCE = new wxg();

    public wxg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("is_single_surfaceview_device", false, 4));
    }
}
