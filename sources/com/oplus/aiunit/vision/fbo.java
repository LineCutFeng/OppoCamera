package com.oplus.aiunit.vision;

import com.oplus.cardwidget.util.Logger;
import com.oplus.cardwidget.util.StringCompressor;
import com.oplus.tbl.exoplayer2.audio.SilenceSkippingAudioProcessor;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class fbo implements aco {
    @Override // com.oplus.aiunit.vision.aco
    public final Pair<String, Integer> a(String str) {
        Intrinsics.checkNotNullParameter(str, "source");
        int length = str.length();
        if (length >= 2000) {
            if (((long) length) > SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US) {
                Logger.INSTANCE.e("DataPackCompressor", "not allow to post data of size over 20000 Bytes");
            }
            return new Pair<>(StringCompressor.INSTANCE.encompress(str), 1);
        }
        Logger.INSTANCE.d("DataPackCompressor", Intrinsics.stringPlus("no need to compress origin source size is ", Integer.valueOf(str.length())));
        return new Pair<>(str, 0);
    }
}
