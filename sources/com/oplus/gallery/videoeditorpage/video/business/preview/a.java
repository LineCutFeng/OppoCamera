package com.oplus.gallery.videoeditorpage.video.business.preview;

import android.animation.IntEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;

/* compiled from: EditorPreviewView.java */
/* loaded from: classes11.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f15771a;
    public final /* synthetic */ IntEvaluator b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ EditorPreviewView g;

    public a(EditorPreviewView editorPreviewView, RelativeLayout relativeLayout, IntEvaluator intEvaluator, int i, int i2, int i3, int i4) {
        this.g = editorPreviewView;
        this.f15771a = relativeLayout;
        this.b = intEvaluator;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float intValue = ((float) ((Integer) valueAnimator.getAnimatedValue()).intValue()) / 100.0f;
        View view = this.f15771a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        Integer valueOf = Integer.valueOf(this.c);
        Integer valueOf2 = Integer.valueOf(this.d);
        IntEvaluator intEvaluator = this.b;
        marginLayoutParams.width = intEvaluator.evaluate(intValue, valueOf, valueOf2).intValue();
        marginLayoutParams.height = intEvaluator.evaluate(intValue, Integer.valueOf(this.e), Integer.valueOf(this.f)).intValue();
        view.requestLayout();
        EditorPreviewView editorPreviewView = this.g;
        editorPreviewView.e();
        EditorPreviewView.d dVar = editorPreviewView.p;
        if (dVar != null) {
            dVar.getClass();
        }
    }
}
