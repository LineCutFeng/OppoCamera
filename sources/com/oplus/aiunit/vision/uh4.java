package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageViewModel.kt */
/* loaded from: classes8.dex */
public final class uh4 extends Lambda implements Function0<Boolean> {
    public static final uh4 INSTANCE = new uh4();

    public uh4() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(!bq4.e("is_collage_guide_used", false, 6));
    }
}
