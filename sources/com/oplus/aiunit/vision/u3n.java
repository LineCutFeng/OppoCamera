package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: UhdrTransformRender.kt */
/* loaded from: classes9.dex */
public final class u3n extends Lambda implements Function0<String> {
    public static final u3n INSTANCE = new u3n();

    public u3n() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "attempt to processHdrLinearTransformation when UhdrTransformRender has been released";
    }
}
