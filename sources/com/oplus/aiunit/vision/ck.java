package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AVPlayerRequester.kt */
/* loaded from: classes9.dex */
public final class ck extends Lambda implements Function0<String> {
    public static final ck INSTANCE = new ck();

    public ck() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[request] the mediaItem used to create the player must be LocalVideo or OlivePhoto, return null";
    }
}
