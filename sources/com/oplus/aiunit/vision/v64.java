package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CodecPool.kt */
/* loaded from: classes9.dex */
public final class v64 extends Lambda implements Function0<String> {
    public static final v64 INSTANCE = new v64();

    public v64() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "recycle, not found codec record, release it.";
    }
}
