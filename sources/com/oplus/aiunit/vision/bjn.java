package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTransformChannel.kt */
/* loaded from: classes6.dex */
public final class bjn extends Lambda implements Function0<String> {
    public static final bjn INSTANCE = new bjn();

    public bjn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkStorageAvailable] external unmounted, no enough phone storage space for saving.";
    }
}
