package com.cdv.io;

import android.content.Context;
import android.media.Image;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import com.cdv.utils.NvAndroidEncryptStringUtil;
import com.cdv.utils.NvAndroidInterruptionChecker;
import com.cdv.utils.NvAndroidUtils;
import com.google.common.base.Ascii;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.jnd;
import com.oplus.aiunit.vision.s13;
import com.oplus.aiunit.vision.tmb;
import com.oplus.aiunit.vision.v61;
import com.oplus.aiunit.vision.zr2;
import com.oplus.tbl.exoplayer2.audio.DefaultAudioSink;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public class NvAndroidVideoFileReaderSW {
    private static final int ERROR_EOF = 1;
    private static final int ERROR_FAIL = 2;
    private static final int ERROR_INTERRUPTED_DECODING = 3;
    private static final int ERROR_MEDIA_EXTRACTOR_PRELOAD_FAILED = 4;
    private static final int ERROR_OK = 0;
    private static final int OPEN_FILE_FLAGS_DECODE_10BIT_FRMAE = 1;
    private static final int OPEN_FILE_FLAGS_DECODE_SDR_FRMAE_WITH_DOLBY = 2;
    private static final int READER_FLAGS_ENABLE_DETECTED_TIME_OUT = 2;
    private static final int READER_FLAGS_ENABLE_SKIP_MODE = 1;
    private static final int SKIP_MODE_ALL_NONREFERENCE = 1;
    private static final int SKIP_MODE_ALL_NON_KEYFRAME = 3;
    private static final int SKIP_MODE_BELOW_TIMESTAMP = 2;
    private static final int SKIP_MODE_NONE = 0;
    private static final int SKIP_MODE_SKIP_AT_KEYFRAME = 5;
    private static final int SKIP_MODE_SKIP_TO_NEXT_KEYFRAME = 4;
    private static final String TAG = "NvAndroidVideoFileReaderSW";
    private static final boolean m_verbose = true;
    private MediaCodec.BufferInfo m_bufferInfo;
    private Handler m_cleanupHandler;
    private Context m_context;
    private Handler m_handler;
    private NvAndroidInterruptionChecker m_interruptionChecker;
    private ArrayList<CueVideoFrameInfo> m_listPlaybackCueFrame;
    private long m_owner;
    private String m_videoFilePath;
    private MediaExtractor m_extractor = null;
    private int m_videoTrackIndex = -1;
    private MediaFormat m_format = null;
    private long m_duration = 0;
    private long m_actualDuration = 0;
    private boolean m_extractorInOriginalState = true;
    private MediaCodec m_decoder = null;
    private ImageReader m_imageReader = null;
    private boolean m_decoderUseSurface = false;
    private Object m_frameSyncObject = new Object();
    private boolean m_imageReady = false;
    private boolean m_decoderSetupFailed = false;
    private boolean m_decoderException = false;
    private boolean m_decoderStarted = false;
    ByteBuffer[] m_decoderInputBuffers = null;
    ByteBuffer[] m_decoderOutputBuffers = null;
    private long m_timestampOfLastDecodedFrame = Long.MIN_VALUE;
    private long m_timestampOfLastCopiedFrame = Long.MIN_VALUE;
    private boolean m_inputBufferQueued = false;
    private int m_pendingInputFrameCount = 0;
    private boolean m_sawInputEOS = false;
    private boolean m_sawOutputEOS = false;
    private long m_preloadedTimestamp = Long.MIN_VALUE;
    private long m_lastSeekTimestamp = Long.MIN_VALUE;
    private long m_lastSeekActualTimestamp = Long.MIN_VALUE;
    private long m_contiuousDecodingThreshold = 1000000;
    private long m_timestampOfLastInputFrame = Long.MIN_VALUE;
    private long m_lastKeyframeTimestampDecoded = Long.MIN_VALUE;
    private int m_skipModeWhenDecode = 0;
    private int m_videoDecodeRetryMaxCount = 100;
    private long m_offsetTimestampWhenStart = 0;
    private int m_openFlags = 0;

    /* loaded from: classes5.dex */
    public static class CueVideoFrameInfo {
        public long cueVideoFrameTimeStamp;
        public boolean isKeyframe;
    }

    public NvAndroidVideoFileReaderSW(long j, Handler handler, Handler handler2) {
        this.m_bufferInfo = null;
        this.m_owner = j;
        this.m_handler = handler;
        this.m_cleanupHandler = handler2;
        this.m_bufferInfo = new MediaCodec.BufferInfo();
    }

    private Image AwaitNewImage() {
        synchronized (this.m_frameSyncObject) {
            do {
                if (!this.m_imageReady) {
                    try {
                        this.m_frameSyncObject.wait(3000);
                    } catch (InterruptedException e) {
                        Log.e(TAG, "" + e.getMessage());
                        e.printStackTrace();
                        return null;
                    }
                } else {
                    this.m_imageReady = false;
                    try {
                        return this.m_imageReader.acquireLatestImage();
                    } catch (Exception e2) {
                        jnd.a(e2, new StringBuilder(""), TAG);
                        return null;
                    }
                }
            } while (this.m_imageReady);
            Log.e(TAG, "ImageReader wait timed out!");
            return null;
        }
    }

    private void CleanupDecoder(boolean z) {
        if (this.m_decoder != null && this.m_decoderStarted) {
            try {
                if (this.m_sawInputEOS && !this.m_sawOutputEOS) {
                    DrainOutputBuffers();
                }
            } catch (Exception e) {
                jnd.a(e, new StringBuilder(""), TAG);
            }
        }
        if (!z) {
            CleanupDecoderCore(false);
        } else {
            this.m_cleanupHandler.post(new Runnable() { // from class: com.cdv.io.NvAndroidVideoFileReaderSW.2
                @Override // java.lang.Runnable
                public void run() {
                    NvAndroidVideoFileReaderSW.this.CleanupDecoderCore(true);
                }
            });
        }
        clearCueVideoFrameForPlayback();
        this.m_timestampOfLastDecodedFrame = Long.MIN_VALUE;
        this.m_timestampOfLastCopiedFrame = Long.MIN_VALUE;
        this.m_pendingInputFrameCount = 0;
        this.m_sawInputEOS = false;
        this.m_sawOutputEOS = false;
        this.m_lastKeyframeTimestampDecoded = Long.MIN_VALUE;
        this.m_timestampOfLastInputFrame = Long.MIN_VALUE;
    }

    /* access modifiers changed from: private */
    public void CleanupDecoderCore(boolean z) {
        MediaCodec mediaCodec = this.m_decoder;
        if (mediaCodec != null) {
            if (this.m_decoderStarted) {
                try {
                    if (this.m_inputBufferQueued) {
                        try {
                            mediaCodec.flush();
                        } catch (Exception unused) {
                        }
                        this.m_inputBufferQueued = false;
                    }
                    this.m_decoder.stop();
                } catch (Exception e) {
                    jnd.a(e, new StringBuilder(""), TAG);
                }
                this.m_decoderStarted = false;
                this.m_decoderInputBuffers = null;
            }
            this.m_decoder.release();
            this.m_decoder = null;
        }
        ImageReader imageReader = this.m_imageReader;
        if (imageReader != null) {
            imageReader.close();
            this.m_imageReader = null;
        }
        this.m_decoderUseSurface = false;
    }

    private int DecodeToFrame(long j, long j2, boolean z, long j3, int i) {
        try {
            return DoDecodeToFrame(j, j2, z, j3, i);
        } catch (Exception e) {
            jnd.a(e, new StringBuilder(""), TAG);
            this.CleanupDecoder(false);
            return 2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x02ff, code lost:
        if (r11 == 5) goto L_0x0303;
     */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x0472 A[LOOP:0: B:7:0x0022->B:182:0x0472, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:197:0x0465 A[SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int DoDecodeToFrame(long r31, long r33, boolean r35, long r36, int r38) {
        /*
        // Method dump skipped, instructions count: 1176
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.io.NvAndroidVideoFileReaderSW.DoDecodeToFrame(long, long, boolean, long, int):int");
    }

    private void DrainOutputBuffers() {
        String str;
        if (this.m_sawInputEOS && !this.m_sawOutputEOS) {
            int i = 0;
            while (!this.m_sawOutputEOS) {
                int dequeueOutputBuffer = this.m_decoder.dequeueOutputBuffer(this.m_bufferInfo, 5000);
                i++;
                if (!(dequeueOutputBuffer == -1 || dequeueOutputBuffer == -3 || dequeueOutputBuffer == -2)) {
                    if (dequeueOutputBuffer < 0) {
                        str = "DrainDecoderBuffers(): Unexpected result from decoder.dequeueOutputBuffer: " + dequeueOutputBuffer;
                        Log.e(TAG, str);
                        return;
                    }
                    if ((this.m_bufferInfo.flags & 4) != 0) {
                        this.m_sawOutputEOS = true;
                    }
                    this.m_decoder.releaseOutputBuffer(dequeueOutputBuffer, false);
                    i = 0;
                }
                if (i > 100) {
                    str = "DrainDecoderBuffers(): We have tried too many times and can't decode a frame!";
                    Log.e(TAG, str);
                    return;
                }
            }
        }
    }

    private int FlushDecoder() {
        String str;
        try {
            if (!this.m_sawInputEOS && !this.m_sawOutputEOS) {
                if (this.m_inputBufferQueued) {
                    try {
                        this.m_decoder.flush();
                    } catch (Exception unused) {
                    }
                    this.m_inputBufferQueued = false;
                    this.m_pendingInputFrameCount = 0;
                    str = "Video decoder has been flushed.";
                    Log.d(TAG, str);
                }
                return 0;
            }
            CleanupDecoder(false);
            if (!SetupDecoder(this.m_format.getString(IMediaFormat.KEY_MIME), this.m_openFlags)) {
                return 2;
            }
            str = "Decoder has been recreated.";
            Log.d(TAG, str);
            return 0;
        } catch (Exception e) {
            jnd.a(e, new StringBuilder(""), TAG);
            return 2;
        }
    }

    private void InvalidLastSeekTimestamp() {
        this.m_lastSeekTimestamp = Long.MIN_VALUE;
        this.m_lastSeekActualTimestamp = Long.MIN_VALUE;
    }

    private boolean IsValid() {
        if (this.m_decoder != null) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x010c  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x011c  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0130  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void ParseMediaFormat(android.media.MediaFormat r18) {
        /*
        // Method dump skipped, instructions count: 326
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.io.NvAndroidVideoFileReaderSW.ParseMediaFormat(android.media.MediaFormat):void");
    }

    private int SeekExtractor(long j) {
        this.m_extractor.seekTo(j, 0);
        v61.c(new StringBuilder("Seek to "), j, TAG);
        if (this.m_extractor.getSampleTime() < 0 && j < this.m_duration - 100000) {
            Log.w(TAG, "Try to recreate MediaExtractor!");
            if (!recreateMediaExtractor()) {
                Log.e(TAG, "Failed to recreate MediaExtractor!");
                CloseFile();
                return 2;
            }
            this.m_extractor.seekTo(j, 0);
            v61.c(new StringBuilder("Seek(again) to "), j, TAG);
        }
        return 0;
    }

    private int SeekInternal(long j, long j2, boolean z, int i) {
        boolean z2;
        int i2;
        long j3;
        int i3;
        long j4 = this.m_timestampOfLastDecodedFrame;
        long j5 = Long.MIN_VALUE;
        if ((j4 == Long.MIN_VALUE || j <= j4 || j >= this.m_contiuousDecodingThreshold + j4) && (!this.m_extractorInOriginalState || j >= this.m_contiuousDecodingThreshold)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z || j4 == Long.MIN_VALUE || j <= j4 || j <= (this.m_contiuousDecodingThreshold * 4) + j4) {
            i2 = i;
            j3 = j;
        } else {
            long j6 = this.m_lastKeyframeTimestampDecoded;
            if (j6 != Long.MIN_VALUE) {
                StringBuilder a2 = gq.a("Drop frame expected:", j, " lastde:");
                a2.append(this.m_lastKeyframeTimestampDecoded);
                a2.append(" threshold:");
                a2.append(((double) this.m_contiuousDecodingThreshold) * 1.5d);
                Log.d(TAG, a2.toString());
                if (((double) (j - j6)) > ((double) this.m_contiuousDecodingThreshold) * 1.5d) {
                    this.m_lastKeyframeTimestampDecoded = Long.MIN_VALUE;
                    i3 = 4;
                    j5 = j;
                } else {
                    i3 = i;
                }
                z2 = true;
                i2 = i3;
                j3 = j5;
            } else {
                j3 = Long.MIN_VALUE;
                z2 = true;
                i2 = i;
            }
        }
        if (i2 == 5) {
            z2 = false;
        }
        if (!z2) {
            try {
                this.m_extractor.seekTo(j3, 0);
                Log.d(TAG, "Seek to " + j3);
                int FlushDecoder = FlushDecoder();
                if (FlushDecoder != 0) {
                    return FlushDecoder;
                }
            } catch (Exception e) {
                jnd.a(e, new StringBuilder(""), TAG);
                return 2;
            }
        }
        return DecodeToFrame(j3, j2, z, j, i2);
    }

    private boolean SeekToLastSendingVideoFame(long j, long j2) {
        long sampleTime;
        if (j == Long.MIN_VALUE) {
            j = j2;
        }
        try {
            this.m_extractor.seekTo(j, 0);
            Log.d(TAG, "Accurate seek to " + j);
            if (this.m_extractor.getSampleTime() < 0 && j < this.m_duration - 100000) {
                Log.w(TAG, "Try to recreate MediaExtractor!");
                if (!recreateMediaExtractor()) {
                    Log.e(TAG, "Failed to recreate MediaExtractor!");
                    CloseFile();
                    return false;
                }
                this.m_extractor.seekTo(j, 0);
                Log.d(TAG, "Accurate seek(again) to " + j);
            }
            if (this.m_extractor.getSampleTime() < j2) {
                do {
                    sampleTime = this.m_extractor.getSampleTime();
                    v61.c(gq.a("Accurate TimeStamp: ", sampleTime, " expected:"), j2, TAG);
                    if (!this.m_extractor.advance()) {
                        return false;
                    }
                } while (Math.abs(sampleTime - j2) >= 2000);
                return true;
            } else if (FlushDecoder() != 0) {
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            jnd.a(e, new StringBuilder(""), TAG);
            return false;
        }
    }

    private boolean SetupDecoder(String str, int i) {
        if (!preferDecodeToImageReader(str) || !setupDecoderWithImageReader(str)) {
            return setupDecoderWithBuffers(str, i);
        }
        return true;
    }

    private boolean canSkipFrameForCuePlayback(long j, boolean z) {
        CueVideoFrameInfo cueVideoFrameInfo;
        ArrayList<CueVideoFrameInfo> arrayList = this.m_listPlaybackCueFrame;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (!this.m_listPlaybackCueFrame.isEmpty()) {
                cueVideoFrameInfo = this.m_listPlaybackCueFrame.get(0);
            } else {
                cueVideoFrameInfo = null;
            }
            if (cueVideoFrameInfo != null) {
                long j2 = cueVideoFrameInfo.cueVideoFrameTimeStamp;
                if (j2 > j && cueVideoFrameInfo.isKeyframe) {
                    if (!z || DefaultAudioSink.MIN_AUDIO_UNDERRUN_OFFSET_US + j < j2) {
                        return true;
                    }
                    cueVideoFrameInfo.cueVideoFrameTimeStamp = j;
                    this.m_listPlaybackCueFrame.set(0, cueVideoFrameInfo);
                    return false;
                }
            }
            if (this.m_listPlaybackCueFrame.size() > 1 && !z) {
                CueVideoFrameInfo cueVideoFrameInfo2 = this.m_listPlaybackCueFrame.get(0);
                CueVideoFrameInfo cueVideoFrameInfo3 = this.m_listPlaybackCueFrame.get(1);
                if (j > cueVideoFrameInfo2.cueVideoFrameTimeStamp && cueVideoFrameInfo2.isKeyframe && j < cueVideoFrameInfo3.cueVideoFrameTimeStamp && cueVideoFrameInfo3.isKeyframe) {
                    this.m_listPlaybackCueFrame.remove(0);
                    return true;
                }
            }
            while (!this.m_listPlaybackCueFrame.isEmpty() && this.m_listPlaybackCueFrame.get(0).cueVideoFrameTimeStamp < j) {
                this.m_listPlaybackCueFrame.remove(0);
            }
            return false;
        }
        return false;
    }

    private boolean is10bitYUVFormat(int i) {
        if (i == 2141391882) {
            return true;
        }
        return false;
    }

    private boolean isInterruptedDecoding() {
        NvAndroidInterruptionChecker nvAndroidInterruptionChecker = this.m_interruptionChecker;
        if (nvAndroidInterruptionChecker == null) {
            return false;
        }
        return nvAndroidInterruptionChecker.isInterrupted();
    }

    private boolean isNonReferenceFrame(ByteBuffer byteBuffer) {
        if (byteBuffer == null || byteBuffer.limit() < 5) {
            return false;
        }
        byte[] bArr = new byte[5];
        int position = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(position);
        byte b = bArr[4];
        int i = b & Ascii.US;
        if (bArr[0] == 0 && bArr[1] == 0 && bArr[2] == 0 && bArr[3] == 1 && i == 1 && ((b >> 5) & 3) == 0) {
            return true;
        }
        return false;
    }

    private native void nativeCopyVideoFrame(long j, ByteBuffer byteBuffer, int i, int i2, long j2);

    private native void nativeCopyVideoFrameFromYUV420ImagePlanes(long j, int i, int i2, int i3, int i4, ByteBuffer byteBuffer, int i5, int i6, ByteBuffer byteBuffer2, int i7, int i8, ByteBuffer byteBuffer3, int i9, int i10, long j2);

    private native void nativeSetFormatInfo(long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, ByteBuffer byteBuffer);

    private native void nativeSetHDRPlusInfo(ByteBuffer byteBuffer);

    private boolean preferDecodeToImageReader(String str) {
        if (!NvAndroidEncryptStringUtil.equals(Build.MANUFACTURER.toUpperCase(), NvAndroidEncryptStringUtil.OP_ENCODE) || !Build.MODEL.equals("R15")) {
            return false;
        }
        return str.equals("video/mpeg2");
    }

    private int preloadInternal(long j) {
        if (!IsValid()) {
            return 2;
        }
        long max = Math.max(Math.min(j, this.m_duration - 1), 0L);
        int SeekInternal = SeekInternal(max, 0, false, 2);
        if (SeekInternal == 0) {
            if (this.m_timestampOfLastCopiedFrame == Long.MIN_VALUE) {
                return SeekInternal;
            }
            this.m_preloadedTimestamp = max;
            return SeekInternal;
        } else if (SeekInternal != 1 || this.m_timestampOfLastCopiedFrame != Long.MIN_VALUE) {
            return SeekInternal;
        } else {
            long j2 = this.m_timestampOfLastDecodedFrame;
            if (j2 == Long.MIN_VALUE || j2 >= this.m_duration - 100000) {
                return SeekInternal;
            }
            return 4;
        }
    }

    private boolean recreateMediaExtractor() {
        try {
            this.m_extractor.release();
            MediaExtractor createMediaExtractorFromMediaFilePath = NvAndroidUtils.createMediaExtractorFromMediaFilePath(this.m_context, this.m_videoFilePath);
            this.m_extractor = createMediaExtractorFromMediaFilePath;
            if (createMediaExtractorFromMediaFilePath != null) {
                clearCueVideoFrameForPlayback();
                this.m_extractor.selectTrack(this.m_videoTrackIndex);
                this.m_extractorInOriginalState = true;
                return true;
            }
            throw new Exception("Failed to re-create media extractor!");
        } catch (Exception e) {
            jnd.a(e, new StringBuilder(""), TAG);
            this.m_extractor = null;
            this.m_videoTrackIndex = -1;
            this.m_format = null;
            this.m_duration = 0;
            this.m_actualDuration = 0;
            this.m_extractorInOriginalState = true;
            CloseFile();
            return false;
        }
    }

    private boolean setupDecoderPixelFormatFor10Bit(String str) {
        if (!NvAndroidEncryptStringUtil.equals(Build.MANUFACTURER.toUpperCase(), NvAndroidEncryptStringUtil.OP_ENCODE)) {
            return true;
        }
        boolean z = false;
        try {
            MediaCodec createDecoderByType = MediaCodec.createDecoderByType(str);
            if (createDecoderByType == null) {
                return false;
            }
            int[] iArr = createDecoderByType.getCodecInfo().getCapabilitiesForType(str).colorFormats;
            int length = iArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                int i2 = iArr[i];
                zr2.c("setupDecoderPixelFormatFor10Bit() pixel format:=", i2, TAG);
                if (i2 == 2135033992) {
                    z = true;
                    break;
                }
                i++;
            }
            createDecoderByType.release();
            if (!z) {
                Log.w(TAG, "We can't decode to 10bit video if COLOR_FormatYUV420Flexible is not supported!");
                return true;
            }
            this.m_format.setInteger(IMediaFormat.KEY_COLOR_FORMAT, 2135033992);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean setupDecoderWithBuffers(String str, int i) {
        if ((i & 1) > 0) {
            try {
                if (!setupDecoderPixelFormatFor10Bit(str)) {
                    return false;
                }
            } catch (Exception e) {
                jnd.a(e, new StringBuilder(""), TAG);
                CleanupDecoder(false);
                return false;
            }
        }
        MediaCodec createDecoderByType = MediaCodec.createDecoderByType(str);
        this.m_decoder = createDecoderByType;
        createDecoderByType.configure(this.m_format, (Surface) null, (MediaCrypto) null, 0);
        this.m_decoder.start();
        this.m_decoderStarted = true;
        this.m_decoderInputBuffers = this.m_decoder.getInputBuffers();
        this.m_decoderOutputBuffers = this.m_decoder.getOutputBuffers();
        Log.d(TAG, "Video deocder [" + this.m_decoder.getName() + "] has been created.");
        StringBuilder sb = new StringBuilder("Input buffer count is ");
        sb.append(this.m_decoderInputBuffers.length);
        Log.d(TAG, sb.toString());
        Log.d(TAG, "Output buffer count is " + this.m_decoderOutputBuffers.length);
        return true;
    }

    private boolean setupDecoderWithImageReader(String str) {
        boolean z;
        try {
            MediaCodec createDecoderByType = MediaCodec.createDecoderByType(str);
            this.m_decoder = createDecoderByType;
            int[] iArr = createDecoderByType.getCodecInfo().getCapabilitiesForType(str).colorFormats;
            int length = iArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                } else if (iArr[i] == 2135033992) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                Log.w(TAG, "We can't decode to ImageReader if COLOR_FormatYUV420Flexible is not supported!");
                this.m_decoder.release();
                this.m_decoder = null;
                return false;
            }
            this.m_format.setInteger(IMediaFormat.KEY_COLOR_FORMAT, 2135033992);
            ImageReader newInstance = ImageReader.newInstance(this.m_format.getInteger("width"), this.m_format.getInteger("height"), 35, 1);
            this.m_imageReader = newInstance;
            newInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.cdv.io.NvAndroidVideoFileReaderSW.1
                @Override // android.media.ImageReader.OnImageAvailableListener
                public void onImageAvailable(ImageReader imageReader) {
                    synchronized (NvAndroidVideoFileReaderSW.this.m_frameSyncObject) {
                        NvAndroidVideoFileReaderSW.this.m_imageReady = true;
                        NvAndroidVideoFileReaderSW.this.m_frameSyncObject.notifyAll();
                    }
                }
            }, this.m_handler);
            this.m_decoder.configure(this.m_format, this.m_imageReader.getSurface(), (MediaCrypto) null, 0);
            this.m_decoder.start();
            this.m_decoderStarted = true;
            this.m_decoderUseSurface = true;
            this.m_decoderInputBuffers = this.m_decoder.getInputBuffers();
            return true;
        } catch (Exception e) {
            jnd.a(e, new StringBuilder(""), TAG);
            CleanupDecoder(false);
            return false;
        }
    }

    public void CloseFile() {
        InvalidLastSeekTimestamp();
        CleanupDecoder(true);
        MediaExtractor mediaExtractor = this.m_extractor;
        if (mediaExtractor != null) {
            mediaExtractor.release();
            this.m_extractor = null;
            this.m_videoTrackIndex = -1;
            this.m_format = null;
            this.m_duration = 0;
            this.m_actualDuration = 0;
            this.m_extractorInOriginalState = true;
        }
        this.m_videoFilePath = null;
        this.m_context = null;
        this.m_decoderException = false;
    }

    public boolean GetAndResetDecoderException() {
        boolean z = this.m_decoderException;
        this.m_decoderException = false;
        return z;
    }

    public int GetNextVideoFrameForPlayback() {
        int i;
        long j;
        if (!IsValid()) {
            return 1;
        }
        int i2 = this.m_skipModeWhenDecode;
        if (i2 == 2) {
            i2 = 0;
        }
        long j2 = this.m_timestampOfLastDecodedFrame;
        long j3 = this.m_offsetTimestampWhenStart;
        if (j3 < 0 && j2 != Long.MIN_VALUE) {
            long j4 = j2 - j3;
            long j5 = this.m_lastKeyframeTimestampDecoded;
            if (j5 != Long.MIN_VALUE && ((double) (j4 - j5)) > ((double) this.m_contiuousDecodingThreshold) * 1.5d && j4 > this.m_timestampOfLastInputFrame) {
                this.m_lastKeyframeTimestampDecoded = Long.MIN_VALUE;
                Log.d(TAG, "Jump frame from:" + this.m_timestampOfLastDecodedFrame + " to:" + j4);
                i = 4;
                j = j4;
                int DecodeToFrame = DecodeToFrame(j, 0, false, j, i);
                InvalidLastSeekTimestamp();
                return DecodeToFrame;
            }
        }
        i = i2;
        j = Long.MIN_VALUE;
        int DecodeToFrame = DecodeToFrame(j, 0, false, j, i);
        InvalidLastSeekTimestamp();
        return DecodeToFrame;
    }

    public boolean OpenFile(String str, Context context, int i, long j, int i2) {
        boolean z;
        int i3;
        if (IsValid()) {
            Log.e(TAG, "You can't call OpenFile() twice!");
            return false;
        }
        MediaExtractor createMediaExtractorFromMediaFilePath = NvAndroidUtils.createMediaExtractorFromMediaFilePath(context, str);
        this.m_extractor = createMediaExtractorFromMediaFilePath;
        if (createMediaExtractorFromMediaFilePath == null) {
            return false;
        }
        this.m_extractorInOriginalState = true;
        this.m_videoFilePath = str;
        this.m_context = context;
        this.m_openFlags = i2;
        int trackCount = createMediaExtractorFromMediaFilePath.getTrackCount();
        int i4 = 0;
        while (true) {
            if (i4 >= trackCount) {
                break;
            }
            MediaFormat trackFormat = this.m_extractor.getTrackFormat(i4);
            String string = trackFormat.getString(IMediaFormat.KEY_MIME);
            if (string.startsWith("video/")) {
                StringBuilder b = s13.b("Extractor selected track ", i4, " (", string, "): ");
                b.append(trackFormat);
                Log.d(TAG, b.toString());
                this.m_videoTrackIndex = i4;
                break;
            }
            i4++;
        }
        int i5 = this.m_videoTrackIndex;
        if (i5 < 0) {
            Log.e(TAG, "Failed to find a video track from " + str);
            CloseFile();
            return false;
        }
        this.m_extractor.selectTrack(i5);
        this.m_format = this.m_extractor.getTrackFormat(this.m_videoTrackIndex);
        if (Build.HARDWARE.equals("qcom")) {
            Log.d(TAG, "current cpu platform is Qualcomm.");
            z = true;
        } else {
            z = false;
        }
        if (i >= 0 && !z) {
            MediaFormat mediaFormat = this.m_format;
            if (i > 0) {
                i3 = i;
            } else {
                i3 = 120;
            }
            mediaFormat.setInteger(IMediaFormat.KEY_OPERATING_RATE, i3);
        }
        try {
            long j2 = this.m_format.getLong(IMediaFormat.KEY_DURATION);
            this.m_duration = j2;
            this.m_actualDuration = j2;
            String string2 = this.m_format.getString(IMediaFormat.KEY_MIME);
            Log.d(TAG, "Selected video track " + this.m_videoTrackIndex + ", (" + string2 + "): " + this.m_format + ", duration(us): " + this.m_duration);
            if (z && this.m_format.containsKey(IMediaFormat.KEY_FRAME_RATE)) {
                this.m_format.setInteger(IMediaFormat.KEY_FRAME_RATE, 0);
            }
            if (string2.contains("video/dolby-vision")) {
                if ((this.m_openFlags & 2) > 0) {
                    if (this.m_format.containsKey(IMediaFormat.KEY_PROFILE)) {
                        if (this.m_format.getInteger(IMediaFormat.KEY_PROFILE) != 256) {
                            this.m_openFlags |= -3;
                        } else {
                            this.m_format.setInteger(IMediaFormat.KEY_COLOR_TRANSFER, 3);
                        }
                    }
                }
                this.m_format.setString(IMediaFormat.KEY_MIME, "video/hevc");
                string2 = "video/hevc";
            }
            this.m_decoderException = false;
            this.m_decoderSetupFailed = false;
            if (!SetupDecoder(string2, this.m_openFlags)) {
                this.m_decoderSetupFailed = true;
                CloseFile();
                return false;
            }
            this.m_videoDecodeRetryMaxCount = 100;
            if (string2.contains("x-vnd.on2.vp8")) {
                this.m_videoDecodeRetryMaxCount = 500;
            }
            this.m_listPlaybackCueFrame = new ArrayList<>();
            this.m_contiuousDecodingThreshold = j;
            this.m_offsetTimestampWhenStart = 0;
            this.m_timestampOfLastInputFrame = Long.MIN_VALUE;
            return true;
        } catch (Exception e) {
            Log.e(TAG, "" + e.getMessage());
            e.printStackTrace();
            CloseFile();
            return false;
        }
    }

    public int SeekVideoFrame(long j, long j2) {
        v61.c(gq.a("SeekVideoFrame() called, timestamp=", j, ", tolerance="), j2, TAG);
        if (!IsValid()) {
            return 1;
        }
        this.m_offsetTimestampWhenStart = 0;
        this.m_preloadedTimestamp = Long.MIN_VALUE;
        long max = Math.max(j, 0L);
        long j3 = this.m_duration;
        if (max >= j3) {
            if (max >= this.m_actualDuration + 25000) {
                return 1;
            }
            max = j3 - 1;
        }
        long j4 = this.m_timestampOfLastCopiedFrame;
        if (j4 != Long.MIN_VALUE && Math.abs(max - j4) <= j2) {
            return 0;
        }
        clearCueVideoFrameForPlayback();
        int SeekInternal = SeekInternal(max, j2, false, this.m_skipModeWhenDecode);
        if (SeekInternal == 0) {
            this.m_lastSeekTimestamp = max;
            this.m_lastSeekActualTimestamp = this.m_timestampOfLastCopiedFrame;
        } else {
            InvalidLastSeekTimestamp();
        }
        return SeekInternal;
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x007a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int StartPlayback(long r17, long r19, int r21) {
        /*
            r16 = this;
            r7 = r16
            r0 = r17
            java.lang.String r2 = "StartPlayback() called, timestamp="
            java.lang.String r3 = ", tolerance="
            java.lang.StringBuilder r2 = com.oplus.aiunit.vision.gq.a(r2, r0, r3)
            java.lang.String r3 = "NvAndroidVideoFileReaderSW"
            r4 = r19
            com.oplus.aiunit.vision.v61.c(r2, r4, r3)
            boolean r2 = r16.IsValid()
            r3 = 1
            if (r2 != 0) goto L_0x001b
            return r3
        L_0x001b:
            r8 = 0
            long r0 = java.lang.Math.max(r0, r8)
            long r10 = r7.m_actualDuration
            int r2 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r2 < 0) goto L_0x0028
            return r3
        L_0x0028:
            long r10 = r7.m_duration
            int r2 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r2 < 0) goto L_0x0032
            r0 = 1
            long r0 = r10 - r0
        L_0x0032:
            long r10 = r7.m_preloadedTimestamp
            r12 = -9223372036854775808
            int r2 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r2 == 0) goto L_0x0048
            int r2 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r2 < 0) goto L_0x0045
            long r10 = r7.m_timestampOfLastCopiedFrame
            int r2 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r2 > 0) goto L_0x0045
            r0 = r10
        L_0x0045:
            r7.m_preloadedTimestamp = r12
            goto L_0x005a
        L_0x0048:
            long r10 = r7.m_lastSeekTimestamp
            int r2 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r2 == 0) goto L_0x005a
            int r2 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r2 != 0) goto L_0x005a
            long r10 = r7.m_lastSeekActualTimestamp
            int r2 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r2 == 0) goto L_0x005a
            r1 = r10
            goto L_0x005b
        L_0x005a:
            r1 = r0
        L_0x005b:
            long r10 = r7.m_timestampOfLastCopiedFrame
            int r0 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            r6 = 0
            if (r0 != 0) goto L_0x0069
            long r14 = r7.m_timestampOfLastDecodedFrame
            int r0 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0069
            return r6
        L_0x0069:
            r16.clearCueVideoFrameForPlayback()
            r0 = r21 & 1
            if (r0 > 0) goto L_0x0077
            r0 = r21 & 2
            if (r0 <= 0) goto L_0x0075
            goto L_0x0077
        L_0x0075:
            r10 = r6
            goto L_0x0078
        L_0x0077:
            r10 = r3
        L_0x0078:
            if (r10 == 0) goto L_0x008b
            long r14 = r7.m_timestampOfLastDecodedFrame
            int r0 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r0 == 0) goto L_0x008b
            int r0 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r0 <= 0) goto L_0x008b
            long r11 = r7.m_offsetTimestampWhenStart
            int r0 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r0 == 0) goto L_0x008b
            return r6
        L_0x008b:
            r6 = 2
            r0 = r16
            r3 = r19
            r5 = r10
            int r0 = r0.SeekInternal(r1, r3, r5, r6)
            r16.InvalidLastSeekTimestamp()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.io.NvAndroidVideoFileReaderSW.StartPlayback(long, long, int):int");
    }

    public void clearCueVideoFrameForPlayback() {
        ArrayList<CueVideoFrameInfo> arrayList = this.m_listPlaybackCueFrame;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    public void cueVideoFrameForPlayback(long j, boolean z) {
        CueVideoFrameInfo cueVideoFrameInfo;
        if (this.m_listPlaybackCueFrame.isEmpty() || (cueVideoFrameInfo = (CueVideoFrameInfo) tmb.a(this.m_listPlaybackCueFrame, -1)) == null || cueVideoFrameInfo.cueVideoFrameTimeStamp <= j) {
            CueVideoFrameInfo cueVideoFrameInfo2 = new CueVideoFrameInfo();
            cueVideoFrameInfo2.cueVideoFrameTimeStamp = j;
            cueVideoFrameInfo2.isKeyframe = z;
            this.m_listPlaybackCueFrame.add(cueVideoFrameInfo2);
        }
    }

    public boolean hasDecoderSetupFailed() {
        return this.m_decoderSetupFailed;
    }

    public void preload(long j) {
        int preloadInternal = preloadInternal(j);
        int i = 0;
        while (preloadInternal == 4) {
            this.m_timestampOfLastDecodedFrame = Long.MIN_VALUE;
            preloadInternal = preloadInternal(j);
            i++;
            Log.w(TAG, "Try to preload! times=" + i);
            if (i >= 2) {
                break;
            }
        }
        if (preloadInternal == 4) {
            Log.w(TAG, "Try to recreate MediaExtractor after preload!");
            this.m_timestampOfLastDecodedFrame = Long.MIN_VALUE;
        }
    }

    public void setActualDuration(long j) {
        if (j > this.m_duration) {
            this.m_actualDuration = j;
        }
    }

    public void setDecoderSkipMode(int i) {
        this.m_skipModeWhenDecode = i;
    }

    public void setInterruptionChecker(NvAndroidInterruptionChecker nvAndroidInterruptionChecker) {
        this.m_interruptionChecker = nvAndroidInterruptionChecker;
    }
}
