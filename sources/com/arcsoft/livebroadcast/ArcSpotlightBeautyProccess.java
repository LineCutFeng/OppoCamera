package com.arcsoft.livebroadcast;

/* loaded from: classes.dex */
public class ArcSpotlightBeautyProccess extends ArcSpotlightBase {
    public static final int ASL_MERR_NO_FACE = 32770;

    public ArcSpotlightBeautyProccess() {
        this.nativeObjectRef = nativeCreateEngine();
    }

    private native long nativeCreateEngine();

    private native void nativeDestroyEngine(long j);

    private native int nativeInitial(long j);

    private native int nativeProcess(ArcSpotlightOffscreen arcSpotlightOffscreen, boolean z, boolean z2, long j);

    private native int nativeProcessWithTexture(int i, int i2, int i3, float f, boolean z, boolean z2, long j);

    private native int nativeProcessWithTextureBegin(int i, int i2, int i3, float f, long j);

    private native int nativeProcessWithTextureEnd(boolean z, boolean z2, long j);

    private native void nativeUninitial(long j);

    public void finalize() {
        nativeDestroyEngine(this.nativeObjectRef);
        super.finalize();
    }

    public long getNativeHandle() {
        return this.nativeObjectRef;
    }

    @Override // com.arcsoft.livebroadcast.ArcSpotlightBase
    public /* bridge */ /* synthetic */ ArcSpotlightVersion getVersion() {
        return super.getVersion();
    }

    public int initialize() {
        return nativeInitial(this.nativeObjectRef);
    }

    @Override // com.arcsoft.livebroadcast.ArcSpotlightBase
    public native Object nativeGetVersion(long j);

    public int process(ArcSpotlightOffscreen arcSpotlightOffscreen, boolean z, boolean z2) {
        return nativeProcess(arcSpotlightOffscreen, z, z2, this.nativeObjectRef);
    }

    public int processWithTexture(int i, int i2, int i3, float f, boolean z, boolean z2) {
        return nativeProcessWithTexture(i, i2, i3, f, z, z2, this.nativeObjectRef);
    }

    public int processWithTextureBegin(int i, int i2, int i3, float f) {
        return nativeProcessWithTextureBegin(i, i2, i3, f, this.nativeObjectRef);
    }

    public int processWithTextureEnd(boolean z, boolean z2) {
        return nativeProcessWithTextureEnd(z, z2, this.nativeObjectRef);
    }

    public void uninitialize() {
        nativeUninitial(this.nativeObjectRef);
    }
}
