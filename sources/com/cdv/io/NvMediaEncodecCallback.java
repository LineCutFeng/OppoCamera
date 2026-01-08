package com.cdv.io;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import com.oplus.aiunit.vision.zr2;
import java.nio.ByteBuffer;

/* loaded from: classes5.dex */
public class NvMediaEncodecCallback {
    private static final String TAG = "NvMediaEncodecCallback";
    private HandlerThread mCallbackThread = null;
    private long m_contextInterface;

    public NvMediaEncodecCallback(long j) {
        this.m_contextInterface = j;
    }

    private void closeCallbackThread() {
        HandlerThread handlerThread = this.mCallbackThread;
        if (handlerThread != null) {
            if (handlerThread.isAlive()) {
                this.mCallbackThread.quitSafely();
            }
            try {
                this.mCallbackThread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            this.mCallbackThread = null;
        }
    }

    /* access modifiers changed from: private */
    public static native void nativeOnError(long j, int i);

    /* access modifiers changed from: private */
    public static native void nativeOnOutputBufferAvailable(long j, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo);

    /* access modifiers changed from: private */
    public static native void nativeOnOutputFormatChanged(long j, MediaFormat mediaFormat);

    public void cleanUp() {
        closeCallbackThread();
    }

    public boolean setCallbackToCodec(MediaCodec mediaCodec) {
        if (mediaCodec == null) {
            return false;
        }
        if (this.mCallbackThread == null) {
            HandlerThread handlerThread = new HandlerThread("callback handler");
            this.mCallbackThread = handlerThread;
            handlerThread.start();
        }
        Looper looper = this.mCallbackThread.getLooper();
        if (looper == null) {
            closeCallbackThread();
            Log.e(TAG, "Failed to getLooper of the background thread!");
            return false;
        }
        mediaCodec.setCallback(new MediaCodec.Callback() { // from class: com.cdv.io.NvMediaEncodecCallback.1
            @Override // android.media.MediaCodec.Callback
            public void onError(MediaCodec mediaCodec2, MediaCodec.CodecException codecException) {
                int i;
                if (NvMediaEncodecCallback.this.m_contextInterface != 0) {
                    if (codecException != null) {
                        i = codecException.getErrorCode();
                    } else {
                        i = -1;
                    }
                    zr2.c("onErrorCode:", i, NvMediaEncodecCallback.TAG);
                    NvMediaEncodecCallback.nativeOnError(NvMediaEncodecCallback.this.m_contextInterface, i);
                }
            }

            @Override // android.media.MediaCodec.Callback
            public void onInputBufferAvailable(MediaCodec mediaCodec2, int i) {
                Log.d(NvMediaEncodecCallback.TAG, "onInputBufferAvailable");
            }

            @Override // android.media.MediaCodec.Callback
            public void onOutputBufferAvailable(MediaCodec mediaCodec2, int i, MediaCodec.BufferInfo bufferInfo) {
                if (NvMediaEncodecCallback.this.m_contextInterface != 0 && bufferInfo != null) {
                    try {
                        NvMediaEncodecCallback.nativeOnOutputBufferAvailable(NvMediaEncodecCallback.this.m_contextInterface, mediaCodec2.getOutputBuffer(i), bufferInfo);
                        mediaCodec2.releaseOutputBuffer(i, false);
                    } catch (Exception e) {
                        Log.e(NvMediaEncodecCallback.TAG, "MediaCodec.releaseOutputBuffer failed!");
                        e.printStackTrace();
                    }
                }
            }

            @Override // android.media.MediaCodec.Callback
            public void onOutputFormatChanged(MediaCodec mediaCodec2, MediaFormat mediaFormat) {
                if (NvMediaEncodecCallback.this.m_contextInterface != 0) {
                    Log.d(NvMediaEncodecCallback.TAG, "onOutputFormatChanged");
                    NvMediaEncodecCallback.nativeOnOutputFormatChanged(NvMediaEncodecCallback.this.m_contextInterface, mediaFormat);
                }
            }
        }, new Handler(looper));
        return true;
    }
}
