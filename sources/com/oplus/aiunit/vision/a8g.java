package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class a8g extends Lambda implements Function0<String> {
    public static final a8g INSTANCE = new a8g();

    public a8g() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[handleHdrImageResult] skip , cause grayImageBinder is null";
    }
}
