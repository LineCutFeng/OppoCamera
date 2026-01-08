package androidx.heifwriter;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class HeifEncoder implements AutoCloseable, SurfaceTexture.OnFrameAvailableListener {
    private static final boolean DEBUG = false;
    private static final int GRID_HEIGHT = 512;
    private static final int GRID_WIDTH = 512;
    private static final int INPUT_BUFFER_POOL_SIZE = 2;
    public static final int INPUT_MODE_BITMAP = 2;
    public static final int INPUT_MODE_BUFFER = 0;
    public static final int INPUT_MODE_SURFACE = 1;
    private static final double MAX_COMPRESS_RATIO = 0.25d;
    private static final String TAG = "HeifEncoder";
    final Callback mCallback;
    private ByteBuffer mCurrentBuffer;
    private final Rect mDstRect;
    SurfaceEOSTracker mEOSTracker;
    MediaCodec mEncoder;
    private EglWindowSurface mEncoderEglSurface;
    private Surface mEncoderSurface;
    final int mGridCols;
    final int mGridHeight;
    final int mGridRows;
    final int mGridWidth;
    final Handler mHandler;
    private final HandlerThread mHandlerThread;
    final int mHeight;
    boolean mInputEOS;
    private int mInputIndex;
    private final int mInputMode;
    private Surface mInputSurface;
    private SurfaceTexture mInputTexture;
    private final int mNumTiles;
    private EglRectBlt mRectBlt;
    private final Rect mSrcRect;
    private int mTextureId;
    final boolean mUseGrid;
    final int mWidth;
    private final ArrayList<ByteBuffer> mEmptyBuffers = new ArrayList<>();
    private final ArrayList<ByteBuffer> mFilledBuffers = new ArrayList<>();
    final ArrayList<Integer> mCodecInputBuffers = new ArrayList<>();
    private final float[] mTmpMatrix = new float[16];

    /* loaded from: classes.dex */
    public static abstract class Callback {
        public abstract void onComplete(@NonNull HeifEncoder heifEncoder);

        public abstract void onDrainOutputBuffer(@NonNull HeifEncoder heifEncoder, @NonNull ByteBuffer byteBuffer);

        public abstract void onError(@NonNull HeifEncoder heifEncoder, @NonNull MediaCodec.CodecException codecException);

        public abstract void onOutputFormatChanged(@NonNull HeifEncoder heifEncoder, @NonNull MediaFormat mediaFormat);
    }

    /* loaded from: classes.dex */
    public class EncoderCallback extends MediaCodec.Callback {
        private boolean mOutputEOS;

        public EncoderCallback() {
        }

        private void stopAndNotify(@Nullable MediaCodec.CodecException codecException) {
            HeifEncoder.this.stopInternal();
            if (codecException == null) {
                HeifEncoder heifEncoder = HeifEncoder.this;
                heifEncoder.mCallback.onComplete(heifEncoder);
                return;
            }
            HeifEncoder heifEncoder2 = HeifEncoder.this;
            heifEncoder2.mCallback.onError(heifEncoder2, codecException);
        }

        @Override // android.media.MediaCodec.Callback
        public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
            if (mediaCodec == HeifEncoder.this.mEncoder) {
                Log.e(HeifEncoder.TAG, "onError: " + codecException);
                stopAndNotify(codecException);
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
            HeifEncoder heifEncoder = HeifEncoder.this;
            if (mediaCodec == heifEncoder.mEncoder && !heifEncoder.mInputEOS) {
                heifEncoder.mCodecInputBuffers.add(Integer.valueOf(i));
                HeifEncoder.this.maybeCopyOneTileYUV();
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
            boolean z;
            if (mediaCodec == HeifEncoder.this.mEncoder && !this.mOutputEOS) {
                if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                    ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(i);
                    outputBuffer.position(bufferInfo.offset);
                    outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    SurfaceEOSTracker surfaceEOSTracker = HeifEncoder.this.mEOSTracker;
                    if (surfaceEOSTracker != null) {
                        surfaceEOSTracker.updateLastOutputTime(bufferInfo.presentationTimeUs);
                    }
                    HeifEncoder heifEncoder = HeifEncoder.this;
                    heifEncoder.mCallback.onDrainOutputBuffer(heifEncoder, outputBuffer);
                }
                boolean z2 = this.mOutputEOS;
                if ((bufferInfo.flags & 4) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.mOutputEOS = z | z2;
                mediaCodec.releaseOutputBuffer(i, false);
                if (this.mOutputEOS) {
                    stopAndNotify(null);
                }
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
            if (mediaCodec == HeifEncoder.this.mEncoder) {
                if (!IMediaFormat.MIMETYPE_IMAGE_ANDROID_HEIC.equals(mediaFormat.getString(IMediaFormat.KEY_MIME))) {
                    mediaFormat.setString(IMediaFormat.KEY_MIME, IMediaFormat.MIMETYPE_IMAGE_ANDROID_HEIC);
                    mediaFormat.setInteger("width", HeifEncoder.this.mWidth);
                    mediaFormat.setInteger("height", HeifEncoder.this.mHeight);
                    HeifEncoder heifEncoder = HeifEncoder.this;
                    if (heifEncoder.mUseGrid) {
                        mediaFormat.setInteger(IMediaFormat.KEY_TILE_WIDTH, heifEncoder.mGridWidth);
                        mediaFormat.setInteger(IMediaFormat.KEY_TILE_HEIGHT, HeifEncoder.this.mGridHeight);
                        mediaFormat.setInteger(IMediaFormat.KEY_GRID_ROWS, HeifEncoder.this.mGridRows);
                        mediaFormat.setInteger(IMediaFormat.KEY_GRID_COLUMNS, HeifEncoder.this.mGridCols);
                    }
                }
                HeifEncoder heifEncoder2 = HeifEncoder.this;
                heifEncoder2.mCallback.onOutputFormatChanged(heifEncoder2, mediaFormat);
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface InputMode {
    }

    /* loaded from: classes.dex */
    public class SurfaceEOSTracker {
        private static final boolean DEBUG_EOS = false;
        final boolean mCopyTiles;
        boolean mSignaled;
        long mInputEOSTimeNs = -1;
        long mLastInputTimeNs = -1;
        long mEncoderEOSTimeUs = -1;
        long mLastEncoderTimeUs = -1;
        long mLastOutputTimeUs = -1;

        public SurfaceEOSTracker(boolean z) {
            this.mCopyTiles = z;
        }

        private void doSignalEOSLocked() {
            HeifEncoder.this.mHandler.post(new Runnable() { // from class: androidx.heifwriter.HeifEncoder.SurfaceEOSTracker.1
                @Override // java.lang.Runnable
                public void run() {
                    MediaCodec mediaCodec = HeifEncoder.this.mEncoder;
                    if (mediaCodec != null) {
                        mediaCodec.signalEndOfInputStream();
                    }
                }
            });
            this.mSignaled = true;
        }

        private void updateEOSLocked() {
            if (!this.mSignaled) {
                if (this.mEncoderEOSTimeUs < 0) {
                    long j = this.mInputEOSTimeNs;
                    if (j >= 0 && this.mLastInputTimeNs >= j) {
                        long j2 = this.mLastEncoderTimeUs;
                        if (j2 < 0) {
                            doSignalEOSLocked();
                            return;
                        }
                        this.mEncoderEOSTimeUs = j2;
                    }
                }
                long j3 = this.mEncoderEOSTimeUs;
                if (j3 >= 0 && j3 <= this.mLastOutputTimeUs) {
                    doSignalEOSLocked();
                }
            }
        }

        public synchronized void updateInputEOSTime(long j) {
            if (this.mCopyTiles) {
                if (this.mInputEOSTimeNs < 0) {
                    this.mInputEOSTimeNs = j;
                }
            } else if (this.mEncoderEOSTimeUs < 0) {
                this.mEncoderEOSTimeUs = j / 1000;
            }
            updateEOSLocked();
        }

        /* JADX WARNING: Removed duplicated region for block: B:11:0x0013 A[Catch: all -> 0x001c, TryCatch #0 {, blocks: (B:3:0x0001, B:11:0x0013, B:12:0x0015), top: B:17:0x0001 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public synchronized boolean updateLastInputAndEncoderTime(long r5, long r7) {
            /*
                r4 = this;
                monitor-enter(r4)
                long r0 = r4.mInputEOSTimeNs     // Catch: all -> 0x001c
                r2 = 0
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 < 0) goto L_0x0010
                int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r0 > 0) goto L_0x000e
                goto L_0x0010
            L_0x000e:
                r0 = 0
                goto L_0x0011
            L_0x0010:
                r0 = 1
            L_0x0011:
                if (r0 == 0) goto L_0x0015
                r4.mLastEncoderTimeUs = r7     // Catch: all -> 0x001c
            L_0x0015:
                r4.mLastInputTimeNs = r5     // Catch: all -> 0x001c
                r4.updateEOSLocked()     // Catch: all -> 0x001c
                monitor-exit(r4)
                return r0
            L_0x001c:
                r5 = move-exception
                monitor-exit(r4)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.heifwriter.HeifEncoder.SurfaceEOSTracker.updateLastInputAndEncoderTime(long, long):boolean");
        }

        public synchronized void updateLastOutputTime(long j) {
            this.mLastOutputTimeUs = j;
            updateEOSLocked();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:67:0x01f2  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0239  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public HeifEncoder(int r20, int r21, boolean r22, int r23, int r24, @androidx.annotation.Nullable android.os.Handler r25, @androidx.annotation.NonNull androidx.heifwriter.HeifEncoder.Callback r26) {
        /*
        // Method dump skipped, instructions count: 626
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.heifwriter.HeifEncoder.<init>(int, int, boolean, int, int, android.os.Handler, androidx.heifwriter.HeifEncoder$Callback):void");
    }

    private ByteBuffer acquireEmptyBuffer() {
        ByteBuffer byteBuffer;
        synchronized (this.mEmptyBuffers) {
            while (!this.mInputEOS && this.mEmptyBuffers.isEmpty()) {
                try {
                    this.mEmptyBuffers.wait();
                } catch (InterruptedException unused) {
                }
            }
            if (this.mInputEOS) {
                byteBuffer = null;
            } else {
                byteBuffer = this.mEmptyBuffers.remove(0);
            }
        }
        return byteBuffer;
    }

    private void addYuvBufferInternal(@Nullable byte[] bArr) {
        ByteBuffer acquireEmptyBuffer = acquireEmptyBuffer();
        if (acquireEmptyBuffer != null) {
            acquireEmptyBuffer.clear();
            if (bArr != null) {
                acquireEmptyBuffer.put(bArr);
            }
            acquireEmptyBuffer.flip();
            synchronized (this.mFilledBuffers) {
                this.mFilledBuffers.add(acquireEmptyBuffer);
            }
            this.mHandler.post(new Runnable() { // from class: androidx.heifwriter.HeifEncoder.1
                @Override // java.lang.Runnable
                public void run() {
                    HeifEncoder.this.maybeCopyOneTileYUV();
                }
            });
        }
    }

    private long computePresentationTime(int i) {
        return ((((long) i) * 1000000) / ((long) this.mNumTiles)) + 132;
    }

    private static void copyOneTileYUV(ByteBuffer byteBuffer, Image image, int i, int i2, Rect rect, Rect rect2) {
        int i3;
        int i4;
        if (rect.width() == rect2.width() && rect.height() == rect2.height()) {
            if (i % 2 == 0 && i2 % 2 == 0) {
                int i5 = 2;
                if (rect.left % 2 == 0 && rect.top % 2 == 0 && rect.right % 2 == 0 && rect.bottom % 2 == 0 && rect2.left % 2 == 0 && rect2.top % 2 == 0 && rect2.right % 2 == 0 && rect2.bottom % 2 == 0) {
                    Image.Plane[] planes = image.getPlanes();
                    int i6 = 0;
                    while (i6 < planes.length) {
                        ByteBuffer buffer = planes[i6].getBuffer();
                        int pixelStride = planes[i6].getPixelStride();
                        int min = Math.min(rect.width(), i - rect.left);
                        int min2 = Math.min(rect.height(), i2 - rect.top);
                        if (i6 > 0) {
                            i3 = ((i6 + 3) * (i * i2)) / 4;
                            i4 = i5;
                        } else {
                            i4 = 1;
                            i3 = 0;
                        }
                        for (int i7 = 0; i7 < min2 / i4; i7++) {
                            byteBuffer.position((rect.left / i4) + ((((rect.top / i4) + i7) * i) / i4) + i3);
                            buffer.position(((rect2.left * pixelStride) / i4) + (planes[i6].getRowStride() * ((rect2.top / i4) + i7)));
                            int i8 = 0;
                            while (true) {
                                int i9 = min / i4;
                                if (i8 < i9) {
                                    buffer.put(byteBuffer.get());
                                    if (pixelStride > 1 && i8 != i9 - 1) {
                                        buffer.position((buffer.position() + pixelStride) - 1);
                                    }
                                    i8++;
                                }
                            }
                        }
                        i6++;
                        i5 = 2;
                    }
                    return;
                }
            }
            throw new IllegalArgumentException("src or dst are not aligned!");
        }
        throw new IllegalArgumentException("src and dst rect size are different!");
    }

    private void copyTilesGL() {
        GLES20.glViewport(0, 0, this.mGridWidth, this.mGridHeight);
        for (int i = 0; i < this.mGridRows; i++) {
            for (int i2 = 0; i2 < this.mGridCols; i2++) {
                int i3 = this.mGridWidth;
                int i4 = i2 * i3;
                int i5 = this.mGridHeight;
                int i6 = i * i5;
                this.mSrcRect.set(i4, i6, i3 + i4, i5 + i6);
                this.mRectBlt.copyRect(this.mTextureId, Texture2dProgram.V_FLIP_MATRIX, this.mSrcRect);
                EglWindowSurface eglWindowSurface = this.mEncoderEglSurface;
                int i7 = this.mInputIndex;
                this.mInputIndex = i7 + 1;
                eglWindowSurface.setPresentationTime(computePresentationTime(i7) * 1000);
                this.mEncoderEglSurface.swapBuffers();
            }
        }
    }

    private ByteBuffer getCurrentBuffer() {
        ByteBuffer byteBuffer;
        if (!this.mInputEOS && this.mCurrentBuffer == null) {
            synchronized (this.mFilledBuffers) {
                if (this.mFilledBuffers.isEmpty()) {
                    byteBuffer = null;
                } else {
                    byteBuffer = this.mFilledBuffers.remove(0);
                }
                this.mCurrentBuffer = byteBuffer;
            }
        }
        if (this.mInputEOS) {
            return null;
        }
        return this.mCurrentBuffer;
    }

    private void returnEmptyBufferAndNotify(boolean z) {
        synchronized (this.mEmptyBuffers) {
            this.mInputEOS = z | this.mInputEOS;
            this.mEmptyBuffers.add(this.mCurrentBuffer);
            this.mEmptyBuffers.notifyAll();
        }
        this.mCurrentBuffer = null;
    }

    public void addBitmap(@NonNull Bitmap bitmap) {
        if (this.mInputMode != 2) {
            throw new IllegalStateException("addBitmap is only allowed in bitmap input mode");
        } else if (this.mEOSTracker.updateLastInputAndEncoderTime(computePresentationTime(this.mInputIndex) * 1000, computePresentationTime((this.mInputIndex + this.mNumTiles) - 1))) {
            synchronized (this) {
                EglWindowSurface eglWindowSurface = this.mEncoderEglSurface;
                if (eglWindowSurface != null) {
                    eglWindowSurface.makeCurrent();
                    this.mRectBlt.loadTexture(this.mTextureId, bitmap);
                    copyTilesGL();
                    this.mEncoderEglSurface.makeUnCurrent();
                }
            }
        }
    }

    public void addYuvBuffer(int i, @NonNull byte[] bArr) {
        if (this.mInputMode != 0) {
            throw new IllegalStateException("addYuvBuffer is only allowed in buffer input mode");
        } else if (bArr == null || bArr.length != ((this.mWidth * this.mHeight) * 3) / 2) {
            throw new IllegalArgumentException("invalid data");
        } else {
            addYuvBufferInternal(bArr);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.mEmptyBuffers) {
            this.mInputEOS = true;
            this.mEmptyBuffers.notifyAll();
        }
        this.mHandler.postAtFrontOfQueue(new Runnable() { // from class: androidx.heifwriter.HeifEncoder.2
            @Override // java.lang.Runnable
            public void run() {
                HeifEncoder.this.stopInternal();
            }
        });
    }

    @NonNull
    public Surface getInputSurface() {
        if (this.mInputMode == 1) {
            return this.mInputSurface;
        }
        throw new IllegalStateException("getInputSurface is only allowed in surface input mode");
    }

    public void maybeCopyOneTileYUV() {
        boolean z;
        int i;
        while (true) {
            ByteBuffer currentBuffer = getCurrentBuffer();
            if (currentBuffer != null && !this.mCodecInputBuffers.isEmpty()) {
                int i2 = 0;
                int intValue = this.mCodecInputBuffers.remove(0).intValue();
                if (this.mInputIndex % this.mNumTiles == 0 && currentBuffer.remaining() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    Image inputImage = this.mEncoder.getInputImage(intValue);
                    int i3 = this.mGridWidth;
                    int i4 = this.mInputIndex;
                    int i5 = this.mGridCols;
                    int i6 = (i4 % i5) * i3;
                    int i7 = this.mGridHeight;
                    int i8 = ((i4 / i5) % this.mGridRows) * i7;
                    this.mSrcRect.set(i6, i8, i3 + i6, i7 + i8);
                    copyOneTileYUV(currentBuffer, inputImage, this.mWidth, this.mHeight, this.mSrcRect, this.mDstRect);
                }
                MediaCodec mediaCodec = this.mEncoder;
                if (z) {
                    i = 0;
                } else {
                    i = mediaCodec.getInputBuffer(intValue).capacity();
                }
                int i9 = this.mInputIndex;
                this.mInputIndex = i9 + 1;
                long computePresentationTime = computePresentationTime(i9);
                if (z) {
                    i2 = 4;
                }
                mediaCodec.queueInputBuffer(intValue, 0, i, computePresentationTime, i2);
                if (z || this.mInputIndex % this.mNumTiles == 0) {
                    returnEmptyBufferAndNotify(z);
                }
            } else {
                return;
            }
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this) {
            EglWindowSurface eglWindowSurface = this.mEncoderEglSurface;
            if (eglWindowSurface != null) {
                eglWindowSurface.makeCurrent();
                surfaceTexture.updateTexImage();
                surfaceTexture.getTransformMatrix(this.mTmpMatrix);
                if (this.mEOSTracker.updateLastInputAndEncoderTime(surfaceTexture.getTimestamp(), computePresentationTime((this.mInputIndex + this.mNumTiles) - 1))) {
                    copyTilesGL();
                }
                surfaceTexture.releaseTexImage();
                this.mEncoderEglSurface.makeUnCurrent();
            }
        }
    }

    public void setEndOfInputStreamTimestamp(long j) {
        if (this.mInputMode == 1) {
            SurfaceEOSTracker surfaceEOSTracker = this.mEOSTracker;
            if (surfaceEOSTracker != null) {
                surfaceEOSTracker.updateInputEOSTime(j);
                return;
            }
            return;
        }
        throw new IllegalStateException("setEndOfInputStreamTimestamp is only allowed in surface input mode");
    }

    public void start() {
        this.mEncoder.start();
    }

    public void stopAsync() {
        int i = this.mInputMode;
        if (i == 2) {
            this.mEOSTracker.updateInputEOSTime(0);
        } else if (i == 0) {
            addYuvBufferInternal(null);
        }
    }

    public void stopInternal() {
        MediaCodec mediaCodec = this.mEncoder;
        if (mediaCodec != null) {
            mediaCodec.stop();
            this.mEncoder.release();
            this.mEncoder = null;
        }
        synchronized (this.mEmptyBuffers) {
            this.mInputEOS = true;
            this.mEmptyBuffers.notifyAll();
        }
        synchronized (this) {
            EglRectBlt eglRectBlt = this.mRectBlt;
            if (eglRectBlt != null) {
                eglRectBlt.release(false);
                this.mRectBlt = null;
            }
            EglWindowSurface eglWindowSurface = this.mEncoderEglSurface;
            if (eglWindowSurface != null) {
                eglWindowSurface.release();
                this.mEncoderEglSurface = null;
            }
            SurfaceTexture surfaceTexture = this.mInputTexture;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                this.mInputTexture = null;
            }
        }
    }
}
