package com.oplusos.vfxsdk.doodleengine.toolkit.internal;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Checkable;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import com.google.android.material.color.MaterialColors;
import com.oplus.aiunit.vision.ijm;
import com.oplus.aiunit.vision.jk2;
import com.oplus.aiunit.vision.kk2;
import com.oplusos.vfxsdk.doodleengine.R$anim;
import com.oplusos.vfxsdk.doodleengine.R$attr;
import com.oplusos.vfxsdk.doodleengine.R$drawable;
import com.oplusos.vfxsdk.doodleengine.R$id;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeToolkitCheckedImageView.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b\u0017\u0010\u0018B\u0011\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0019B\u0019\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u001aJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\r\u0010\nJ\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0007H\u0016J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003¨\u0006\u001b"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitCheckedImageView;", "Landroid/widget/ImageView;", "Landroid/widget/Checkable;", "", "color", "", "setTintColor", "", "needAnimator", "setNeedAnimator$paint_release", "(Z)V", "setNeedAnimator", "needTintColor", "setNeedTintColor$paint_release", "setNeedTintColor", "checked", "setChecked", "setImageColor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "paint_release"}, k = 1, mv = {1, 8, 0})
@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes4.dex */
public final class DeToolkitCheckedImageView extends ImageView implements Checkable {
    public static final int[] g = {16842912};

    /* renamed from: a  reason: collision with root package name */
    public final ValueAnimator f16273a;
    public final ValueAnimator b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitCheckedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
        this.f16273a = ofInt;
        ValueAnimator ofInt2 = ValueAnimator.ofInt(255, 0);
        this.b = ofInt2;
        Interpolator loadInterpolator = AnimationUtils.loadInterpolator(context, R$anim.curve_checked_imageview_background_opacity);
        Intrinsics.checkNotNullExpressionValue(loadInterpolator, "loadInterpolator(context…eview_background_opacity)");
        jk2 jk2 = new jk2(this, 2);
        kk2 kk2 = new kk2(this, 3);
        this.d = true;
        ofInt.setDuration(280L);
        ofInt.setInterpolator(loadInterpolator);
        ofInt.addUpdateListener(jk2);
        ofInt2.setDuration(150L);
        ofInt2.setInterpolator(loadInterpolator);
        ofInt2.addUpdateListener(kk2);
        Drawable background = getBackground();
        Drawable mutate = background != null ? background.mutate() : null;
        if (mutate != null) {
            mutate.setAlpha(0);
        }
    }

    public static void a(DeToolkitCheckedImageView deToolkitCheckedImageView, ValueAnimator valueAnimator) {
        Drawable drawable;
        int i;
        Intrinsics.checkNotNullParameter(deToolkitCheckedImageView, "this$0");
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Drawable background = deToolkitCheckedImageView.getBackground();
        if (background != null) {
            drawable = background.mutate();
        } else {
            drawable = null;
        }
        if (drawable != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            drawable.setAlpha(((Integer) animatedValue).intValue());
        }
        if (deToolkitCheckedImageView.e) {
            if (deToolkitCheckedImageView.f) {
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                i = 255 - ((Integer) animatedValue2).intValue();
            } else {
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Int");
                i = ((Integer) animatedValue3).intValue();
            }
            deToolkitCheckedImageView.setTintColor(((((MotionEventCompat.ACTION_POINTER_INDEX_MASK + i) << 8) + i) << 8) + i);
        }
    }

    public static void b(DeToolkitCheckedImageView deToolkitCheckedImageView, ValueAnimator valueAnimator) {
        Drawable drawable;
        int i;
        Intrinsics.checkNotNullParameter(deToolkitCheckedImageView, "this$0");
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Drawable background = deToolkitCheckedImageView.getBackground();
        if (background != null) {
            drawable = background.mutate();
        } else {
            drawable = null;
        }
        if (drawable != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            drawable.setAlpha(((Integer) animatedValue).intValue());
        }
        if (deToolkitCheckedImageView.e) {
            if (deToolkitCheckedImageView.f) {
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                i = 255 - ((Integer) animatedValue2).intValue();
            } else {
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Int");
                i = ((Integer) animatedValue3).intValue();
            }
            deToolkitCheckedImageView.setTintColor(((((MotionEventCompat.ACTION_POINTER_INDEX_MASK + i) << 8) + i) << 8) + i);
        }
    }

    private final void setTintColor(int i) {
        getDrawable().setTint(i);
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.c;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        if (!this.c) {
            int[] onCreateDrawableState = super.onCreateDrawableState(i);
            Intrinsics.checkNotNullExpressionValue(onCreateDrawableState, "{\n            super.onCr…ate(extraSpace)\n        }");
            return onCreateDrawableState;
        }
        int[] mergeDrawableStates = View.mergeDrawableStates(super.onCreateDrawableState(i + 1), g);
        Intrinsics.checkNotNullExpressionValue(mergeDrawableStates, "{\n            mergeDrawa…TE_CHECKED_SET)\n        }");
        return mergeDrawableStates;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 0));
        super.onDraw(canvas);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        boolean z2;
        Drawable drawable;
        int i = 0;
        if (MaterialColors.getColor(this, R$attr.de_toolkit_stroke_size_tint) == -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f = z2;
        if (this.c != z) {
            this.c = z;
            refreshDrawableState();
            if (!this.d) {
                Drawable background = getBackground();
                if (background != null) {
                    drawable = background.mutate();
                } else {
                    drawable = null;
                }
                if (drawable != null) {
                    if (this.c) {
                        i = 255;
                    }
                    drawable.setAlpha(i);
                }
            } else if (this.c) {
                ValueAnimator valueAnimator = this.f16273a;
                valueAnimator.cancel();
                valueAnimator.start();
            } else {
                ValueAnimator valueAnimator2 = this.b;
                valueAnimator2.cancel();
                valueAnimator2.start();
            }
        }
    }

    public final void setImageColor(int i) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            drawable = ContextCompat.getDrawable(getContext(), R$drawable.de_toolkit_color_picker_stable_color_item);
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            layerDrawable.findDrawableByLayerId(R$id.layer_2).setTint(ijm.c(i));
            layerDrawable.findDrawableByLayerId(R$id.layer_3).setTint(i);
        }
        setImageDrawable(drawable);
    }

    public final void setNeedAnimator$paint_release(boolean z) {
        this.d = z;
    }

    public final void setNeedTintColor$paint_release(boolean z) {
        this.e = z;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.c);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public DeToolkitCheckedImageView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public DeToolkitCheckedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
    }
}
