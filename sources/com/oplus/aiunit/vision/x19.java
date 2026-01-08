package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifImageDecoder.kt */
/* loaded from: classes10.dex */
public final class x19 extends Lambda implements Function0<String> {
    public static final x19 INSTANCE = new x19();

    public x19() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "Failed to decode GIF bitmap with Glide";
    }
}
