package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OpenAbilityCallManager.kt */
/* loaded from: classes9.dex */
public final class sce extends Lambda implements Function0<String> {
    public static final sce INSTANCE = new sce();

    public sce() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkPhotoPageAndCallAIGCFunc] photoPage callback not registered, return code 300.";
    }
}
