package com.cdv.io;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import com.cdv.utils.NvAndroidInterruptionChecker;
import com.cdv.utils.NvAndroidUtils;
import com.google.common.base.Ascii;
import com.oplus.aiunit.vision.jnd;
import com.oplus.aiunit.vision.tmb;
import com.oplus.tbl.exoplayer2.audio.DefaultAudioSink;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.Semaphore;

/* loaded from: classes5.dex */
public class NvAndroidVideoFileReader implements SurfaceTexture.OnFrameAvailableListener {
    private static final int ERROR_EOF = 1;
    private static final int ERROR_FAIL = 2;
    private static final int ERROR_INTERRUPTED_DECODING = 3;
    private static final int ERROR_MEDIA_EXTRACTOR_PRELOAD_FAILED = 4;
    private static final int ERROR_OK = 0;
    private static final int READER_FLAGS_ENABLE_DETECTED_TIME_OUT = 2;
    private static final int READER_FLAGS_ENABLE_SKIP_MODE = 1;
    private static final int SKIP_MODE_ALL_NONREFERENCE = 1;
    private static final int SKIP_MODE_ALL_NON_KEYFRAME = 3;
    private static final int SKIP_MODE_BELOW_TIMESTAMP = 2;
    private static final int SKIP_MODE_NONE = 0;
    private static final int SKIP_MODE_SKIP_AT_KEYFRAME = 5;
    private static final int SKIP_MODE_SKIP_TO_NEXT_KEYFRAME = 4;
    private static final String TAG = "NvAndroidVideoFileReader";
    private static Method m_setOnFrameAvailableListener2 = null;
    private static final boolean m_verbose = false;
    private MediaCodec.BufferInfo m_bufferInfo;
    private Handler m_cleanupHandler;
    private Context m_context;
    private Handler m_handler;
    private NvAndroidInterruptionChecker m_interruptionChecker;
    private ArrayList<CueVideoFrameInfo> m_listPlaybackCueFrame;
    private Semaphore m_surfaceTextureCreationSemaphore;
    private int m_texId;
    private String m_videoFilePath;
    private MediaExtractor m_extractor = null;
    private int m_videoTrackIndex = -1;
    private MediaFormat m_format = null;
    private long m_duration = 0;
    private long m_actualDuration = 0;
    private boolean m_extractorInOriginalState = true;
    private SurfaceTexture m_surfaceTexture = null;
    private Surface m_surface = null;
    private MediaCodec m_decoder = null;
    private boolean m_decoderSetupFailed = false;
    private boolean m_decoderException = false;
    private boolean m_decoderStarted = false;
    ByteBuffer[] m_decoderInputBuffers = null;
    private Object m_frameSyncObject = new Object();
    private boolean m_frameAvailable = false;
    private long m_timestampOfLastDecodedFrame = Long.MIN_VALUE;
    private long m_timestampOfCurTexFrame = Long.MIN_VALUE;
    private boolean m_curTexImageUpdated = false;
    private boolean m_firstPlaybackTexFrameUnconsumed = false;
    private boolean m_sawOutputEOS = false;
    private long m_preloadedTimestamp = Long.MIN_VALUE;
    private long m_lastSeekTimestamp = Long.MIN_VALUE;
    private long m_lastSeekActualTimestamp = Long.MIN_VALUE;
    private int m_usedTemporalLayer = -1;
    private long m_temporalLayerEndTime = -1;
    private long m_contiuousDecodingThreshold = 1500000;
    private boolean m_inputBufferQueued = false;
    private long m_timestampOfLastInputFrame = Long.MIN_VALUE;
    private boolean m_sawInputEOS = false;
    private int m_pendingInputFrameCount = 0;
    private long m_lastKeyframeTimestampDecoded = Long.MIN_VALUE;
    private int m_skipModeWhenDecode = 0;
    private int m_videoColorTransferCharacteristic = 0;
    ByteBuffer m_hdrStaticInfo = null;
    ByteBuffer m_hdrPlusInfo = null;
    private int m_videoDecodeRetryMaxCount = 100;
    private long m_offsetTimestampWhenStart = 0;

