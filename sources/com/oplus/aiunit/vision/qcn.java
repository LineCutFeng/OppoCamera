package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEdgeEditorImp.kt */
/* loaded from: classes10.dex */
public final class qcn extends Lambda implements Function0<String> {
    public static final qcn INSTANCE = new qcn();

    public qcn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[scaleVideoContent] Failed to apply 2D transform: videoClip or transform2D is null";
    }
}
