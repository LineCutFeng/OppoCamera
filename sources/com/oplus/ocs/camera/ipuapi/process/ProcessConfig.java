package com.oplus.ocs.camera.ipuapi.process;

/* loaded from: classes11.dex */
public final class ProcessConfig {

    /* renamed from: a  reason: collision with root package name */
    public float f15984a;
    public Format b;
    public RenderMode c;

    /* loaded from: classes11.dex */
    public enum Format {
        BITMAP,
        NV21,
        NV12
    }

    /* loaded from: classes11.dex */
    public enum RenderMode {
        PREVIEW,
        SAVE
    }

    public final Format a() {
        return this.b;
    }

    public final RenderMode b() {
        return this.c;
    }

    public final float c() {
        return this.f15984a;
    }

    public final String toString() {
        return "mRenderMode: " + this.c + ", mScaleSize: " + this.f15984a + ", mFormat: " + this.b;
    }
}
