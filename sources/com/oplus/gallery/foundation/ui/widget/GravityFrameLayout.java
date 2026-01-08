package com.oplus.gallery.foundation.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.math.MathUtils;
import com.oplus.gallery.foundation.ui.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GravityFrameLayout.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/foundation/ui/widget/GravityFrameLayout;", "Landroid/widget/FrameLayout;", "", "percent", "", "setHorizontalGravityPercent", "setVerticalGravityPercent", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGravityFrameLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GravityFrameLayout.kt\ncom/oplus/gallery/foundation/ui/widget/GravityFrameLayout\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,132:1\n55#2,4:133\n*S KotlinDebug\n*F\n+ 1 GravityFrameLayout.kt\ncom/oplus/gallery/foundation/ui/widget/GravityFrameLayout\n*L\n103#1:133,4\n*E\n"})
/* loaded from: classes9.dex */
public final class GravityFrameLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public float f14038a;
    public float b;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GravityFrameLayout(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static float a(float f) {
        return MathUtils.clamp(f, 0.0f, 1.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View, android.view.ViewGroup
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int left = getLeft();
        int top = getTop();
        int right = getRight();
        int bottom = getBottom();
        int paddingLeft = getPaddingLeft();
        int paddingRight = (right - left) - getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = (bottom - top) - getPaddingBottom();
        boolean z2 = true;
        if (getLayoutDirection() != 1) {
            z2 = false;
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                if (z2) {
                    f = 1.0f - this.f14038a;
                } else {
                    f = this.f14038a;
                }
                int measuredWidth = (((((int) (((float) (paddingRight - paddingLeft)) * f)) - (childAt.getMeasuredWidth() / 2)) + paddingLeft) + layoutParams2.leftMargin) - layoutParams2.rightMargin;
                int measuredHeight = (((((int) (((float) (paddingBottom - paddingTop)) * this.b)) - (childAt.getMeasuredHeight() / 2)) + paddingTop) + layoutParams2.topMargin) - layoutParams2.bottomMargin;
                childAt.layout(measuredWidth, measuredHeight, childAt.getMeasuredWidth() + measuredWidth, childAt.getMeasuredHeight() + measuredHeight);
            }
        }
    }

    public final void setHorizontalGravityPercent(float f) {
        boolean z;
        if (f < 0.0f || f > 1.0f) {
            Log.d("GravityFrameLayout", "setHorizontalGravityPercent. percent out of range[0.0, 1.0].");
        }
        if (this.f14038a == a(f)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.f14038a = a(f);
            requestLayout();
        }
    }

    public final void setVerticalGravityPercent(float f) {
        boolean z;
        if (f < 0.0f || f > 1.0f) {
            Log.d("GravityFrameLayout", "setVerticalGravityPercent. percent out of range[0.0, 1.0].");
        }
        if (this.b == a(f)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.b = a(f);
            requestLayout();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GravityFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ GravityFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GravityFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14038a = 0.5f;
        this.b = 0.5f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.GravityFrameLayout, i, 0);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f14038a = a(obtainStyledAttributes.getFloat(R$styleable.GravityFrameLayout_horizontalGravityPercent, 0.5f));
        this.b = a(obtainStyledAttributes.getFloat(R$styleable.GravityFrameLayout_verticalGravityPercent, 0.5f));
        obtainStyledAttributes.recycle();
    }
}
