package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CopyRender.kt */
/* loaded from: classes9.dex */
public final class jv4 extends Lambda implements Function0<String> {
    public static final jv4 INSTANCE = new jv4();

    public jv4() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "attempt to render when CopyRender has been released";
    }
}
