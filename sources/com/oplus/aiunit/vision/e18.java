package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FilterUtils.kt */
/* loaded from: classes10.dex */
public final class e18 extends Lambda implements Function0<String> {
    public static final e18 INSTANCE = new e18();

    public e18() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getTransformSrcBitmap] cropRegion or clipRectF is null, skip cropping.";
    }
}
