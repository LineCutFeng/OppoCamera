package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShutdownSystem.kt */
/* loaded from: classes8.dex */
public final class ykk extends Lambda implements Function0<String> {
    public static final ykk INSTANCE = new ykk();

    public ykk() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[destroyMaterialAssets] no assetManager to destroy decorationAssets";
    }
}
