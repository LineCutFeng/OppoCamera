package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBubbleWindowDecoration.kt */
/* loaded from: classes9.dex */
public final class taf extends Lambda implements Function0<String> {
    public static final taf INSTANCE = new taf();

    public taf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[ensureBubbleWindow] previewWindow already initiate, bubbleWindow inflate skip.";
    }
}
