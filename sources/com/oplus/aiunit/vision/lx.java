package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionHelper.kt */
/* loaded from: classes10.dex */
public final class lx extends Lambda implements Function0<String> {
    public static final lx INSTANCE = new lx();

    public lx() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "runOnNextTextureRenderEnd. Error, can't get current requestCode";
    }
}
