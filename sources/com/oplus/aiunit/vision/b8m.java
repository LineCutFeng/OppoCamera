package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class b8m extends Lambda implements Function0<Boolean> {
    public static final b8m INSTANCE = new b8m();

    public b8m() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("is_support_tile_level_optimization", false, 6));
    }
}
