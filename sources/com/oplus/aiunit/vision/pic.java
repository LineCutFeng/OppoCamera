package com.oplus.aiunit.vision;

import android.media.MediaCodec;
import android.media.MediaFormat;

/* compiled from: MediaCodecEncoder.kt */
/* loaded from: classes8.dex */
public interface pic {
    void a(MediaCodec mediaCodec);

    void b(MediaCodec mediaCodec, MediaCodec.CodecException codecException);

    void c(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo);

    void d(MediaCodec mediaCodec, MediaFormat mediaFormat);
}
