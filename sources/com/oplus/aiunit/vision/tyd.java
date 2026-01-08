package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class tyd extends Lambda implements Function0<Boolean> {
    public static final tyd INSTANCE = new tyd();

    public tyd() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z = false;
        if (bq4.e("is_mtk_platform", false, 4)) {
            if (!(bi8.f2380a ? ((Boolean) ci8.x3.getValue()).booleanValue() : false)) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
