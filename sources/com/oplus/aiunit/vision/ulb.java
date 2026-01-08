package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LayoutSystem.kt */
/* loaded from: classes8.dex */
public final class ulb extends Lambda implements Function0<String> {
    public static final ulb INSTANCE = new ulb();

    public ulb() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onUpdateEntities] no RenderTarget found, cannot update layout coordinates without layout size";
    }
}
