package com.oplus.gallery.photoeditor.widget;

import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.core.content.ContextCompat;
import com.oplus.aiunit.vision.j3a;
import com.oplus.aiunit.vision.mth;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.widget.ScannerLineView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScannerLineView.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010&\u001a\u00020%\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010)\u001a\u00020\u001d¢\u0006\u0004\b*\u0010+J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0019\u001a\u00020\u00168\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006,"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/ScannerLineView;", "Landroid/view/View;", "Landroid/graphics/RectF;", "rectF", "", "setBounds", "Landroid/animation/AnimatorListenerAdapter;", "h", "Landroid/animation/AnimatorListenerAdapter;", "getListener", "()Landroid/animation/AnimatorListenerAdapter;", "setListener", "(Landroid/animation/AnimatorListenerAdapter;)V", "listener", "Lcom/oplus/aiunit/vision/mth;", "i", "Lcom/oplus/aiunit/vision/mth;", "getPreviewAnimationProperties", "()Lcom/oplus/aiunit/vision/mth;", "setPreviewAnimationProperties", "(Lcom/oplus/aiunit/vision/mth;)V", "previewAnimationProperties", "", "j", "Z", "isAnimating", "()Z", "setAnimating", "(Z)V", "", "k", "I", "getRepeatCount", "()I", "setRepeatCount", "(I)V", "repeatCount", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class ScannerLineView extends View {
    public static final /* synthetic */ int l = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Drawable f15162a;
    public final Rect b;
    public final Rect c;
    public final Rect d;
    public ValueAnimator e;
    public Integer f;
    public final RectF g;
    public AnimatorListenerAdapter h;
    public mth i;
    public boolean j;
    public int k;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScannerLineView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator;
        if (this.j != z) {
            this.j = z;
            boolean z2 = true;
            if (z) {
                Rect rect = this.b;
                int abs = Math.abs(rect.bottom - rect.top);
                Rect rect2 = this.d;
                int width = rect2.width();
                if (abs != 0 && width != 0) {
                    float f = (float) width;
                    float width2 = (((float) rect.width()) * 1.0f) / f;
                    this.c.set(0, 0, (int) (f * width2), (int) (((float) rect2.height()) * width2));
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, abs);
                    ofInt.setDuration(2000L);
                    ofInt.setInterpolator(new LinearInterpolator());
                    ofInt.setRepeatCount(this.k);
                    ofInt.setRepeatMode(1);
                    AnimatorListenerAdapter animatorListenerAdapter = this.h;
                    if (animatorListenerAdapter != null) {
                        ofInt.addListener(animatorListenerAdapter);
                    }
                    ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(abs, width) { // from class: com.oplus.aiunit.vision.bfj
                        public final /* synthetic */ int b;
                        public final /* synthetic */ int c;

                        {
                            this.b = r2;
                            this.c = r3;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                            Integer num;
                            int i = ScannerLineView.l;
                            ScannerLineView scannerLineView = ScannerLineView.this;
                            Intrinsics.checkNotNullParameter(scannerLineView, "this$0");
                            Intrinsics.checkNotNullParameter(valueAnimator2, "animation");
                            Rect rect3 = scannerLineView.b;
                            int abs2 = Math.abs(rect3.bottom - rect3.top);
                            int i2 = this.b;
                            Rect rect4 = scannerLineView.b;
                            Rect rect5 = scannerLineView.c;
                            if (!(i2 == abs2 && ((num = scannerLineView.f) == null || num.intValue() == abs2))) {
                                scannerLineView.f = Integer.valueOf(abs2);
                                float f2 = (float) this.c;
                                float width3 = ((float) rect4.width()) / f2;
                                rect5.set(0, 0, (int) (f2 * width3), (int) (((float) scannerLineView.d.height()) * width3));
                            }
                            int i3 = rect4.left;
                            int i4 = rect4.top;
                            Object animatedValue = valueAnimator2.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                            rect5.offsetTo(i3, ((((Integer) animatedValue).intValue() * abs2) / i2) + i4);
                            rect5.offset(0, -rect5.height());
                            Drawable drawable = scannerLineView.f15162a;
                            if (drawable != null) {
                                drawable.setBounds(rect5);
                            }
                            scannerLineView.postInvalidate(rect4.left, rect4.top, rect4.right, rect4.bottom);
                        }
                    });
                    ofInt.start();
                    this.e = ofInt;
                    return;
                }
                return;
            }
            ValueAnimator valueAnimator2 = this.e;
            if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                z2 = false;
            }
            if (z2 && (valueAnimator = this.e) != null) {
                valueAnimator.cancel();
            }
        }
    }

    public final AnimatorListenerAdapter getListener() {
        return this.h;
    }

    public final mth getPreviewAnimationProperties() {
        return this.i;
    }

    public final int getRepeatCount() {
        return this.k;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        j3a<RectF> j3a;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        mth mth = this.i;
        if (mth == null || (j3a = mth.e) == null) {
            rectF = null;
        } else {
            rectF = j3a.b();
        }
        if (rectF != null && !Intrinsics.areEqual(rectF, this.g)) {
            setBounds(rectF);
        }
        super.onDraw(canvas);
        Drawable drawable = this.f15162a;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    public final void setAnimating(boolean z) {
        this.j = z;
    }

    public final void setBounds(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        this.g.set(rectF);
        Rect rect = this.b;
        rect.left = (int) rectF.left;
        rect.top = (int) rectF.top;
        rect.right = ((int) rectF.right) + 0;
        rect.bottom = ((int) rectF.bottom) + 0;
    }

    public final void setListener(AnimatorListenerAdapter animatorListenerAdapter) {
        this.h = animatorListenerAdapter;
    }

    public final void setPreviewAnimationProperties(mth mth) {
        this.i = mth;
    }

    public final void setRepeatCount(int i) {
        this.k = i;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScannerLineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ScannerLineView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScannerLineView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = ContextCompat.getDrawable(context, R$drawable.ic_barcode_scan_line);
        this.f15162a = drawable;
        Rect rect = new Rect();
        this.b = rect;
        this.c = new Rect();
        Rect rect2 = new Rect();
        this.d = rect2;
        this.g = new RectF();
        this.k = 2;
        rect.setEmpty();
        if (drawable != null) {
            rect2.set(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
    }
}
