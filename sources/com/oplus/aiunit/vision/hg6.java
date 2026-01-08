package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.dg6;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorDoodleUIController.java */
/* loaded from: classes10.dex */
public final class hg6 extends bre {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ig6 f5050a;

    public hg6(ig6 ig6) {
        this.f5050a = ig6;
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
    public final void b() {
        ig6 ig6 = this.f5050a;
        if (ig6.k != null) {
            ig6.P.post(new b31(ig6, 8));
        }
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.g
    public final void c() {
        kg8.e("PaintViewAdaptListener", "onZoomEnd: ", null);
        ig6 ig6 = this.f5050a;
        ig6.T = false;
        ig6.P.post(new lzj(ig6, 11));
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.g
    public final void d(float f, float f2, float f3, int i) {
        kg8.e("PaintViewAdaptListener", "onZooming: ", null);
        ig6 ig6 = this.f5050a;
        if (ig6.T) {
            ig6.P.post(new Runnable(f, f2, f3) { // from class: com.oplus.aiunit.vision.gg6
                public final /* synthetic */ float b;
                public final /* synthetic */ float c;
                public final /* synthetic */ float d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    float f4;
                    ig6 ig62 = ig6.this;
                    float f5 = ig62.F;
                    float f6 = this.b;
                    float f7 = f6 - f5;
                    float f8 = ig62.G;
                    float f9 = this.c;
                    float f10 = f9 - f8;
                    float f11 = ig62.E;
                    int i2 = (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1));
                    float f12 = this.d;
                    if (i2 <= 0) {
                        f4 = f12;
                    } else {
                        f4 = f12 / f11;
                    }
                    zd6 zd6 = ig62.p;
                    zd6.b.O.X(-f7, -f10);
                    zd6.b.O.I(f4, f6, f9);
                    zd6.b.O.m();
                    ig62.F = f6;
                    ig62.G = f9;
                    ig62.E = f12;
                    ig62.B.zooming();
                }
            });
        }
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
    public final void g() {
        ig6 ig6 = this.f5050a;
        if (ig6.k != null) {
            ig6.P.post(new yye(ig6, 3));
        }
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
    public final void h(@NonNull PaintView.LassoOperation lassoOperation, int i) {
        Intrinsics.checkNotNullParameter(lassoOperation, OpMergeEffect.EFFECT_NAME);
        Intrinsics.checkNotNullParameter(lassoOperation, OpMergeEffect.EFFECT_NAME);
        this.f5050a.p.j.a(0);
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
    public final void l() {
        ig6 ig6 = this.f5050a;
        if (ig6.k != null) {
            ig6.P.post(new v3c(ig6, 4));
        }
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
    public final void m() {
        ig6 ig6 = this.f5050a;
        Bitmap canvasBitmap = ig6.B.getCanvasBitmap();
        ig6.C = canvasBitmap;
        eae eae = ig6.R;
        if (eae == null) {
            return;
        }
        if (canvasBitmap != null) {
            dg6.a aVar = (dg6.a) eae;
            dg6.this.r = false;
            aVar.f3257a.countDown();
            return;
        }
        kg8.I("EditorDoodleUIController", "onGenerateImage #: fail.Please check.");
        dg6.a aVar2 = (dg6.a) ig6.R;
        dg6.this.r = true;
        aVar2.f3257a.countDown();
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
    public final void n(@NonNull PaintView.LassoOperation lassoOperation) {
        Intrinsics.checkNotNullParameter(lassoOperation, OpMergeEffect.EFFECT_NAME);
        Intrinsics.checkNotNullParameter(lassoOperation, OpMergeEffect.EFFECT_NAME);
        this.f5050a.p.j.e(500);
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.g
    public final void o() {
        kg8.e("PaintViewAdaptListener", "onZoomStart: ", null);
        ig6 ig6 = this.f5050a;
        ig6.T = true;
        ig6.P.post(new krk(ig6, 5));
    }
}
