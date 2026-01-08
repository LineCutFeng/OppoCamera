package com.oplus.aiunit.vision;

import com.oplus.stdmpp.pixelatesdk.PicPrivacyParser;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MosaicSensitiveDetector.kt */
/* loaded from: classes10.dex */
public final class b6d extends Lambda implements Function0<String> {
    final /* synthetic */ PicPrivacyParser.InitResult $initResult;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b6d(PicPrivacyParser.InitResult initResult) {
        super(0);
        this.$initResult = initResult;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onSensitiveDetectorInitialized] service=");
        PicPrivacyParser.InitResult initResult = this.$initResult;
        Integer num = null;
        sb.append(initResult != null ? Integer.valueOf(initResult.serviceVersion) : null);
        sb.append(", skill=");
        PicPrivacyParser.InitResult initResult2 = this.$initResult;
        if (initResult2 != null) {
            num = Integer.valueOf(initResult2.skillVersion);
        }
        sb.append(num);
        return sb.toString();
    }
}
