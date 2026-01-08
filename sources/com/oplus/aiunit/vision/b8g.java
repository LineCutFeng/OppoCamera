package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class b8g extends Lambda implements Function0<String> {
    public static final b8g INSTANCE = new b8g();

    public b8g() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[handleHdrImageResult] skip , cause metaData is null";
    }
}
