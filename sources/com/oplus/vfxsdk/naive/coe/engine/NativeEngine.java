package com.oplus.vfxsdk.naive.coe.engine;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.hardware.SensorEvent;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.cfj;
import com.oplus.vfxsdk.naive.coe.api.ITask;
import com.oplus.vfxsdk.naive.coe.api.TaskOptions;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

@Keep
/* loaded from: classes4.dex */
public class NativeEngine extends NativeObject {
    private static final String TAG = "VFX:NativeEngine";
    final ArrayList<NativeObject> mRetainedObjects = new ArrayList<>();
    final cfj mScene = new cfj();

    public NativeEngine(int i) {
        super(0);
        synchronized (this.mLock) {
            this.mNativeHandle = nativeCreate(i);
            this.mEngine = this;
        }
    }

    @Deprecated
    public static void enableRenderObject(long j, RenderPass renderPass, boolean z) {
        nativeEnableRenderObject(j, renderPass, z);
    }

    @Deprecated
    public static long[] getRenderObjects(long j, String str) {
        return nativeGetRenderObjects(j, str);
    }

    private static native void nativeAddCallback(long j, NativeCallback nativeCallback);

    private static native void nativeAddPass(long j, Material material, Pass pass);

    private static native void nativeAttachAssetManager(long j, AssetManager assetManager);

    private static native void nativeAttachClassLoader(long j, ClassLoader classLoader);

    private static native boolean nativeBind(long j, boolean z);

    private static native long nativeCreate(int i);

    private static native long nativeCreateEffect(long j, String str);

    private static native long nativeCreateEmitter(long j, String str);

    private static native long nativeCreateMaterial(long j);

    private static native long nativeCreateMesh(long j, ByteBuffer byteBuffer);

    private static native long nativeCreatePass(long j, String str, String str2, boolean z, int i, RenderStateInfo renderStateInfo);

    private static native long nativeCreatePostProcessor(long j);

    private static native long nativeCreateRenderObject(long j, String str, String str2, int i, boolean z, ByteBuffer byteBuffer, int i2, int i3);

    private static native long nativeCreateRenderTexture(long j, TexCreateInfo[] texCreateInfoArr);

    private static native long nativeCreateRenderer(long j, int i, boolean z);

    private static native long nativeCreateTexture1(long j, TexCreateInfo texCreateInfo);

    private static native long nativeCreateTransform(long j, float[] fArr);

    private static native long nativeCreateWindowSurface(long j, Surface surface);

    private static native void nativeDestroyEngine(long j);

    private static native void nativeEnableBlend(long j, RenderPass renderPass, boolean z, int i, int i2);

    private static native void nativeEnableRenderObject(long j, RenderPass renderPass, boolean z);

    private static native void nativeEnableSensor(long j, int i, boolean z);

    private static native long[] nativeGetRenderObjects(long j, String str);

    private static native int nativeGetVRSLevel(long j);

    private static native void nativeInitEngine(long j, String[] strArr);

    private static native boolean nativeIsVRSSupported(long j);

    private static native void nativeOnAnimEnd(long j, int i, String str);

    private static native void nativeOnAnimStart(long j, int i, String str);

    private static native void nativePostDraw(long j);

    private static native void nativePostTask(long j, ITask iTask, TaskOptions taskOptions);

    private static native void nativeProcessFrame(long j, double d);

    private static native void nativeReleaseObject(long j, long j2);

    private static native void nativeRemoveCallbacks(long j);

    private static native void nativeResetScene(long j);

    private static native void nativeSendMessage(long j, Message message);

    private static native void nativeSensorEvent(long j, SensorEvent sensorEvent);

    private static native void nativeSetAnimListenedList(long j, String[] strArr);

    private static native void nativeSetBitmap(long j, Bitmap bitmap, String str);

    private static native long nativeSetCOEEngineLocked(long j);

    private static native void nativeSetCOEEngineUnlocked(long j, long j2);

    private static native void nativeSetDeviceOrientation(long j, int i);

    private static native void nativeSetFPS(long j, int i);

    private static native void nativeSetMaterial(long j, NativeRenderer nativeRenderer, Material material);

    private static native void nativeSetMesh(long j, NativeRenderer nativeRenderer, Mesh mesh);

    private static native void nativeSetProperty(long j, Material material, int i, String str, Object[] objArr);

    private static native void nativeSetRenderTexture(long j, Pass pass, RenderTexture renderTexture);

    private static native void nativeSetRenderThreadName(long j, String str);

    private static native void nativeSetRotateMode(long j, int i);

    private static native void nativeSetSceneOutputRtSize(long j, int i, int i2);

    private static native void nativeSetScreenSize(long j, int i, int i2);

    private static native void nativeSetSortingOrder(long j, RenderPass renderPass, int i, int i2);

    private static native void nativeSetSurface(long j, Surface surface);

    private static native void nativeSetVRSLevel(long j, int i);

