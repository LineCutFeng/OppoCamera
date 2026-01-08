package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExportVideoOperation.kt */
/* loaded from: classes8.dex */
public final class ek7 extends Lambda implements Function0<String> {
    public static final ek7 INSTANCE = new ek7();

    public ek7() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "exportVideoFile, mime is null, use default:video/mp4";
    }
}
