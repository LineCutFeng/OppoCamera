package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoWatermarkEditorImpl.kt */
/* loaded from: classes10.dex */
public final class qkn extends Lambda implements Function0<String> {
    public static final qkn INSTANCE = new qkn();

    public qkn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[addWatermark] hollowWatermarkFilePath is null，can not add，return";
    }
}
