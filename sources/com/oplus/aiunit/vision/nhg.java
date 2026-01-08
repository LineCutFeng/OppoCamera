package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveViewModel.kt */
/* loaded from: classes8.dex */
public final class nhg extends Lambda implements Function0<Boolean> {
    public static final nhg INSTANCE = new nhg();

    public nhg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_support_olive", false, 6));
    }
}
