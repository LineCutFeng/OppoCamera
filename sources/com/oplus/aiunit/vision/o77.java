package com.oplus.aiunit.vision;

import android.media.MediaCodecInfo;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EncoderCapability.kt */
/* loaded from: classes8.dex */
public final class o77 extends Lambda implements Function0<String> {
    final /* synthetic */ MediaCodecInfo.CodecProfileLevel $main10ProfileLevel;
    final /* synthetic */ String $mimeType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o77(MediaCodecInfo.CodecProfileLevel codecProfileLevel, String str) {
        super(0);
        this.$main10ProfileLevel = codecProfileLevel;
        this.$mimeType = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Lazy lazy = n77.f7471a;
        return k03.b("[findHdrEncoderCapability] found ", n77.c(this.$main10ProfileLevel), " for ", this.$mimeType);
    }
}
