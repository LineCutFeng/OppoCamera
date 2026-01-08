package com.oplus.aiunit.vision;

import android.media.MediaCodecInfo;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class k04 extends Lambda implements Function0<String> {
    final /* synthetic */ ot4 $contentSize;
    final /* synthetic */ int $dataSpace;
    final /* synthetic */ boolean $enableVideoHdr;
    final /* synthetic */ int $exportBitrate;
    final /* synthetic */ int $exportFrameRate;
    final /* synthetic */ boolean $isWideColorGamut;
    final /* synthetic */ String $mimeType;
    final /* synthetic */ MediaCodecInfo.CodecProfileLevel $profileLevel;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k04(String str, ot4 ot4, boolean z, boolean z2, int i, int i2, int i3, MediaCodecInfo.CodecProfileLevel codecProfileLevel) {
        super(0);
        this.$mimeType = str;
        this.$contentSize = ot4;
        this.$isWideColorGamut = z;
        this.$enableVideoHdr = z2;
        this.$exportFrameRate = i;
        this.$exportBitrate = i2;
        this.$dataSpace = i3;
        this.$profileLevel = codecProfileLevel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        String str = this.$mimeType;
        ot4 ot4 = this.$contentSize;
        boolean z = this.$isWideColorGamut;
        boolean z2 = this.$enableVideoHdr;
        int i = this.$exportFrameRate;
        int i2 = this.$exportBitrate;
        Pair pair = TuplesKt.to(f65.f4006a, Integer.valueOf(this.$dataSpace));
        Lazy lazy = n77.f7471a;
        String c = n77.c(this.$profileLevel);
        StringBuilder sb = new StringBuilder("[createVideoSpec] mimeType=");
        sb.append(str);
        sb.append(", contentSize=");
        sb.append(ot4);
        sb.append(", isWideColorGamut=");
        cm0.b(sb, z, ", enableVideoHdr=", z2, ", exportFrameRate=");
        u61.b(sb, i, ", exportBitrate=", i2, ", dataSpace=");
        sb.append(pair);
        sb.append(", encoderProfile=");
        sb.append(c);
        return sb.toString();
    }
}
