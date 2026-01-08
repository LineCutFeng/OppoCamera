package com.meicam.themehelper;

import android.content.Context;
import android.util.Log;
import com.meicam.effect.sdk.NvsEffect;
import com.meicam.effect.sdk.NvsEffectRenderCore;
import com.meicam.effect.sdk.NvsEffectSdkContext;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsVideoFrameInfo;
import com.meicam.sdk.NvsVideoResolution;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;

/* loaded from: classes6.dex */
public class NvsEffectSdkManager {
    private static final String TAG = "EffectSdkManager";
    private boolean enableLog;
    private final HashMap<EGLContext, NvsEffectSdk> mEffectSdkMap;
    private NvsEffectSdkContext mNvsEffectSdkContext;

    /* loaded from: classes6.dex */
    public static final class Holder {
        private static final NvsEffectSdkManager INSTANCE = new NvsEffectSdkManager();

        private Holder() {
        }
    }

    /* loaded from: classes6.dex */
    public static class NvsEffectSdk {
        public static final int ERROR_CODE_NO_CORE = 110;
        private String bindEglContext;
        private final Object mCoreObject;
        private int mInitCount;
        private NvsEffectSdkContext mNvsEffectSdkContext;
        private NvsEffectRenderCore mRenderCore;
        private int mRenderCoreFlag;
        private boolean mRenderCoreHadInit;
        private String uuid;

        /* access modifiers changed from: private */
        public void bindTagInfoForTest(String str) {
            this.uuid = UUID.randomUUID().toString();
            this.bindEglContext = str;
        }

        private void checkRenderCoreInit() {
            if (!this.mRenderCoreHadInit) {
                this.mRenderCoreHadInit = this.mRenderCore.initialize(this.mRenderCoreFlag);
                if (Holder.INSTANCE.enableLog) {
                    Log.d(NvsEffectSdkManager.TAG, "checkRenderCoreInit success=" + this.mRenderCoreHadInit + ",sdkInfo=" + getLogString());
                }
            }
        }

        /* access modifiers changed from: private */
        public void clearResource() {
            NvsEffectRenderCore nvsEffectRenderCore = this.mRenderCore;
            if (nvsEffectRenderCore != null) {
                nvsEffectRenderCore.clearCacheResources();
                this.mRenderCore.cleanUp();
            }
            this.mNvsEffectSdkContext = null;
            this.mRenderCoreHadInit = false;
            this.mRenderCoreFlag = 0;
            this.mRenderCore = null;
        }

        /* access modifiers changed from: private */
        public String getLogString() {
            return "tN=" + Thread.currentThread().getName() + ",tId=" + Thread.currentThread().getId() + ",id=" + this.uuid + ",egl=" + this.bindEglContext;
        }

        /* access modifiers changed from: private */
        public void open(int i) {
            synchronized (this.mCoreObject) {
                boolean z = false;
                if (this.mInitCount < 0) {
                    this.mInitCount = 0;
                }
                if (Holder.INSTANCE.enableLog) {
                    StringBuilder sb = new StringBuilder("Open count=");
                    sb.append(this.mInitCount);
                    sb.append(",renderReady=");
                    if (this.mRenderCore != null) {
                        z = true;
                    }
                    sb.append(z);
                    sb.append(getLogString());
                    Log.d(NvsEffectSdkManager.TAG, sb.toString());
                }
                if (this.mRenderCore == null) {
                    this.mRenderCore = this.mNvsEffectSdkContext.createEffectRenderCore();
                    this.mRenderCoreFlag = i;
                }
                this.mInitCount++;
            }
        }

        /* access modifiers changed from: private */
        public void resetInitCount() {
            this.mInitCount = 0;
        }

        public void close() {
            synchronized (this.mCoreObject) {
                this.mInitCount--;
                if (Holder.INSTANCE.enableLog) {
                    Log.d(NvsEffectSdkManager.TAG, "Close count=" + this.mInitCount + ",eglContext=" + Holder.INSTANCE.currentEglContext() + ",sdkInfo=" + getLogString());
                }
                if (this.mInitCount <= 0) {
                    clearResource();
                    resetInitCount();
                    Holder.INSTANCE.checkCloseEffectSdk();
                }
            }
        }

