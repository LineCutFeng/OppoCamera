package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageTextureFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class jya extends Lambda implements Function0<String> {
    public static final jya INSTANCE = new jya();

    public jya() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getFrame] can't get frame from delegate, return null.";
    }
}
