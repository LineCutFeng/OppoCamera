package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class m8m extends Lambda implements Function0<Integer> {
    public static final m8m INSTANCE = new m8m();

    public m8m() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(bq4.f("default_tile_max_count", 9));
    }
}