    /* loaded from: classes5.dex */
    public static class CueVideoFrameInfo {
        public long cueVideoFrameTimeStamp;
        public boolean isKeyframe;
    }

    static {
        try {
            m_setOnFrameAvailableListener2 = SurfaceTexture.class.getDeclaredMethod("setOnFrameAvailableListener", SurfaceTexture.OnFrameAvailableListener.class, Handler.class);
            Log.d(TAG, "New SurfaceTexture.setOnFrameAvailableListener() method is available!");
        } catch (Exception unused) {
            m_setOnFrameAvailableListener2 = null;
        }
    }

    public NvAndroidVideoFileReader(Handler handler, Handler handler2) {
        this.m_bufferInfo = null;
        this.m_handler = handler;
        this.m_cleanupHandler = handler2;
        this.m_bufferInfo = new MediaCodec.BufferInfo();
    }

    private boolean AwaitNewImage(boolean z) {
        synchronized (this.m_frameSyncObject) {
            do {
                if (!this.m_frameAvailable) {
                    try {
                        this.m_frameSyncObject.wait(3000);
                    } catch (InterruptedException e) {
                        Log.e(TAG, "" + e.getMessage());
                        e.printStackTrace();
                        return false;
                    }
                } else {
                    this.m_frameAvailable = false;
                    if (!z) {
                        return true;
                    }
                    try {
                        this.m_surfaceTexture.updateTexImage();
                        return true;
                    } catch (Exception e2) {
                        jnd.a(e2, new StringBuilder(""), TAG);
                        return false;
                    }
                }
            } while (this.m_frameAvailable);
            Log.e(TAG, "Frame wait timed out!");
            return false;
        }
    }