        public NvsEffect createVideoEffect(String str, NvsRational nvsRational, boolean z) {
            NvsEffect createVideoEffect;
            synchronized (this.mCoreObject) {
                createVideoEffect = Holder.INSTANCE.createVideoEffect(str, nvsRational, z);
            }
            return createVideoEffect;
        }

        public void releaseEffect(NvsEffect nvsEffect) {
            synchronized (this.mCoreObject) {
                if (nvsEffect != null) {
                    NvsEffectRenderCore nvsEffectRenderCore = this.mRenderCore;
                    if (nvsEffectRenderCore != null) {
                        nvsEffectRenderCore.clearEffectResources(nvsEffect);
                        nvsEffect.release();
                        if (Holder.INSTANCE.enableLog) {
                            Log.d(NvsEffectSdkManager.TAG, "releaseEffect=" + nvsEffect + ",eglContext=" + Holder.INSTANCE.currentEglContext() + ",sdkInfo=" + getLogString());
                        }
                    }
                }
            }
        }

        public void releaseEffects(NvsEffect[] nvsEffectArr) {
            synchronized (this.mCoreObject) {
                if (nvsEffectArr != null) {
                    if (nvsEffectArr.length > 0 && this.mRenderCore != null) {
                        for (NvsEffect nvsEffect : nvsEffectArr) {
                            this.mRenderCore.clearEffectResources(nvsEffect);
                            nvsEffect.release();
                        }
                        if (Holder.INSTANCE.enableLog) {
                            Log.d(NvsEffectSdkManager.TAG, "releaseEffects=" + nvsEffectArr[0] + ",eglContext=" + Holder.INSTANCE.currentEglContext() + ",sdkInfo=" + getLogString());
                        }
                    }
                }
            }
        }

        public int renderEffect(NvsEffect nvsEffect, int i, NvsVideoResolution nvsVideoResolution, int i2, long j, int i3) {
            int i4;
            synchronized (this.mCoreObject) {
                if (this.mRenderCore != null) {
                    checkRenderCoreInit();
                    i4 = this.mRenderCore.renderEffect(nvsEffect, i, nvsVideoResolution, i2, j, i3);
                } else {
                    i4 = 110;
                }
            }
            if (Holder.INSTANCE.enableLog && i4 < 0) {
                Log.e(NvsEffectSdkManager.TAG, "renderEffect1 eglContext=" + Holder.INSTANCE.currentEglContext() + ",sdkInfo=" + getLogString());
            }
            return i4;
        }

        public int renderEffects(NvsEffect[] nvsEffectArr, int i, ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, int i2, NvsVideoResolution nvsVideoResolution, int i3, long j, int i4) {
            int i5;
            synchronized (this.mCoreObject) {
                if (this.mRenderCore != null) {
                    checkRenderCoreInit();
                    i5 = this.mRenderCore.renderEffects(nvsEffectArr, i, byteBuffer, nvsVideoFrameInfo, i2, nvsVideoResolution, i3, j, i4);
                } else {
                    i5 = 110;
                }
            }
            if (Holder.INSTANCE.enableLog && i5 < 0) {
                Log.e(NvsEffectSdkManager.TAG, "renderEffect4 eglContext=" + Holder.INSTANCE.currentEglContext() + ",sdkInfo=" + getLogString());
            }
            return i5;
        }

        private NvsEffectSdk(NvsEffectSdkContext nvsEffectSdkContext) {
            this.mCoreObject = new Object();
            this.mNvsEffectSdkContext = nvsEffectSdkContext;
        }

        public void releaseEffects(List<NvsEffect> list) {
            synchronized (this.mCoreObject) {
                if (list != null) {
                    if (this.mRenderCore != null) {
                        for (NvsEffect nvsEffect : list) {
                            this.mRenderCore.clearEffectResources(nvsEffect);
                            nvsEffect.release();
                        }
                        if (Holder.INSTANCE.enableLog) {
                            Log.d(NvsEffectSdkManager.TAG, "releaseEffects2=" + list.get(0) + ",eglContext=" + Holder.INSTANCE.currentEglContext() + ",sdkInfo=" + getLogString());
                        }
                    }
                }
            }
        }

