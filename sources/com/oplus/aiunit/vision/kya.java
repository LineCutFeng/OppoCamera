package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageTextureFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class kya extends Lambda implements Function0<String> {
    public static final kya INSTANCE = new kya();

    public kya() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getFrame] can't get frame.content, return null";
    }
}
