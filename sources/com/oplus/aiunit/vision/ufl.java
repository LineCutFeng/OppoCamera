package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: StudyRecognizeApi.kt */
/* loaded from: classes9.dex */
public final class ufl extends Lambda implements Function0<String> {
    public static final ufl INSTANCE = new ufl();

    public ufl() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "processImage bitmap is null or bitmap is recycled";
    }
}
