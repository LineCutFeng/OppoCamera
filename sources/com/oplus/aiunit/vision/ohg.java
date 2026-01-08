package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveViewModel.kt */
/* loaded from: classes8.dex */
public final class ohg extends Lambda implements Function0<Boolean> {
    public static final ohg INSTANCE = new ohg();

    public ohg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("is_support_olive_edr_rate", false, 4));
    }
}
