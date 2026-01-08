package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class s4 extends Lambda implements Function0<String> {
    public static final s4 INSTANCE = new s4();

    public s4() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "takeScreenShot: SurfaceView fetch Bitmap failed";
    }
}
