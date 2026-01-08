package com.oplus.vfxsdk.naive.coe.engine;

import androidx.annotation.Keep;
import java.nio.ByteBuffer;

@Keep
@Deprecated(since = "naiveEngine:1.2.0")
/* loaded from: classes4.dex */
public class RenderPass extends NativeObject {
    public RenderPass(long j, String str, String str2, int i, boolean z) {
        super(0);
    }

    public void enableBlend(boolean z) {
    }

    @SafeVarargs
    public final <T> void setParameter(String str, boolean z, T... tArr) {
    }

    public void setSortingOrder(int i) {
    }

    public RenderPass(long j, String str, String str2, int i, boolean z, ByteBuffer byteBuffer) {
        super(0);
    }

    public void enableBlend(boolean z, int i, int i2) {
    }

    @SafeVarargs
    public final <T> void setParameter(String str, T... tArr) {
    }

    public void setSortingOrder(int i, int i2) {
    }

    public RenderPass(long j, String str, String str2, int i, boolean z, ByteBuffer byteBuffer, int i2, int i3) {
        super(0);
    }

    public void detachEngineHandle() {
    }

    public void enable(boolean z) {
    }

    public void setBlendDstFactor(int i) {
    }

    public void setBlendSrcFactor(int i) {
    }

    public void setLayerSortingOrder(int i) {
    }

    public void updateMesh(ByteBuffer byteBuffer) {
    }
}
