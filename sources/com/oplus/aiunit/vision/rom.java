package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ch6;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TranscodingManager.kt */
/* loaded from: classes11.dex */
public final class rom extends Lambda implements Function0<String> {
    final /* synthetic */ ch6.b $fileInfo;
    final /* synthetic */ boolean $needConvertToSDR;
    final /* synthetic */ String $resolutionRatio;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rom(ch6.b bVar, boolean z, String str) {
        super(0);
        this.$fileInfo = bVar;
        this.$needConvertToSDR = z;
        this.$resolutionRatio = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[detectAndTranscoding] fileInfo.mFps:" + this.$fileInfo.b + ",needConvertToSDR:" + this.$needConvertToSDR + ", resolutionRatio:" + this.$resolutionRatio;
    }
}
