package com.oplus.tblplayer.ffmpeg;

import android.view.Surface;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.bic;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.util.Util;
import com.oplus.tblplayer.Constants;
import com.oplus.tblplayer.ffmpeg.FrameOutputBuffer;
import com.oplus.tblplayer.misc.DeviceModelDetection;
import com.oplus.tblplayer.utils.FormatUtil;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public class FfmpegVideoDecoder extends SimpleDecoder<FfmpegVideoInputBuffer, FrameOutputBuffer, FfmpegDecoderException> implements FrameOutputBuffer.Owner {
    private static final int AV_PKT_FLAG_CORRUPT = 2;
    private static final int AV_PKT_FLAG_DISCARD = 4;
    private static final int AV_PKT_FLAG_DISPOSABLE = 16;
    private static final int AV_PKT_FLAG_KEY = 1;
    private static final int AV_PKT_FLAG_TRUSTED = 8;
    private static final int DECODER_ERROR_EAGAIN = -3;
    private static final int DECODER_ERROR_EOF = -4;
    private static final int DECODER_ERROR_INVALID_DATA = -2;
    private static final int DECODER_ERROR_OTHER = -1;
    private static final int DECODER_SUCCESS = 0;
    private static final int ERROR_RENDERING = 6;
    public static final int OUTPUT_MODE_NONE = -1;
    public static final int OUTPUT_MODE_RGB = 1;
    public static final int OUTPUT_MODE_YUV = 0;
    private static final String TAG = "FfmpegVideoDecoder";
    private final String codecName;
    @Nullable
    private final byte[] codecParametersData;
    private boolean draining;
    private final byte[] extraData;
    private long nativeContext;
    private int outputMode;
    private int rotationDegrees;
    private int videoRenderMode;

    public FfmpegVideoDecoder(int i, int i2, int i3, Format format, int i4, int i5) {
        super(new FfmpegVideoInputBuffer[i], new FrameOutputBuffer[i2]);
        FfmpegUtil.i(TAG, "FfmpegVideoDecoder create.");
        if (!FfmpegLibrary.isAvailable()) {
            throw new FfmpegDecoderException("Failed to load decoder native libraries.");
        } else if (format == null) {
            throw new FfmpegDecoderException("Create ffmpeg decoder fail with format is null.");
        } else if (!FormatUtil.isUnSupportBrand(format)) {
            String codecName = FfmpegLibrary.getCodecName(format.sampleMimeType);
            this.codecName = codecName;
            if (codecName != null) {
                byte[] extraData = getExtraData(format);
                this.extraData = extraData;
                byte[] codecParametersData = getCodecParametersData(format);
                this.codecParametersData = codecParametersData;
                this.rotationDegrees = format.rotationDegrees;
                if (DeviceModelDetection.deviceNeedsRotationConvertErrorWorkaround()) {
                    this.rotationDegrees = 0;
                }
                this.outputMode = i4;
                this.videoRenderMode = i5;
                try {
                    long ffmpegInitialize = ffmpegInitialize(codecName, extraData, codecParametersData, this.rotationDegrees, 0, i5);
                    this.nativeContext = ffmpegInitialize;
                    if (ffmpegInitialize != 0) {
                        try {
                            setInitialInputBufferSize(i3);
                        } catch (OutOfMemoryError e) {
                            FfmpegUtil.e(TAG, "setInitialInputBufferSize outOfMemory", e);
                            throw new FfmpegDecoderException(r7);
                        }
                    } else {
                        throw new FfmpegDecoderException(Constants.DECODER_INIT_FAILED);
                    }
                } finally {
                    FfmpegDecoderException ffmpegDecoderException = new FfmpegDecoderException(e.getMessage());
                }
            } else {
                throw new FfmpegDecoderException("NULL codec name for mime type: " + format.sampleMimeType);
            }
        } else {
            throw new FfmpegDecoderException(Constants.UNSUPPORTED_AVC1_BRAND_LABEL);
        }
    }

    private native long ffmpegInitialize(String str, @Nullable byte[] bArr, byte[] bArr2, int i, int i2, int i3);

    private native int ffmpegReceiveFrame(long j, int i, FrameOutputBuffer frameOutputBuffer, boolean z);

    private native void ffmpegRelease(long j);

    private native int ffmpegReleaseFrame(long j, FrameOutputBuffer frameOutputBuffer);

    private native int ffmpegRenderFrame(long j, Surface surface, FrameOutputBuffer frameOutputBuffer, int i, int i2, int i3);

    private native int ffmpegRenderFrameEGL(long j, Surface surface, FrameOutputBuffer frameOutputBuffer, int i, int i2, int i3);

    private native long ffmpegReset(long j);

    private native int ffmpegSendPacket(long j, ByteBuffer byteBuffer, int i, long j2, int i2);

    private native void ffmpegUpdateSurface(long j, Surface surface);

    public static byte[] getCodecParametersData(Format format) {
        return FfmpegUtil.getFfmpegCodecParametersData(format);
    }

    private static byte[] getExtraData(Format format) {
        return FfmpegUtil.getFfmpegExtraData(format);
    }

    @Override // com.oplus.tbl.exoplayer2.decoder.Decoder
    public String getName() {
        return "Ffmpeg." + FfmpegLibrary.getVersion() + "." + this.codecName;
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoder
    public boolean isDraining() {
        return this.draining;
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoder, com.oplus.tbl.exoplayer2.decoder.Decoder
    public void release() {
        super.release();
        ffmpegRelease(this.nativeContext);
        this.nativeContext = 0;
    }

    public void renderToSurface(FrameOutputBuffer frameOutputBuffer, Surface surface) {
        int i;
        if (this.videoRenderMode == 1) {
            i = ffmpegRenderFrameEGL(this.nativeContext, surface, frameOutputBuffer, frameOutputBuffer.width, frameOutputBuffer.height, frameOutputBuffer.rgbLineSize);
        } else {
            i = ffmpegRenderFrame(this.nativeContext, surface, frameOutputBuffer, frameOutputBuffer.width, frameOutputBuffer.height, frameOutputBuffer.rgbLineSize);
        }
        if (i != 0) {
            FfmpegUtil.e(TAG, "renderToSurface error videoRenderMode: " + this.videoRenderMode + " ret: " + i);
            throw new FfmpegDecoderException(bic.a("Buffer render error: ", i));
        }
    }

    public void setOutputMode(int i) {
        this.outputMode = i;
    }

    public void updateRenderSurface(Surface surface) {
        ffmpegUpdateSurface(this.nativeContext, surface);
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoder
    public FfmpegVideoInputBuffer createInputBuffer() {
        return new FfmpegVideoInputBuffer();
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoder
    public FrameOutputBuffer createOutputBuffer() {
        return new FrameOutputBuffer(this);
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoder
    public FfmpegDecoderException createUnexpectedDecodeException(Throwable th) {
        return new FfmpegDecoderException("video decode failed", th);
    }

    public FfmpegDecoderException decode(FfmpegVideoInputBuffer ffmpegVideoInputBuffer, FrameOutputBuffer frameOutputBuffer, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ByteBuffer byteBuffer;
        if (z) {
            FfmpegUtil.d(TAG, "Decode context reset.");
            long ffmpegReset = ffmpegReset(this.nativeContext);
            this.nativeContext = ffmpegReset;
            if (ffmpegReset == 0) {
                return new FfmpegDecoderException("Error resetting (see logcat).");
            }
            this.draining = false;
        }
        if (this.draining || ffmpegVideoInputBuffer == null) {
            i2 = -1;
            i3 = -2;
            i = -3;
        } else {
            if (!ffmpegVideoInputBuffer.isEndOfStream()) {
                ByteBuffer byteBuffer2 = (ByteBuffer) Util.castNonNull(ffmpegVideoInputBuffer.data);
                int limit = byteBuffer2.limit();
                i4 = (ffmpegVideoInputBuffer.isDecodeOnly() ? 4 : 0) | 0;
                byteBuffer = byteBuffer2;
                i5 = limit;
            } else {
                ffmpegVideoInputBuffer.timeUs = 0;
                this.draining = true;
                FfmpegUtil.i(TAG, "The decoder entering the draining mode.");
                i5 = 0;
                i4 = 0;
                byteBuffer = null;
            }
            i3 = -2;
            i = -3;
            i2 = -1;
            int ffmpegSendPacket = ffmpegSendPacket(this.nativeContext, byteBuffer, i5, ffmpegVideoInputBuffer.timeUs, i4);
            if (ffmpegSendPacket == -3) {
                FfmpegUtil.d(TAG, "DECODER_ERROR_EAGAIN: timeUs = " + ffmpegVideoInputBuffer.timeUs);
            } else if (ffmpegSendPacket == -2) {
                ffmpegVideoInputBuffer.setFlags(Integer.MIN_VALUE);
                return null;
            } else if (ffmpegSendPacket == -1) {
                return new FfmpegDecoderException("ffmpegDecode error: (see logcat)");
            }
        }
        int ffmpegReceiveFrame = ffmpegReceiveFrame(this.nativeContext, this.outputMode, frameOutputBuffer, false);
        if (ffmpegReceiveFrame != -4) {
            if (ffmpegReceiveFrame == i) {
                frameOutputBuffer.addFlag(Integer.MIN_VALUE);
            } else if (ffmpegReceiveFrame == i3) {
                FfmpegUtil.e(TAG, "Invalid data found when processing input in draining mode.");
            } else if (ffmpegReceiveFrame == i2) {
                return new FfmpegDecoderException("ffmpegDecode error: (see logcat)");
            }
            return null;
        }
        frameOutputBuffer.addFlag(4);
        this.draining = false;
        return null;
    }

    @Override // com.oplus.tblplayer.ffmpeg.FrameOutputBuffer.Owner
    public void releaseOutputBuffer(FrameOutputBuffer frameOutputBuffer) {
        if (frameOutputBuffer.mode == 1 && !frameOutputBuffer.isDecodeOnly()) {
            ffmpegReleaseFrame(this.nativeContext, frameOutputBuffer);
        }
        super.releaseOutputBuffer((FfmpegVideoDecoder) frameOutputBuffer);
    }
}
