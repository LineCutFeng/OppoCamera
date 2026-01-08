package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileDecoder.kt */
/* loaded from: classes8.dex */
public final class r7m extends Lambda implements Function0<Boolean> {
    public static final r7m INSTANCE = new r7m();

    public r7m() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_support_ultra_hdr", false, 6));
    }
}
