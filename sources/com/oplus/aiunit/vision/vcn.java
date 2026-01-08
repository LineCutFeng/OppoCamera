package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEdgeEditorImpl.kt */
/* loaded from: classes10.dex */
public final class vcn extends Lambda implements Function0<String> {
    public static final vcn INSTANCE = new vcn();

    public vcn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[scaleVideoContent] video's width or height is 0";
    }
}
