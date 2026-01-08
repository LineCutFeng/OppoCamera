package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PopoutFetcher.kt */
/* loaded from: classes8.dex */
public final class rhh extends Lambda implements Function0<String> {
    public static final rhh INSTANCE = new rhh();

    public rhh() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[convertAsAlgoInput] generate image uri failed, WRITE_URI_PERMISSION denied or create output file failed.";
    }
}
