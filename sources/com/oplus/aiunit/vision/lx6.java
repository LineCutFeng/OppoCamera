package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkMenuAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorWatermarkUIController.kt */
/* loaded from: classes10.dex */
public final class lx6 implements mwe.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ dx6 f6954a;

    public lx6(dx6 dx6) {
        this.f6954a = dx6;
    }

    @Override // com.oplus.aiunit.vision.mwe.a
    public final void a() {
        dx6 dx6 = this.f6954a;
        WatermarkMenuAdapter watermarkMenuAdapter = dx6.Q;
        if (watermarkMenuAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWatermarkDisplayInfoAdapter");
            watermarkMenuAdapter = null;
        }
        watermarkMenuAdapter.S(1, false);
        ljk ljk = dx6.G0().g;
        Intrinsics.checkNotNull(ljk, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.watermark.WatermarkSheet");
        ((hzn) ljk).g0(false);
    }
}
