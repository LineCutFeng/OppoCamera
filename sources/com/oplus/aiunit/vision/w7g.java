package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class w7g extends Lambda implements Function0<String> {
    public static final w7g INSTANCE = new w7g();

    public w7g() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[handleHdrImageResult] skip , cause toggle state not enabled or cancel from edit";
    }
}
