package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotContract.kt */
/* loaded from: classes9.dex */
public final class bvg extends Lambda implements Function0<Boolean> {
    public static final bvg INSTANCE = new bvg();

    public bvg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_support_local_hdr_only", false, 6));
    }
}