        public int renderEffect(NvsEffect nvsEffect, int i, byte[] bArr, NvsVideoFrameInfo nvsVideoFrameInfo, int i2, NvsVideoResolution nvsVideoResolution, int i3, long j, int i4) {
            int i5;
            synchronized (this.mCoreObject) {
                if (this.mRenderCore != null) {
                    checkRenderCoreInit();
                    i5 = this.mRenderCore.renderEffect(nvsEffect, i, bArr, nvsVideoFrameInfo, i2, nvsVideoResolution, i3, j, i4);
                } else {
                    i5 = 110;
                }
            }
            if (Holder.INSTANCE.enableLog && i5 < 0) {
                Log.e(NvsEffectSdkManager.TAG, "renderEffect2 eglContext=" + Holder.INSTANCE.currentEglContext() + ",sdkInfo=" + getLogString());
            }
            return i5;
        }

        public ByteBuffer renderEffects(NvsEffect[] nvsEffectArr, byte[] bArr, NvsVideoFrameInfo nvsVideoFrameInfo, int i, int i2, boolean z, long j, int i3) {
            ByteBuffer byteBuffer;
            synchronized (this.mCoreObject) {
                if (this.mRenderCore != null) {
                    checkRenderCoreInit();
                    byteBuffer = this.mRenderCore.renderEffects(nvsEffectArr, bArr, nvsVideoFrameInfo, i, i2, z, j, i3);
                } else {
                    byteBuffer = null;
                }
            }
            if (Holder.INSTANCE.enableLog && byteBuffer == null) {
                Log.e(NvsEffectSdkManager.TAG, "renderEffect5 eglContext=" + Holder.INSTANCE.currentEglContext() + ",sdkInfo=" + getLogString());
            }
            return byteBuffer;
        }

        public int renderEffect(NvsEffect nvsEffect, int i, ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, int i2, NvsVideoResolution nvsVideoResolution, int i3, long j, int i4) {
            int i5;
            synchronized (this.mCoreObject) {
                if (this.mRenderCore != null) {
                    checkRenderCoreInit();
                    i5 = this.mRenderCore.renderEffect(nvsEffect, i, byteBuffer, nvsVideoFrameInfo, i2, nvsVideoResolution, i3, j, i4);
                } else {
                    i5 = 110;
                }
            }
            if (Holder.INSTANCE.enableLog && i5 < 0) {
                Log.e(NvsEffectSdkManager.TAG, "renderEffect3 eglContext=" + Holder.INSTANCE.currentEglContext() + ",sdkInfo=" + getLogString());
            }
            return i5;
        }

        public int renderEffects(NvsEffect[] nvsEffectArr, NvsEffectRenderCore.GPUTexture gPUTexture, ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, int i, NvsEffectRenderCore.GPUTexture gPUTexture2, long j, int i2) {
            int i3;
            synchronized (this.mCoreObject) {
                if (this.mRenderCore != null) {
                    checkRenderCoreInit();
                    i3 = this.mRenderCore.renderEffects(nvsEffectArr, gPUTexture, byteBuffer, nvsVideoFrameInfo, i, gPUTexture2, j, i2);
                } else {
                    i3 = 110;
                }
            }
            if (Holder.INSTANCE.enableLog && i3 < 0) {
                Log.e(NvsEffectSdkManager.TAG, "renderEffect6 eglContext=" + Holder.INSTANCE.currentEglContext() + ",sdkInfo=" + getLogString());
            }
            return i3;
        }

        public ByteBuffer renderEffect(NvsEffect nvsEffect, byte[] bArr, NvsVideoFrameInfo nvsVideoFrameInfo, int i, int i2, boolean z, long j, int i3) {
            ByteBuffer byteBuffer;
            synchronized (this.mCoreObject) {
                if (this.mRenderCore != null) {
                    checkRenderCoreInit();
                    byteBuffer = this.mRenderCore.renderEffect(nvsEffect, bArr, nvsVideoFrameInfo, i, i2, z, j, i3);
                } else {
                    byteBuffer = null;
                }
            }
            if (Holder.INSTANCE.enableLog && byteBuffer == null) {
                Log.e(NvsEffectSdkManager.TAG, "renderEffect6 eglContext=" + Holder.INSTANCE.currentEglContext() + ",sdkInfo=" + getLogString());
            }
            return null;
        }
    }

