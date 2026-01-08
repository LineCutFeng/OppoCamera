package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTypeUtils.kt */
/* loaded from: classes11.dex */
public final class akn extends Lambda implements Function0<String> {
    public static final akn INSTANCE = new akn();

    public akn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getVideoEditorType, videoCodecType is null";
    }
}
