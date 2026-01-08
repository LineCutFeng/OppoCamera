package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GamutRenderer.kt */
/* loaded from: classes9.dex */
public final class su8 extends Lambda implements Function0<String> {
    public static final su8 INSTANCE = new su8();

    public su8() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "attempt to gamutRender when GamutRenderer has been released";
    }
}
