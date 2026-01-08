package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEdgeEditorImp.kt */
/* loaded from: classes10.dex */
public final class ocn extends Lambda implements Function0<String> {
    public static final ocn INSTANCE = new ocn();

    public ocn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "video's width or height is 0";
    }
}
