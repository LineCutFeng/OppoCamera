package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class p4 extends Lambda implements Function0<String> {
    public static final p4 INSTANCE = new p4();

    public p4() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[addFaceFrameView] faceFrameView must not be added repeatedly.";
    }
}
