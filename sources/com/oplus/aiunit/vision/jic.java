package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaCodecDetector.kt */
/* loaded from: classes9.dex */
public final class jic extends Lambda implements Function0<String> {
    public static final jic INSTANCE = new jic();

    public jic() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isEncoderProfileSupported] codecCapabilities query failed!!";
    }
}
