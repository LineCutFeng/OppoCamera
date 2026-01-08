package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AssetsPrebuildViewModel.kt */
/* loaded from: classes8.dex */
public final class z81 extends Lambda implements Function0<String> {
    public static final z81 INSTANCE = new z81();

    public z81() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[transcodeVideo]: it's not a live photo or not in live mode, no need to transcode.";
    }
}
