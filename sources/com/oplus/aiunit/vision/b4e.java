package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVM.kt */
/* loaded from: classes10.dex */
public final class b4e extends Lambda implements Function0<String> {
    public static final b4e INSTANCE = new b4e();

    public b4e() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[applyEffectsToExportedImage], bitmap is recycled";
    }
}
