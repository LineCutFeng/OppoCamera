package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureManager.kt */
/* loaded from: classes8.dex */
public final class gr7 extends Lambda implements Function0<String> {
    public static final gr7 INSTANCE = new gr7();

    public gr7() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[tryGetSharedBitmap] ignore, sharedBitmapBytes not found.";
    }
}
