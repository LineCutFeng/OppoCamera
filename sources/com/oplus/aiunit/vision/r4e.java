package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVM.kt */
/* loaded from: classes10.dex */
public final class r4e extends Lambda implements Function0<String> {
    public static final r4e INSTANCE = new r4e();

    public r4e() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getInputBitmap: is invalid frame watermark.";
    }
}
