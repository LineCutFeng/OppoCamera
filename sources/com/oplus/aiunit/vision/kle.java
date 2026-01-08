package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OtherSystemStorage.kt */
/* loaded from: classes9.dex */
public final class kle extends Lambda implements Function0<String> {
    public static final kle INSTANCE = new kle();

    public kle() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getMediaCodecInfoByCodecMimeType] failed to getMediaCodecInfo. cause codecInfos is null/empty";
    }
}
