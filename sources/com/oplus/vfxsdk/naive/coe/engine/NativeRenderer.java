package com.oplus.vfxsdk.naive.coe.engine;

/* loaded from: classes4.dex */
public class NativeRenderer extends NativeObject {

    /* renamed from: a  reason: collision with root package name */
    public Material f16226a;
    public Mesh b;
    public Transform c;
    public PostProcessor d = null;
    public ParticleEmitter e;

    public NativeRenderer(NativeEngine nativeEngine, int i) {
        if (nativeEngine != null) {
            synchronized (nativeEngine.mLock) {
                this.mEngine = nativeEngine;
                if (nativeEngine.CheckHandle()) {
                    this.mNativeHandle = nativeInit(this.mEngine.mNativeHandle, i);
                }
                this.mEngine.setNativeObjectLocked(this);
            }
            d(true);
            f(new Mesh(this.mEngine, Mesh.f16225a));
            i(new Transform(this.mEngine));
            e(new Material(this.mEngine));
        }
    }

    private static native void nativeAddComponent(long j, long j2);

    private static native void nativeAddParticleEffect(long j, long j2);

    private static native void nativeEnable(long j, boolean z);

    private static native long nativeInit(long j, int i);

    private static native void nativeRemoveComponent(long j, long j2);

    private static native void nativeSetMaterial(long j, long j2);

    private static native void nativeSetMesh(long j, long j2);

    private static native void nativeSetModelMatrix(long j, float[] fArr);

    private static native void nativeSetParticleEmitter(long j, long j2);

    private static native void nativeSetPostProcessor(long j, long j2);

    private static native void nativeSetSortingOrder(long j, int i);

    private static native void nativeSetTransform(long j, long j2);

    public final void a(NativeObject nativeObject) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (!(j == 0 || nativeObject == null)) {
                long j2 = nativeObject.mNativeHandle;
                if (j2 != 0) {
                    nativeAddComponent(j, j2);
                }
            }
        }
    }

    public final void b(ParticleEffect particleEffect) {
        synchronized (this) {
            if (this.mEngine.mNativeHandle != 0) {
                nativeAddParticleEffect(this.mNativeHandle, particleEffect.mNativeHandle);
            }
        }
    }

    public final void c(NativeObject nativeObject) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (!(j == 0 || nativeObject == null)) {
                long j2 = nativeObject.mNativeHandle;
                if (j2 != 0) {
                    nativeRemoveComponent(j, j2);
                }
            }
        }
    }

    public final void d(boolean z) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeEnable(j, z);
            }
        }
    }

    public final void e(Material material) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (!(j == 0 || material == null)) {
                long j2 = material.mNativeHandle;
                if (j2 != 0) {
                    nativeSetMaterial(j, j2);
                    this.f16226a = material;
                }
            }
        }
    }

    public final void f(Mesh mesh) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (!(j == 0 || mesh == null)) {
                long j2 = mesh.mNativeHandle;
                if (j2 != 0) {
                    nativeSetMesh(j, j2);
                    this.b = mesh;
                }
            }
        }
    }

    public final void g(ParticleEmitter particleEmitter) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                long j2 = particleEmitter.mNativeHandle;
                if (j2 != 0) {
                    nativeSetParticleEmitter(j, j2);
                    this.e = particleEmitter;
                }
            }
        }
    }

    public final void h(PostProcessor postProcessor) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (!(j == 0 || postProcessor == null)) {
                long j2 = postProcessor.mNativeHandle;
                if (j2 != 0) {
                    nativeSetPostProcessor(j, j2);
                    this.d = postProcessor;
                }
            }
        }
    }

    public final void i(Transform transform) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (!(j == 0 || transform == null)) {
                long j2 = transform.mNativeHandle;
                if (j2 != 0) {
                    nativeSetTransform(j, j2);
                    this.c = transform;
                }
            }
        }
    }

    public final void setSortingOrder(int i) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetSortingOrder(j, i);
            }
        }
    }
}
