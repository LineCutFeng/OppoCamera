package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ui.GifSynthesisPreviewView;

/* compiled from: GifSynthesisPreviewView.kt */
/* loaded from: classes10.dex */
public final class i49 extends Animation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ float f5341a;
    public final /* synthetic */ float b;
    public final /* synthetic */ GifSynthesisPreviewView c;
    public final /* synthetic */ RectF d;
    public final /* synthetic */ RectF e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float g;

    public i49(float f, float f2, GifSynthesisPreviewView gifSynthesisPreviewView, RectF rectF, RectF rectF2, float f3, float f4) {
        this.f5341a = f;
        this.b = f2;
        this.c = gifSynthesisPreviewView;
        this.d = rectF;
        this.e = rectF2;
        this.f = f3;
        this.g = f4;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        super.applyTransformation(f, transformation);
        float t = tgc.t(this.f5341a, this.b, f);
        GifSynthesisPreviewView gifSynthesisPreviewView = this.c;
        gifSynthesisPreviewView.c.setScaleX(t);
        gifSynthesisPreviewView.c.setScaleY(t);
        gifSynthesisPreviewView.c.invalidate();
        RectF rectF = gifSynthesisPreviewView.f15276a;
        gifSynthesisPreviewView.getClass();
        RectF rectF2 = this.d;
        float f2 = rectF2.left;
        RectF rectF3 = this.e;
        rectF.set(new RectF(tgc.t(f2, rectF3.left, f), tgc.t(rectF2.top, rectF3.top, f), tgc.t(rectF2.right, rectF3.right, f), tgc.t(rectF2.bottom, rectF3.bottom, f)));
        gifSynthesisPreviewView.d.c(tgc.t(this.f, this.g, f), gifSynthesisPreviewView.f15276a);
    }
}