    private static native void nativeSetViewport(long j, int i, int i2);

    private static native void nativeStartEngine(long j);

    private static native void nativeStopEngine(long j);

    private static native void nativeTouchEvent(long j, int i, float f, float f2);

    private static native boolean nativeUnbind(long j);

    public void addCallback(NativeCallback nativeCallback) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeAddCallback(j, nativeCallback);
            }
        }
    }

    public void addPass(Material material, Pass pass) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeAddPass(j, material, pass);
            }
        }
    }

    public void attachAssetManager(AssetManager assetManager) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeAttachAssetManager(j, assetManager);
            }
        }
    }

    public void attachClassLoader(ClassLoader classLoader) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeAttachClassLoader(j, classLoader);
            }
        }
    }

    public boolean bind(boolean z) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j == 0) {
                return false;
            }
            return nativeBind(j, z);
        }
    }

    public void bindScene() {
        synchronized (this.mLock) {
            this.mScene.c.set("StartLoading");
        }
    }

    public long createMaterial() {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j == 0) {
                return 0;
            }
            return nativeCreateMaterial(j);
        }
    }

    public long createMesh(ByteBuffer byteBuffer) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j == 0) {
                return 0;
            }
            return nativeCreateMesh(j, byteBuffer);
        }
    }

    public long createParticleEffect(String str) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j == 0) {
                return 0;
            }
            return nativeCreateEffect(j, str);
        }
    }

    public long createParticleEmitter(String str) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j == 0) {
                return 0;
            }
            return nativeCreateEmitter(j, str);
        }
    }

    public long createPass(String str, String str2, boolean z, int i, RenderStateInfo renderStateInfo) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j == 0) {
                return 0;
            }
            return nativeCreatePass(j, str, str2, z, i, renderStateInfo);
        }
    }

    public long createPostProcessor() {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j == 0) {
                return 0;
            }
            return nativeCreatePostProcessor(j);
        }
    }

    @Deprecated
    public long createRenderObject(String str, String str2, int i, boolean z, ByteBuffer byteBuffer, int i2, int i3) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j == 0) {
                return 0;
            }
            return nativeCreateRenderObject(j, str, str2, i, z, byteBuffer, i2, i3);
        }
    }

    public long createRenderTexture(TexCreateInfo[] texCreateInfoArr) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j == 0) {
                return 0;
            }
            return nativeCreateRenderTexture(j, texCreateInfoArr);
        }
    }

    public long createRenderer(int i) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j == 0) {
                return 0;
            }
            return nativeCreateRenderer(j, i, false);
        }
    }

    public long createSurfaceRenderTexture(Surface surface) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j == 0) {
                return 0;
            }
            return nativeCreateWindowSurface(j, surface);
        }
    }

    public long createTexture1(TexCreateInfo texCreateInfo) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j == 0) {
                return 0;
            }
            return nativeCreateTexture1(j, texCreateInfo);
        }
    }

    public long createTransform() {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j == 0) {
                return 0;
            }
            return nativeCreateTransform(j, null);
        }
    }

    public void destroyEngine() {
        this.mScene.a();
        releaseNativeObjects();
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeDestroyEngine(j);
                this.mNativeHandle = 0;
            }
        }
    }

    public void enableSensor(int i, boolean z) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeEnableSensor(j, i, z);
            }
        }
    }

    public int getVRSLevel() {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j == 0) {
                return 0;
            }
            return nativeGetVRSLevel(j);
        }
    }

    public void initEngine(String[] strArr) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeInitEngine(j, strArr);
            }
        }
    }

    public boolean isSceneInBinding() {
        boolean z;
        synchronized (this.mLock) {
            if (this.mScene.c.get() == "StartLoading") {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public boolean isVRSSupported() {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j == 0) {
                return false;
            }
            return nativeIsVRSSupported(j);
        }
    }

    @SafeVarargs
    public final <T> void javaSetProperty(Material material, int i, String str, T... tArr) {
        setProperty(material, i, str, tArr);
    }

    public void onAnimEnd(int i, String str) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeOnAnimEnd(j, i, str);
            }
        }
    }

    public void onAnimStart(int i, String str) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeOnAnimStart(j, i, str);
            }
        }
    }

    public void postDraw() {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativePostDraw(j);
            }
        }
    }

    public void postTask(ITask iTask, TaskOptions taskOptions) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (!(j == 0 || iTask == null)) {
                nativePostTask(j, iTask, taskOptions);
            }
        }
    }

    public void processFrame(double d) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeProcessFrame(j, d);
            }
        }
    }

    public void releaseNativeObjects() {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                long nativeSetCOEEngineLocked = nativeSetCOEEngineLocked(j);
                Iterator<NativeObject> it = this.mRetainedObjects.iterator();
                while (it.hasNext()) {
                    it.next().release();
                }
                nativeSetCOEEngineUnlocked(this.mNativeHandle, nativeSetCOEEngineLocked);
                this.mRetainedObjects.clear();
            }
        }
    }

    public void releaseObject(long j) {
        synchronized (this.mLock) {
            long j2 = this.mNativeHandle;
            if (!(j2 == 0 || j == 0)) {
                nativeReleaseObject(j2, j);
            }
        }
    }

    public void removeCallbacks() {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeRemoveCallbacks(j);
            }
        }
    }

    public void resetScene() {
        synchronized (this.mLock) {
            this.mScene.a();
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeResetScene(j);
            }
        }
    }

    public void sendMessage(Message message) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSendMessage(j, message);
            }
        }
    }

    public void sensorEvent(SensorEvent sensorEvent) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSensorEvent(j, sensorEvent);
            }
        }
    }

    public void setAnimListenedList(String[] strArr) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetAnimListenedList(j, strArr);
            }
        }
    }

    public void setBitmap(Bitmap bitmap, String str) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetBitmap(j, bitmap, str);
            }
        }
    }

    public void setDeviceOrientation(int i) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetDeviceOrientation(j, i);
            }
        }
    }

    public void setFPS(int i) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetFPS(j, i);
            }
        }
    }

    public void setMaterial(NativeRenderer nativeRenderer, Material material) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetMaterial(j, nativeRenderer, material);
            }
        }
    }

    public void setMesh(NativeRenderer nativeRenderer, Mesh mesh) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetMesh(j, nativeRenderer, mesh);
            }
        }
    }

    public void setNativeObjectLocked(NativeObject nativeObject) {
        boolean z;
        synchronized (this.mLock) {
            if (this.mScene.c.get() == "StartLoading") {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                cfj cfj = this.mScene;
                cfj.getClass();
                synchronized (cfj.b) {
                    cfj.f2775a.add(nativeObject);
                }
            } else {
                this.mRetainedObjects.add(nativeObject);
            }
        }
    }

    public void setProperty(Material material, int i, String str, Object[] objArr) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetProperty(j, material, i, str, objArr);
            }
        }
    }

    public void setRenderTexture(Pass pass, RenderTexture renderTexture) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetRenderTexture(j, pass, renderTexture);
            }
        }
    }

    public void setRenderThreadName(String str) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetRenderThreadName(j, str);
            }
        }
    }

    public void setRotateMode(int i) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetRotateMode(j, i);
            }
        }
    }

    public void setSceneOutputRtSize(int i, int i2) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetSceneOutputRtSize(j, i, i2);
            }
        }
    }

    public void setScreenSize(int i, int i2) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetScreenSize(j, i, i2);
            }
        }
    }

    public void setSurface(Surface surface) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetSurface(j, surface);
            }
        }
    }

    public void setVRSLevel(int i) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetVRSLevel(j, i);
                Log.i(TAG, "setVRSLevel:" + i);
            }
        }
    }

    public void setViewport(int i, int i2) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetViewport(j, i, i2);
            }
        }
    }

    public void startEngine() {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeStartEngine(j);
            }
        }
    }

    public void stopEngine() {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeStopEngine(j);
            }
        }
    }

    public void touchEvent(int i, float f, float f2) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeTouchEvent(j, i, f, f2);
            }
        }
    }

    public boolean unbind() {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j == 0) {
                return false;
            }
            return nativeUnbind(j);
        }
    }

    public void unbindScene() {
        synchronized (this.mLock) {
            this.mScene.c.remove();
        }
    }

    public void initEngine() {
        initEngine(new String[0]);
    }

    public boolean bind() {
        return bind(true);
    }

    @Deprecated
    public long createRenderObject(String str, String str2, int i, boolean z, ByteBuffer byteBuffer) {
        return createRenderObject(str, str2, i, z, byteBuffer, 0, 0);
    }

    public long createRenderTexture(int i, int i2) {
        TexCreateInfo texCreateInfo = new TexCreateInfo();
        TexCreateInfo[] texCreateInfoArr = {texCreateInfo};
        texCreateInfo.setWidth(i);
        texCreateInfoArr[0].setHeight(i2);
        return createRenderTexture(texCreateInfoArr);
    }

    public long createRenderer(int i, boolean z) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j == 0) {
                return 0;
            }
            return nativeCreateRenderer(j, i, z);
        }
    }

    public long createTransform(float[] fArr) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j == 0) {
                return 0;
            }
            return nativeCreateTransform(j, fArr);
        }
    }

    @Deprecated
    public long createRenderObject(String str, String str2, int i, boolean z) {
        return createRenderObject(str, str2, i, z, null, 0, 0);
    }

    public NativeEngine() {
        super(0);
        synchronized (this.mLock) {
            this.mNativeHandle = nativeCreate(0);
            this.mEngine = this;
        }
    }

    @Deprecated
    public long createRenderObject(String str, String str2) {
        return createRenderObject(str, str2, 0, false, null, 0, 0);
    }
}
