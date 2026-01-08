package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorGroupPhotoUIController.kt */
/* loaded from: classes10.dex */
public final class wj6 extends Lambda implements Function0<String> {
    public static final wj6 INSTANCE = new wj6();

    public wj6() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[initAutoResolutionOptimizationTask] groupPhotoState is null! optimizeTask will not be launched.";
    }
}