    private void CleanupDecoder(boolean z) {
        updateCurTexImage();
        if (this.m_decoder != null && this.m_decoderStarted) {
            try {
                if (this.m_sawInputEOS && !this.m_sawOutputEOS) {
                    DrainOutputBuffers(false);
                }
            } catch (Exception e) {
                jnd.a(e, new StringBuilder(""), TAG);
            }
        }
        if (!z) {
            CleanupDecoderCore(false);
        } else {
            this.m_cleanupHandler.post(new Runnable() { // from class: com.cdv.io.NvAndroidVideoFileReader.2
                @Override // java.lang.Runnable
                public void run() {
                    NvAndroidVideoFileReader.this.CleanupDecoderCore(true);
                }
            });
        }
        this.m_timestampOfLastDecodedFrame = Long.MIN_VALUE;
        this.m_timestampOfCurTexFrame = Long.MIN_VALUE;
        this.m_firstPlaybackTexFrameUnconsumed = false;
        this.m_pendingInputFrameCount = 0;
        this.m_timestampOfLastInputFrame = Long.MIN_VALUE;
        this.m_lastKeyframeTimestampDecoded = Long.MIN_VALUE;
        this.m_sawInputEOS = false;
        this.m_sawOutputEOS = false;
        clearCueVideoFrameForPlayback();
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
        if (z) {
            Surface surface = this.m_surface;
            if (surface != null) {
                surface.release();
                this.m_surface = null;
            }
            SurfaceTexture surfaceTexture = this.m_surfaceTexture;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                this.m_surfaceTexture = null;
            }
        }
        clearCueVideoFrameForPlayback();
    }

    private int DecodeToFrame(long j, long j2, boolean z, int i) {
        try {
            return DoDecodeToFrame(j, j2, z, i);
        } catch (Exception e) {
            this.m_decoderException = true;
            jnd.a(e, new StringBuilder("DecodeToFrame:"), TAG);
            this.CleanupDecoder(false);
            return 2;
        }
    }

    /* JADX WARN: Type inference failed for: r8v19, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0057, code lost:
        if (SeekToLastSendingVideoFame(r25, r5) != false) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0059, code lost:
        r9 = r8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x020f  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x0212  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x021c  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x0233  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x0274 A[LOOP:0: B:7:0x001a->B:161:0x0274, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x026c A[SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int DoDecodeToFrame(long r25, long r27, boolean r29, int r30) {
        /*
        // Method dump skipped, instructions count: 666
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.io.NvAndroidVideoFileReader.DoDecodeToFrame(long, long, boolean, int):int");
    }

    private void DrainOutputBuffers(boolean z) {
        String str;
        if (z || (this.m_sawInputEOS && !this.m_sawOutputEOS)) {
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
        try {
            if (!this.m_sawInputEOS && !this.m_sawOutputEOS) {
                if (this.m_inputBufferQueued) {
                    try {
                        this.m_decoder.flush();
                        this.m_decoder.start();
                    } catch (Exception unused) {
                    }
                    this.m_inputBufferQueued = false;
                    this.m_pendingInputFrameCount = 0;
                }
                return 0;
            }
            CleanupDecoder(false);
            if (!SetupDecoder(this.m_format.getString(IMediaFormat.KEY_MIME))) {
                return 2;
            }
            return 0;
        } catch (Exception e) {
            jnd.a(e, new StringBuilder("FlushDecoder:"), TAG);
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

    private int SeekExtractor(long j) {
        this.m_extractor.seekTo(j, 0);
        if (this.m_extractor.getSampleTime() < 0 && j < this.m_duration - 100000) {
            Log.w(TAG, "Try to recreate MediaExtractor!");
            if (!recreateMediaExtractor()) {
                Log.e(TAG, "Failed to recreate MediaExtractor!");
                CloseFile();
                return 2;
            }
            this.m_extractor.seekTo(j, 0);
        }
        return 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0063  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int SeekInternal(long r15, long r17, boolean r19, boolean r20, int r21) {
        /*
            r14 = this;
            r0 = r14
            java.lang.String r1 = "NvAndroidVideoFileReader"
            long r2 = r0.m_timestampOfLastDecodedFrame
            r4 = -9223372036854775808
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r7 = 1
            r8 = 0
            if (r6 == 0) goto L_0x0019
            int r6 = (r15 > r2 ? 1 : (r15 == r2 ? 0 : -1))
            if (r6 <= 0) goto L_0x0019
            long r9 = r0.m_contiuousDecodingThreshold
            long r9 = r9 + r2
            int r6 = (r15 > r9 ? 1 : (r15 == r9 ? 0 : -1))
            if (r6 >= 0) goto L_0x0019
            goto L_0x0023
        L_0x0019:
            boolean r6 = r0.m_extractorInOriginalState
            if (r6 == 0) goto L_0x0025
            long r9 = r0.m_contiuousDecodingThreshold
            int r6 = (r15 > r9 ? 1 : (r15 == r9 ? 0 : -1))
            if (r6 >= 0) goto L_0x0025
        L_0x0023:
            r6 = r7
            goto L_0x0026
        L_0x0025:
            r6 = r8
        L_0x0026:
            if (r20 == 0) goto L_0x0057
            int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r9 == 0) goto L_0x0057
            int r9 = (r15 > r2 ? 1 : (r15 == r2 ? 0 : -1))
            if (r9 <= 0) goto L_0x0057
            long r9 = r0.m_contiuousDecodingThreshold
            r11 = 4
            long r11 = r11 * r9
            long r11 = r11 + r2
            int r2 = (r15 > r11 ? 1 : (r15 == r11 ? 0 : -1))
            if (r2 >= 0) goto L_0x0057
            long r2 = r0.m_lastKeyframeTimestampDecoded
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 == 0) goto L_0x0059
            long r2 = r15 - r2
            double r2 = (double) r2
            double r9 = (double) r9
            r11 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            double r9 = r9 * r11
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 <= 0) goto L_0x0050
            r0.m_lastKeyframeTimestampDecoded = r4
            r2 = 4
            r4 = r15
            goto L_0x0052
        L_0x0050:
            r2 = r21
        L_0x0052:
            r13 = r7
            r7 = r2
            r2 = r4
            r4 = r13
            goto L_0x005d
        L_0x0057:
            r4 = r15
            r7 = r6
        L_0x0059:
            r2 = r4
            r4 = r7
            r7 = r21
        L_0x005d:
            r5 = 5
            if (r7 != r5) goto L_0x0061
            r4 = r8
        L_0x0061:
            if (r4 != 0) goto L_0x00ab
            r4 = 2
            android.media.MediaExtractor r5 = r0.m_extractor     // Catch: Exception -> 0x009f
            r5.seekTo(r2, r8)     // Catch: Exception -> 0x009f
            android.media.MediaExtractor r5 = r0.m_extractor     // Catch: Exception -> 0x009f
            long r5 = r5.getSampleTime()     // Catch: Exception -> 0x009f
            r9 = 0
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 >= 0) goto L_0x0098
            long r5 = r0.m_duration     // Catch: Exception -> 0x009f
            r9 = 100000(0x186a0, double:4.94066E-319)
            long r5 = r5 - r9
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 >= 0) goto L_0x0098
            java.lang.String r5 = "Try to recreate MediaExtractor!"
            android.util.Log.w(r1, r5)     // Catch: Exception -> 0x009f
            boolean r5 = r14.recreateMediaExtractor()     // Catch: Exception -> 0x009f
            if (r5 != 0) goto L_0x0093
            java.lang.String r2 = "Failed to recreate MediaExtractor!"
            android.util.Log.e(r1, r2)     // Catch: Exception -> 0x009f
            r14.CloseFile()     // Catch: Exception -> 0x009f
            return r4
        L_0x0093:
            android.media.MediaExtractor r5 = r0.m_extractor     // Catch: Exception -> 0x009f
            r5.seekTo(r2, r8)     // Catch: Exception -> 0x009f
        L_0x0098:
            int r1 = r14.FlushDecoder()     // Catch: Exception -> 0x009f
            if (r1 == 0) goto L_0x00ab
            return r1
        L_0x009f:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = ""
            r2.<init>(r3)
            com.oplus.aiunit.vision.jnd.a(r0, r2, r1)
            return r4
        L_0x00ab:
            r1 = r14
            r4 = r17
            r6 = r19
            int r0 = r1.DecodeToFrame(r2, r4, r6, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.io.NvAndroidVideoFileReader.SeekInternal(long, long, boolean, boolean, int):int");
    }

    private boolean SeekToLastSendingVideoFame(long j, long j2) {
        long sampleTime;
        if (j == Long.MIN_VALUE) {
            j = j2;
        }
        try {
            this.m_extractor.seekTo(j, 0);
            if (this.m_extractor.getSampleTime() < 0 && j < this.m_duration - 100000) {
                Log.w(TAG, "Try to recreate MediaExtractor!");
                if (!recreateMediaExtractor()) {
                    Log.e(TAG, "Failed to recreate MediaExtractor!");
                    CloseFile();
                    return false;
                }
                this.m_extractor.seekTo(j, 0);
            }
            if (this.m_extractor.getSampleTime() < j2) {
                do {
                    sampleTime = this.m_extractor.getSampleTime();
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

    private boolean SetupDecoder(String str) {
        try {
            MediaCodec createDecoderByType = MediaCodec.createDecoderByType(str);
            this.m_decoder = createDecoderByType;
            createDecoderByType.configure(this.m_format, this.m_surface, (MediaCrypto) null, 0);
            this.m_decoder.start();
            this.m_decoderStarted = true;
            this.m_decoderInputBuffers = this.m_decoder.getInputBuffers();
            return true;
        } catch (Exception e) {
            jnd.a(e, new StringBuilder(""), TAG);
            CleanupDecoder(false);
            return false;
        }
    }

    private boolean canSkipFrame(ByteBuffer byteBuffer, long j) {
        boolean z;
        if (byteBuffer == null || byteBuffer.limit() < 16 || this.m_usedTemporalLayer < 0 || j >= this.m_temporalLayerEndTime) {
            return false;
        }
        byte[] bArr = new byte[16];
        int position = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(position);
        int i = bArr[4] & Ascii.US;
        if (bArr[0] == 0 && bArr[1] == 0 && bArr[2] == 0 && bArr[3] == 1 && (i == 14 || i == 20)) {
            if (((bArr[5] & 255) >> 7) > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z || (((bArr[7] & 255) >> 5) & 7) <= this.m_usedTemporalLayer) {
                return false;
            }
        } else if (this.m_usedTemporalLayer <= 0) {
            return false;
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

    private int preloadInternal(long j) {
        if (!IsValid()) {
            return 2;
        }
        long max = Math.max(Math.min(j, this.m_duration - 1), 0L);
        int SeekInternal = SeekInternal(max, 0, true, false, 2);
        if (SeekInternal == 0) {
            if (this.m_timestampOfCurTexFrame == Long.MIN_VALUE) {
                return SeekInternal;
            }
            this.m_preloadedTimestamp = max;
            return SeekInternal;
        } else if (SeekInternal != 1 || this.m_timestampOfCurTexFrame != Long.MIN_VALUE) {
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
        this.m_usedTemporalLayer = -1;
        this.m_temporalLayerEndTime = -1;
        this.m_videoFilePath = null;
        this.m_context = null;
        this.m_decoderException = false;
    }

    public boolean GetAndResetDecoderException() {
        boolean z = this.m_decoderException;
        this.m_decoderException = false;
        return z;
    }

    public ByteBuffer GetHDRPlusInfo() {
        return this.m_hdrPlusInfo;
    }

    public ByteBuffer GetHDRStaticInfo() {
        return this.m_hdrStaticInfo;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0055 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0056  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int GetNextVideoFrameForPlayback() {
        /*
            r17 = this;
            r7 = r17
            boolean r0 = r17.IsValid()
            if (r0 != 0) goto L_0x000a
            r0 = 1
            return r0
        L_0x000a:
            boolean r0 = r7.m_firstPlaybackTexFrameUnconsumed
            r9 = 0
            if (r0 != 0) goto L_0x0073
            int r0 = r7.m_skipModeWhenDecode
            r1 = 2
            if (r0 == r1) goto L_0x0016
            goto L_0x0017
        L_0x0016:
            r0 = 0
        L_0x0017:
            long r11 = r7.m_timestampOfLastDecodedFrame
            long r1 = r7.m_offsetTimestampWhenStart
            int r3 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            r4 = -9223372036854775808
            if (r3 >= 0) goto L_0x0045
            int r3 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r3 == 0) goto L_0x0045
            long r1 = r11 - r1
            long r13 = r7.m_lastKeyframeTimestampDecoded
            int r3 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r3 == 0) goto L_0x0045
            long r13 = r1 - r13
            double r13 = (double) r13
            long r8 = r7.m_contiuousDecodingThreshold
            double r8 = (double) r8
            r15 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            double r8 = r8 * r15
            int r3 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r3 <= 0) goto L_0x0045
            long r8 = r7.m_timestampOfLastInputFrame
            int r3 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r3 <= 0) goto L_0x0045
            r7.m_lastKeyframeTimestampDecoded = r4
            r0 = 4
            r6 = r0
            goto L_0x0047
        L_0x0045:
            r6 = r0
            r1 = r4
        L_0x0047:
            r3 = 0
            r5 = 0
            r0 = r17
            int r0 = r0.DecodeToFrame(r1, r3, r5, r6)
            r17.InvalidLastSeekTimestamp()
            if (r0 == 0) goto L_0x0056
            return r0
        L_0x0056:
            long r0 = r7.m_offsetTimestampWhenStart
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x0071
            long r4 = r7.m_timestampOfLastDecodedFrame
            long r8 = r7.m_lastKeyframeTimestampDecoded
            int r6 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r6 != 0) goto L_0x0071
            long r11 = r11 - r4
            int r4 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r4 >= 0) goto L_0x006e
            r7.m_offsetTimestampWhenStart = r2
            goto L_0x0071
        L_0x006e:
            long r0 = r0 - r11
            r7.m_offsetTimestampWhenStart = r0
        L_0x0071:
            r0 = 0
            goto L_0x0077
        L_0x0073:
            r2 = r9
            r0 = 0
            r7.m_firstPlaybackTexFrameUnconsumed = r0
        L_0x0077:
            long r4 = r7.m_offsetTimestampWhenStart
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x0082
            long r1 = r7.m_timestampOfCurTexFrame
            long r1 = r1 - r4
            r7.m_timestampOfCurTexFrame = r1
        L_0x0082:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.io.NvAndroidVideoFileReader.GetNextVideoFrameForPlayback():int");
    }

    public long GetTimestampOfCurrentTextureFrame() {
        return this.m_timestampOfCurTexFrame;
    }

    public void GetTransformMatrixOfSurfaceTexture(float[] fArr) {
        SurfaceTexture surfaceTexture = this.m_surfaceTexture;
        if (surfaceTexture != null) {
            surfaceTexture.getTransformMatrix(fArr);
        }
    }

    public int GetVideoColorTransfer() {
        return this.m_videoColorTransferCharacteristic;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003f, code lost:
        r9.m_videoTrackIndex = r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean OpenFile(java.lang.String r10, int r11, android.content.Context r12, int r13, long r14) {
        /*
        // Method dump skipped, instructions count: 457
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.io.NvAndroidVideoFileReader.OpenFile(java.lang.String, int, android.content.Context, int, long):boolean");
    }

    public int SeekVideoFrame(long j, long j2) {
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
        long j4 = this.m_timestampOfCurTexFrame;
        if (j4 != Long.MIN_VALUE && Math.abs(max - j4) <= j2) {
            return 0;
        }
        clearCueVideoFrameForPlayback();
        int SeekInternal = SeekInternal(max, j2, false, false, this.m_skipModeWhenDecode);
        if (SeekInternal == 0) {
            this.m_lastSeekTimestamp = max;
            this.m_lastSeekActualTimestamp = this.m_timestampOfCurTexFrame;
        } else {
            InvalidLastSeekTimestamp();
        }
        return SeekInternal;
    }

    public void SetDecodeTemporalLayer(int i, long j) {
        if (i != this.m_usedTemporalLayer) {
            this.m_temporalLayerEndTime = j;
            this.m_usedTemporalLayer = i;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x008f A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0090  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int StartPlayback(long r17, long r19, int r21) {
        /*
            r16 = this;
            r8 = r16
            boolean r0 = r16.IsValid()
            r9 = 1
            if (r0 != 0) goto L_0x000a
            return r9
        L_0x000a:
            r10 = 0
            r0 = r17
            long r0 = java.lang.Math.max(r0, r10)
            long r2 = r8.m_actualDuration
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L_0x0019
            return r9
        L_0x0019:
            long r2 = r8.m_duration
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L_0x0023
            r0 = 1
            long r0 = r2 - r0
        L_0x0023:
            long r2 = r8.m_preloadedTimestamp
            r4 = -9223372036854775808
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 == 0) goto L_0x0039
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L_0x0036
            long r2 = r8.m_timestampOfCurTexFrame
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 > 0) goto L_0x0036
            r0 = r2
        L_0x0036:
            r8.m_preloadedTimestamp = r4
            goto L_0x004b
        L_0x0039:
            long r2 = r8.m_lastSeekTimestamp
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 == 0) goto L_0x004b
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L_0x004b
            long r2 = r8.m_lastSeekActualTimestamp
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 == 0) goto L_0x004b
            r12 = r2
            goto L_0x004c
        L_0x004b:
            r12 = r0
        L_0x004c:
            long r0 = r8.m_timestampOfCurTexFrame
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r14 = 0
            if (r2 != 0) goto L_0x005c
            long r2 = r8.m_timestampOfLastDecodedFrame
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x005c
            r8.m_firstPlaybackTexFrameUnconsumed = r9
            return r14
        L_0x005c:
            r16.clearCueVideoFrameForPlayback()
            r0 = r21 & 1
            if (r0 > 0) goto L_0x006a
            r0 = r21 & 2
            if (r0 <= 0) goto L_0x0068
            goto L_0x006a
        L_0x0068:
            r15 = r14
            goto L_0x006b
        L_0x006a:
            r15 = r9
        L_0x006b:
            if (r15 == 0) goto L_0x007e
            long r0 = r8.m_timestampOfLastDecodedFrame
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x007e
            int r0 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r0 <= 0) goto L_0x007e
            long r0 = r8.m_offsetTimestampWhenStart
            int r0 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r0 == 0) goto L_0x007e
            return r14
        L_0x007e:
            r5 = 0
            r7 = 2
            r0 = r16
            r1 = r12
            r3 = r19
            r6 = r15
            int r0 = r0.SeekInternal(r1, r3, r5, r6, r7)
            r16.InvalidLastSeekTimestamp()
            if (r0 == 0) goto L_0x0090
            return r0
        L_0x0090:
            if (r15 == 0) goto L_0x009a
            long r0 = r8.m_timestampOfLastDecodedFrame
            long r0 = r0 + r19
            long r0 = r0 - r12
            r8.m_offsetTimestampWhenStart = r0
            goto L_0x009c
        L_0x009a:
            r8.m_offsetTimestampWhenStart = r10
        L_0x009c:
            r8.m_firstPlaybackTexFrameUnconsumed = r9
            r8.m_skipModeWhenDecode = r14
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.io.NvAndroidVideoFileReader.StartPlayback(long, long, int):int");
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

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this.m_frameSyncObject) {
            if (this.m_frameAvailable) {
                Log.e(TAG, "m_frameAvailable already set, frame could be dropped!");
            }
            this.m_frameAvailable = true;
            this.m_frameSyncObject.notifyAll();
        }
    }

    public void preload(long j) {
        int preloadInternal = preloadInternal(j);
        int i = 0;
        while (preloadInternal == 4) {
            this.m_timestampOfLastDecodedFrame = Long.MIN_VALUE;
            Log.w(TAG, "Try to recreate MediaExtractor!");
            if (!recreateMediaExtractor()) {
                Log.e(TAG, "Failed to recreate MediaExtractor!");
            }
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
            if (!recreateMediaExtractor()) {
                Log.e(TAG, "Failed to recreate MediaExtractor!");
            }
        }
    }

    public void setActualDuration(long j) {
        long j2 = this.m_duration;
        if (j > j2) {
            this.m_actualDuration = j;
            if (j2 <= 0) {
                this.m_duration = j;
            }
        }
    }

    public void setDecoderSkipMode(int i) {
        this.m_skipModeWhenDecode = i;
    }

    public void setInterruptionChecker(NvAndroidInterruptionChecker nvAndroidInterruptionChecker) {
        this.m_interruptionChecker = nvAndroidInterruptionChecker;
    }

    public void updateCurTexImage() {
        try {
            if (this.m_timestampOfCurTexFrame != Long.MIN_VALUE && !this.m_curTexImageUpdated) {
                SurfaceTexture surfaceTexture = this.m_surfaceTexture;
                if (surfaceTexture != null) {
                    surfaceTexture.updateTexImage();
                }
                this.m_curTexImageUpdated = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
