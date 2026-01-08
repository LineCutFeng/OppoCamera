package com.oplus.gallery.videoeditorpage.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatImageView;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.videoeditorpage.R$styleable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimatableStateImageView.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\n\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\u000b\u001a\u00020\u0006J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006H\u0016¨\u0006\u0015"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/AnimatableStateImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/graphics/drawable/Drawable;", "drawable", "", "setFirstStateDrawable", "", "resId", "setFirstStateDrawableResource", "setSecondStateDrawable", "setSecondStateDrawableResource", "getCurrentState", "visibility", "setVisibility", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class AnimatableStateImageView extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    public int f15869a;
    public Drawable b;
    public Drawable c;
    public boolean d;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatableStateImageView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void c() {
        if (this.d && (getDrawable() instanceof Animatable)) {
            Drawable drawable = getDrawable();
            Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.Animatable");
            ((Animatable) drawable).stop();
            this.d = false;
        }
    }

    public final void d(boolean z) {
        Drawable drawable;
        Unit unit;
        c();
        if (this.f15869a == 0) {
            drawable = this.b;
        } else {
            drawable = this.c;
        }
        if (drawable != null) {
            setImageDrawable(drawable);
            if (z && (drawable instanceof Animatable)) {
                ((Animatable) drawable).start();
                this.d = true;
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.G(5, "AnimatableStateImageView", "No drawable available for state: " + this.f15869a);
        }
    }

    public final int getCurrentState() {
        return this.f15869a;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        c();
        super.onDetachedFromWindow();
    }

    public final void setFirstStateDrawable(Drawable drawable) {
        this.b = drawable;
        if (this.f15869a == 0) {
            d(false);
        }
    }

    public final void setFirstStateDrawableResource(@DrawableRes int i) {
        setFirstStateDrawable(getContext().getDrawable(i));
    }

    public final void setSecondStateDrawable(Drawable drawable) {
        this.c = drawable;
        if (this.f15869a == 1) {
            d(false);
        }
    }

    public final void setSecondStateDrawableResource(@DrawableRes int i) {
        setSecondStateDrawable(getContext().getDrawable(i));
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0) {
            c();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatableStateImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AnimatableStateImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatableStateImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AnimatableStateImageView);
            Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
            this.b = obtainStyledAttributes.getDrawable(R$styleable.AnimatableStateImageView_firstStateDrawable);
            this.c = obtainStyledAttributes.getDrawable(R$styleable.AnimatableStateImageView_secondStateDrawable);
            this.f15869a = obtainStyledAttributes.getInt(R$styleable.AnimatableStateImageView_initialState, 0);
            obtainStyledAttributes.recycle();
        }
        d(false);
    }
}
