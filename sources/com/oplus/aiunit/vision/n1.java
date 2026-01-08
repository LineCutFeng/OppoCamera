package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeFaceCache.kt */
/* loaded from: classes10.dex */
public final class n1 extends Lambda implements Function0<String> {
    public static final n1 INSTANCE = new n1();

    public n1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "saveOptimizedBitmap: total cache size is = " + ((long) p1.f8306a.f3021a.size());
    }
}
