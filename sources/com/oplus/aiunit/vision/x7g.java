package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class x7g extends Lambda implements Function0<String> {
    public static final x7g INSTANCE = new x7g();

    public x7g() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[handleHdrImageResult] skip , cause cancel from edit and editType is TRANSFORM";
    }
}
