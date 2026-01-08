package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class mhf extends Lambda implements Function0<String> {
    public static final mhf INSTANCE = new mhf();

    public mhf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyScreenBrightenUniformity] skip, since window is null.";
    }
}
