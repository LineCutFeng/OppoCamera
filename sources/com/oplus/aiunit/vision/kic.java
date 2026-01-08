package com.oplus.aiunit.vision;

import android.media.MediaCodec;
import android.media.MediaFormat;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaCodecEncoder.kt */
/* loaded from: classes8.dex */
public final class kic extends MediaCodec.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ oic f6333a;

    public kic(oic oic) {
        this.f6333a = oic;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        Unit unit;
        Intrinsics.checkNotNullParameter(mediaCodec, "codec");
        Intrinsics.checkNotNullParameter(codecException, "e");
        oic oic = this.f6333a;
        pic pic = oic.d;
        if (pic != null) {
            pic.b(mediaCodec, codecException);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            oic.e = new Pair<>(mediaCodec, codecException);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        Intrinsics.checkNotNullParameter(mediaCodec, "codec");
        pic pic = this.f6333a.d;
        if (pic != null) {
            pic.a(mediaCodec);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        Intrinsics.checkNotNullParameter(mediaCodec, "codec");
        Intrinsics.checkNotNullParameter(bufferInfo, "info");
        pic pic = this.f6333a.d;
        if (pic != null) {
            pic.c(mediaCodec, i, bufferInfo);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        Intrinsics.checkNotNullParameter(mediaCodec, "codec");
        Intrinsics.checkNotNullParameter(mediaFormat, "format");
        pic pic = this.f6333a.d;
        if (pic != null) {
            pic.d(mediaCodec, mediaFormat);
        }
    }
}
