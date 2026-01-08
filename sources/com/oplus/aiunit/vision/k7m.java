package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileDecoder.kt */
/* loaded from: classes8.dex */
public final class k7m extends Lambda implements Function0<String> {
    public static final k7m INSTANCE = new k7m();

    public k7m() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[adjustBitmapColorSpaceIfNeeded] bitmap is null or recycled, return!";
    }
}
