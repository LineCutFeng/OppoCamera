package com.ai.aiboost;

import android.graphics.Bitmap;
import android.util.Log;
import com.ai.aiboost.AiBoostInterface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public class AiBoostWrapperNew {

    /* renamed from: a  reason: collision with root package name */
    public long f451a;
    public final int b;
    public final int c;
    public ByteBuffer[] d;
    public ByteBuffer[] e;

    static {
        try {
            System.loadLibrary("aiboost_new_jni");
        } catch (UnsatisfiedLinkError unused) {
            Log.e("AiBoostWrapper", "UnsatisfiedLinkError aiboost_new_jni library not found");
        }
    }

    public AiBoostWrapperNew(ByteBuffer byteBuffer, Object obj, AiBoostInterface.a aVar) {
        this.f451a = 0;
        this.b = 0;
        this.c = 0;
        try {
            long nativeAiBoostInterpreter = nativeAiBoostInterpreter();
            this.f451a = nativeAiBoostInterpreter;
            nativeSetModelBuffer(nativeAiBoostInterpreter, byteBuffer, false);
            nativeSetModelDevice(this.f451a, aVar.b.toString(), aVar.f450a);
            nativeSetAdspLibraryPath(this.f451a, aVar.d, aVar.c.getValue());
            nativeSetHTPCache(this.f451a, aVar.f);
            nativeSetNNAPIAccelerator(this.f451a, aVar.e);
            nativeSetGPUCommandQueueCounts(this.f451a, 0);
            nativeSetGPUCommandQueueInterval(this.f451a, 0);
            if (nativeModelCreate(this.f451a, obj, ((int[][]) obj).length)) {
                this.b = getInputNum(this.f451a);
                this.c = getOutputNum(this.f451a);
                b();
                return;
            }
            nativeDelete(this.f451a);
            this.f451a = 0;
            Log.e("AiBoostWrapper", "Model Create Fail");
        } catch (Exception unused) {
            while (true) {
                Log.e("AiBoostWrapper", "AiBoost Build Fail");
                return;
            }
        }
    }

    private static native int getInputNum(long j);

    private static native String[] getOutputNames(long j);

    private static native int getOutputNum(long j);

    private static native float getOutputQuantizationScale(long j, int i, String str);

    private static native int getOutputQuantizationZeroPoint(long j, int i, String str);

    private static native int getRGBValuesFromBitmap(Bitmap bitmap, ByteBuffer byteBuffer);

    private static native ByteBuffer getTensorBuffer(long j, int i, String str);

    private static native int getTensorDtype(long j, int i, String str);

    private static native int getTensorNumBytes(long j, int i, String str);

    private static native int[] getTensorShape(long j, int i, String str);

    private static native boolean nativeAdjustQcomCdspPowerLevel(long j, int i);

    private static native long nativeAiBoostInterpreter();

    private static native long nativeCreate(Object obj, Object obj2, int i, String str, int i2);

    private static native void nativeDelete(long j);

    private static native boolean nativeModelCreate(long j, Object obj, int i);

    private static native void nativeRun(long j);

    private static native boolean nativeSetAdspLibraryPath(long j, String str, int i);

    private static native boolean nativeSetGPUCommandQueueCounts(long j, int i);

    private static native boolean nativeSetGPUCommandQueueInterval(long j, int i);

    private static native boolean nativeSetHTPCache(long j, String str);

    private static native void nativeSetModelBuffer(long j, Object obj, boolean z);

    private static native void nativeSetModelDevice(long j, String str, int i);

    private static native void nativeSetModelType(long j, int i);

    private static native boolean nativeSetNNAPIAccelerator(long j, String str);

    private static native boolean nativeSetQcomCdspPowerSaveMode(long j);

    public final void a() {
        long j = this.f451a;
        if (j != 0) {
            nativeDelete(j);
            this.f451a = 0;
        }
    }

    public final void b() {
        int i = this.b;
        this.d = new ByteBuffer[i];
        int i2 = this.c;
        this.e = new ByteBuffer[i2];
        for (int i3 = 0; i3 < i; i3++) {
            this.d[i3] = getTensorBuffer(this.f451a, i3, "i").order(ByteOrder.nativeOrder());
            this.d[i3].rewind();
        }
        for (int i4 = 0; i4 < i2; i4++) {
            this.e[i4] = getTensorBuffer(this.f451a, i4, "o").order(ByteOrder.nativeOrder());
            this.e[i4].rewind();
        }
    }

    public final void c() {
        System.nanoTime();
        nativeRun(this.f451a);
        System.nanoTime();
    }
}
