package com.oplus.tbl.exoplayer2.video;

import android.view.Surface;
import androidx.annotation.Nullable;
import com.oplus.tbl.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.oplus.tbl.exoplayer2.mediacodec.MediaCodecInfo;

/* loaded from: classes5.dex */
public class MediaCodecVideoDecoderException extends MediaCodecDecoderException {
    public final boolean isSurfaceValid;
    public final int surfaceIdentityHashCode;

    public MediaCodecVideoDecoderException(Throwable th, @Nullable MediaCodecInfo mediaCodecInfo, @Nullable Surface surface) {
        super(th, mediaCodecInfo);
        boolean z;
        this.surfaceIdentityHashCode = System.identityHashCode(surface);
        if (surface == null || surface.isValid()) {
            z = true;
        } else {
            z = false;
        }
        this.isSurfaceValid = z;
    }
}
