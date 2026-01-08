package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.view.Surface;
import com.oplus.media.OplusHeifConverter;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeifDecodeFrameWrapper.kt */
/* loaded from: classes6.dex */
public final class xw9 extends xba {

    /* renamed from: a  reason: collision with root package name */
    public final OplusHeifConverter.HeifDecodedFrame f12299a;

    public xw9(OplusHeifConverter.HeifDecodedFrame heifDecodedFrame) {
        Intrinsics.checkNotNullParameter(heifDecodedFrame, "decodeFrame");
        this.f12299a = heifDecodedFrame;
    }

    @Override // com.oplus.aiunit.vision.xba
    public final long a() {
        return this.f12299a.m_buffer_id;
    }

    @Override // com.oplus.aiunit.vision.xba
    public final ColorSpace b() {
        return this.f12299a.m_ColorSpace;
    }

    @Override // com.oplus.aiunit.vision.xba
    public final int c() {
        return this.f12299a.m_frame_height;
    }

    @Override // com.oplus.aiunit.vision.xba
    public final int d() {
        return this.f12299a.m_frame_width;
    }

    @Override // com.oplus.aiunit.vision.xba
    public final byte[] e() {
        return this.f12299a.m_yuvdata;
    }

    @Override // com.oplus.aiunit.vision.xba
    public final boolean f() {
        return this.f12299a.isRecycled();
    }

    @Override // com.oplus.aiunit.vision.xba
    public final void g() {
        this.f12299a.recycle();
    }

    @Override // com.oplus.aiunit.vision.xba
    public final void h(Surface surface, boolean z, ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        OplusHeifConverter.HeifDecodedFrame heifDecodedFrame = this.f12299a;
        if (colorSpace != null) {
            Lazy lazy = gbn.f4514a;
            if (gbn.f(27, 22)) {
                heifDecodedFrame.render(surface, z, colorSpace);
                return;
            }
        }
        heifDecodedFrame.render(surface, z);
    }
}
