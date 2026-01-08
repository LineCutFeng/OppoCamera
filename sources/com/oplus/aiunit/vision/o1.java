package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeFaceCache.kt */
/* loaded from: classes10.dex */
public final class o1 extends Lambda implements Function0<String> {
    public static final o1 INSTANCE = new o1();

    public o1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "saveRefBitmap: total cache size is = " + ((long) p1.f8306a.f3021a.size());
    }
}
