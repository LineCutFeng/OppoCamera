package com.oplus.vfxsdk.naive.coe.engine;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes4.dex */
public class Mesh extends NativeObject {

    /* renamed from: a  reason: collision with root package name */
    public static final ByteBuffer f16225a;

    static {
        ByteBuffer order = ByteBuffer.allocateDirect(1024).order(ByteOrder.nativeOrder());
        f16225a = order;
        float[] fArr = {-1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f};
        float[] fArr2 = {0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f};
        float[] fArr3 = {0.0f, 0.0f, 1.0f};
        int[] iArr = {0, 0, 0, 1, 1, 0, 2, 2, 0, 2, 2, 0, 3, 3, 0, 0, 0, 0};
        order.limit(1024);
        order.putInt(4);
        for (int i = 0; i < 12; i++) {
            f16225a.putFloat(fArr[i]);
        }
        f16225a.putInt(4);
        for (int i2 = 0; i2 < 8; i2++) {
            f16225a.putFloat(fArr2[i2]);
        }
        f16225a.putInt(1);
        for (int i3 = 0; i3 < 3; i3++) {
            f16225a.putFloat(fArr3[i3]);
        }
        f16225a.putInt(2);
        for (int i4 = 0; i4 < 18; i4++) {
            f16225a.putInt(iArr[i4]);
        }
        f16225a.flip();
    }

    public Mesh(NativeEngine nativeEngine, ByteBuffer byteBuffer) {
        if (nativeEngine != null) {
            synchronized (nativeEngine.mLock) {
                this.mEngine = nativeEngine;
                if (nativeEngine.CheckHandle()) {
                    this.mNativeHandle = nativeInit(this.mEngine.mNativeHandle, byteBuffer);
                }
                this.mEngine.setNativeObjectLocked(this);
            }
        }
    }

    private static native long nativeInit(long j, ByteBuffer byteBuffer);

    private static native void nativeUpdateMesh(long j, ByteBuffer byteBuffer);

    public final void updateMesh(ByteBuffer byteBuffer) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeUpdateMesh(j, byteBuffer);
            }
        }
    }
}