    /* access modifiers changed from: private */
    public synchronized void checkCloseEffectSdk() {
        boolean z;
        EGLContext currentEglContext = currentEglContext();
        NvsEffectSdk remove = this.mEffectSdkMap.remove(currentEglContext);
        if (this.enableLog) {
            StringBuilder sb = new StringBuilder("checkCloseEffectSdk size=");
            sb.append(this.mEffectSdkMap.size());
            sb.append(",eglContext=");
            sb.append(currentEglContext);
            sb.append(",removeSuccess=");
            if (remove != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            Log.d(TAG, sb.toString());
        }
        if (this.mEffectSdkMap.isEmpty()) {
            NvsEffectSdkContext.close();
            this.mNvsEffectSdkContext = null;
        }
    }

    public static void closeSdkAnyway() {
        Holder.INSTANCE.destroyAnyway();
    }

    /* access modifiers changed from: private */
    public EGLContext currentEglContext() {
        return ((EGL10) EGLContext.getEGL()).eglGetCurrentContext();
    }

    public static void enableLog(boolean z) {
        Holder.INSTANCE.enableLog = z;
    }

    private synchronized NvsEffectSdk obtainEffectSdk(Context context, String str, int i, int i2) {
        NvsEffectSdk nvsEffectSdk;
        EGLContext currentEglContext = currentEglContext();
        nvsEffectSdk = this.mEffectSdkMap.get(currentEglContext);
        if (this.mNvsEffectSdkContext == null) {
            NvsEffectSdkContext init = NvsEffectSdkContext.init(context, str, i);
            this.mNvsEffectSdkContext = init;
            if (init == null) {
                Log.e(TAG, "The NvsEffectSdkContext is null!");
            }
        }
        if (nvsEffectSdk == null) {
            nvsEffectSdk = new NvsEffectSdk(this.mNvsEffectSdkContext);
            nvsEffectSdk.bindTagInfoForTest(currentEglContext.toString());
            nvsEffectSdk.open(i2);
            this.mEffectSdkMap.put(currentEglContext, nvsEffectSdk);
            if (this.enableLog) {
                Log.d(TAG, "obtainSdk,Add new sdk success!");
            }
        } else if (nvsEffectSdk.mNvsEffectSdkContext != this.mNvsEffectSdkContext) {
            nvsEffectSdk.clearResource();
            nvsEffectSdk.resetInitCount();
            nvsEffectSdk.bindTagInfoForTest(currentEglContext.toString());
            nvsEffectSdk.open(i2);
            nvsEffectSdk.mNvsEffectSdkContext = this.mNvsEffectSdkContext;
            Log.e(TAG, "obtainSdk,Something is wrong,attempt to correct!");
        } else {
            nvsEffectSdk.open(i2);
            if (this.enableLog) {
                Log.d(TAG, "obtainSdk,Open sdk success!");
            }
        }
        if (this.enableLog) {
            Log.d(TAG, "obtainSdk,sdk size=" + this.mEffectSdkMap.size() + ",eglContext=" + currentEglContext + ",sdkInfo=" + nvsEffectSdk.getLogString());
        }
        return nvsEffectSdk;
    }

    public static NvsEffectSdk obtainSdk(Context context, String str, int i, int i2) {
        return Holder.INSTANCE.obtainEffectSdk(context, str, i, i2);
    }

    public synchronized NvsEffect createVideoEffect(String str, NvsRational nvsRational, boolean z) {
        NvsEffectSdkContext nvsEffectSdkContext = this.mNvsEffectSdkContext;
        if (nvsEffectSdkContext == null) {
            return null;
        }
        return nvsEffectSdkContext.createVideoEffect(str, nvsRational, z);
    }

    public synchronized void destroyAnyway() {
        if (this.enableLog) {
            Log.d(TAG, "destroyAnyway size=" + this.mEffectSdkMap.size() + ",tN=" + Thread.currentThread().getName() + ",tId=" + Thread.currentThread().getId());
        }
        this.mEffectSdkMap.clear();
        NvsEffectSdkContext.close();
        this.mNvsEffectSdkContext = null;
    }

    private NvsEffectSdkManager() {
        this.enableLog = false;
        this.mEffectSdkMap = new HashMap<>();
    }
}
