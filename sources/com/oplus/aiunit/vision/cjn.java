package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTransformChannel.kt */
/* loaded from: classes6.dex */
public final class cjn extends Lambda implements Function0<String> {
    public static final cjn INSTANCE = new cjn();

    public cjn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkStorageAvailable] external mounted, no enough sd card storage space for saving.";
    }
}
