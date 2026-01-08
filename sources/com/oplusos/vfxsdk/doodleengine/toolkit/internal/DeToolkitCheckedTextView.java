package com.oplusos.vfxsdk.doodleengine.toolkit.internal;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Checkable;
import com.coui.appcompat.textview.COUITextView;
import com.google.android.material.color.MaterialColors;
import com.oplus.aiunit.vision.aqb;
import com.oplus.aiunit.vision.e2b;
import com.oplusos.vfxsdk.doodleengine.R$anim;
import com.oplusos.vfxsdk.doodleengine.R$attr;
import com.oplusos.vfxsdk.doodleengine.R$style;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeToolkitCheckedTextView.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015B\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0016B\u0019\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0017J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u0018"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitCheckedTextView;", "Lcom/coui/appcompat/textview/COUITextView;", "Landroid/widget/Checkable;", "", "needAnimator", "", "setNeedAnimator$paint_release", "(Z)V", "setNeedAnimator", "needTintColor", "setNeedTintColor$paint_release", "setNeedTintColor", "checked", "setChecked", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "paint_release"}, k = 1, mv = {1, 8, 0})
@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes4.dex */
public final class DeToolkitCheckedTextView extends COUITextView implements Checkable {
    public static final /* synthetic */ int g = 0;

    /* renamed from: a  reason: collision with root package name */
    public final ValueAnimator f16274a;
    public final ValueAnimator b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitCheckedTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
        this.f16274a = ofInt;
        ValueAnimator ofInt2 = ValueAnimator.ofInt(255, 0);
        this.b = ofInt2;
        Interpolator loadInterpolator = AnimationUtils.loadInterpolator(context, R$anim.curve_checked_imageview_background_opacity);
        Intrinsics.checkNotNullExpressionValue(loadInterpolator, "loadInterpolator(context…eview_background_opacity)");
        e2b e2b = new e2b(this, 1);
        aqb aqb = new aqb(this, 1);
        this.d = true;
        this.e = true;
        setSingleLine(true);
        setGravity(17);
        setClickable(true);
        setSelected(true);
        setFocusable(1);
        setEllipsize(TextUtils.TruncateAt.MARQUEE);
        setMarqueeRepeatLimit(-1);
        ofInt.setDuration(280L);
        ofInt.setInterpolator(loadInterpolator);
        ofInt.addUpdateListener(e2b);
        ofInt2.setDuration(150L);
        ofInt2.setInterpolator(loadInterpolator);
        ofInt2.addUpdateListener(aqb);
        getBackground().mutate().setAlpha(0);
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return true;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        boolean z2;
        if (MaterialColors.getColor(this, R$attr.de_toolkit_stroke_size_tint) == -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f = z2;
        if (this.c != z) {
            this.c = z;
            refreshDrawableState();
            if (this.d) {
                if (this.c) {
                    setTextAppearance(R$style.DeTextView_CheckedWeight);
                    ValueAnimator valueAnimator = this.f16274a;
                    valueAnimator.cancel();
                    valueAnimator.start();
                    return;
                }
                setTextAppearance(R$style.DeTextView_UncheckedWeight);
                ValueAnimator valueAnimator2 = this.b;
                valueAnimator2.cancel();
                valueAnimator2.start();
            } else if (this.c) {
                getBackground().mutate().setAlpha(255);
                setTextColor(MaterialColors.getColor(this, R$attr.de_toolkit_stroke_size_checked_tint));
                setTextAppearance(R$style.DeTextView_CheckedWeight);
            } else {
                getBackground().mutate().setAlpha(0);
                setTextColor(MaterialColors.getColor(this, R$attr.de_toolkit_stroke_size_unchecked_tint));
                setTextAppearance(R$style.DeTextView_UncheckedWeight);
            }
        }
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
    public DeToolkitCheckedTextView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public DeToolkitCheckedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
    }
}
