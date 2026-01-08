package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaintViewAdaptListener.kt */
/* loaded from: classes10.dex */
public class cre implements PaintView.d, PaintView.g {

    /* renamed from: a  reason: collision with root package name */
    public final String f2962a = "PaintViewAdaptListener";

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.g
    public void c() {
        kg8.e(this.f2962a, "onZoomEnd: ", null);
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.g
    public void d(float f, float f2, float f3, int i) {
        kg8.e(this.f2962a, "onZooming: ", null);
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
    public final void h(PaintView.LassoOperation lassoOperation, int i) {
        Intrinsics.checkNotNullParameter(lassoOperation, OpMergeEffect.EFFECT_NAME);
        Intrinsics.checkNotNullParameter(lassoOperation, OpMergeEffect.EFFECT_NAME);
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
    public final void i(PaintView.MenuType menuType) {
        Intrinsics.checkNotNullParameter(menuType, "type");
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
    public final void j(PaintView.CanvasExtendType canvasExtendType) {
        Intrinsics.checkNotNullParameter(canvasExtendType, "code");
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
    public final void n(PaintView.LassoOperation lassoOperation) {
        Intrinsics.checkNotNullParameter(lassoOperation, OpMergeEffect.EFFECT_NAME);
        Intrinsics.checkNotNullParameter(lassoOperation, OpMergeEffect.EFFECT_NAME);
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.g
    public void o() {
        kg8.e(this.f2962a, "onZoomStart: ", null);
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
    public final void a() {
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
    public void b() {
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
    public final void e() {
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
    public final void f() {
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
    public void g() {
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
    public final void k() {
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
    public final void p() {
    }
}
