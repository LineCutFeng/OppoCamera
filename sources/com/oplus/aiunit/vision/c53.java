package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionTrackHelper.kt */
/* loaded from: classes9.dex */
public final class c53 extends Lambda implements Function0<String> {
    final /* synthetic */ String $errorCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c53(String str) {
        super(0);
        this.$errorCode = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "trackCaptionDownloadError. errorCode: " + this.$errorCode;
    }
}
