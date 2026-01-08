package com.oplus.gallery.foundation.ui.systembar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.tg0;
import com.oplus.gallery.foundation.ui.UILog;
import com.oplus.gallery.foundation.ui.systembar.MockNavigationBar;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MockNavigationBar.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0017R\u001b\u0010\u000f\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/oplus/gallery/foundation/ui/systembar/MockNavigationBar;", "Landroid/view/View;", "", "color", "", "setBackgroundColor", "setBackgroundColorSmooth", "getBackgroundColor", "resid", "setBackgroundResource", "Landroid/graphics/Paint;", "b", "Lkotlin/Lazy;", "getDebugPaint", "()Landroid/graphics/Paint;", "debugPaint", "Landroid/view/animation/Interpolator;", "c", "getColorAnimInterpolator", "()Landroid/view/animation/Interpolator;", "colorAnimInterpolator", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MockNavigationBar extends View {
    public static final /* synthetic */ int d = 0;
    @ColorInt

    /* renamed from: a  reason: collision with root package name */
    public int f14018a;
    public final Lazy b;
    public final Lazy c;

    /* compiled from: MockNavigationBar.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<PathInterpolator> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final PathInterpolator invoke() {
            return new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
        }
    }

    /* compiled from: MockNavigationBar.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Paint> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Paint invoke() {
            return new Paint();
        }
    }

    /* compiled from: MockNavigationBar.kt */
    /* loaded from: classes9.dex */
    public static final class c implements ViewGroup.OnHierarchyChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ MockNavigationBar f14019a;

        public c(MockNavigationBar mockNavigationBar) {
            this.f14019a = mockNavigationBar;
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            this.f14019a.bringToFront();
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            this.f14019a.bringToFront();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MockNavigationBar(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final Interpolator getColorAnimInterpolator() {
        return (Interpolator) this.c.getValue();
    }

    private final Paint getDebugPaint() {
        return (Paint) this.b.getValue();
    }

    public final void a(WindowInsetsCompat windowInsetsCompat) {
        ViewGroup viewGroup;
        int i;
        if (windowInsetsCompat != null) {
            ViewParent parent = getParent();
            ViewGroup.MarginLayoutParams marginLayoutParams = null;
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                boolean z = false;
                viewGroup.setClipToPadding(false);
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                }
                if (marginLayoutParams != null) {
                    Insets d2 = qol.d(windowInsetsCompat, true);
                    int i2 = 5;
                    if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) marginLayoutParams;
                        Intrinsics.checkNotNullParameter(d2, "naviInsets");
                        if (d2.left > 0) {
                            i2 = 3;
                        } else if (d2.top > 0) {
                            i2 = 48;
                        } else if (d2.right <= 0) {
                            i2 = 80;
                        }
                        layoutParams2.gravity = i2;
                    } else if (marginLayoutParams instanceof RelativeLayout.LayoutParams) {
                        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) marginLayoutParams;
                        Intrinsics.checkNotNullParameter(d2, "naviInsets");
                        if (d2.left > 0) {
                            i = 9;
                        } else if (d2.top > 0) {
                            i = 10;
                        } else if (d2.right > 0) {
                            i = 11;
                        } else {
                            i = 12;
                        }
                        layoutParams3.addRule(i);
                    } else if (marginLayoutParams instanceof CoordinatorLayout.LayoutParams) {
                        CoordinatorLayout.LayoutParams layoutParams4 = (CoordinatorLayout.LayoutParams) marginLayoutParams;
                        Intrinsics.checkNotNullParameter(d2, "naviInsets");
                        if (d2.left > 0) {
                            i2 = 3;
                        } else if (d2.top > 0) {
                            i2 = 48;
                        } else if (d2.right <= 0) {
                            i2 = 80;
                        }
                        layoutParams4.gravity = i2;
                    } else if (marginLayoutParams instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) marginLayoutParams;
                        layoutParams5.leftToLeft = -1;
                        layoutParams5.topToTop = -1;
                        layoutParams5.rightToRight = -1;
                        layoutParams5.bottomToBottom = -1;
                        if (d2.left > 0) {
                            layoutParams5.leftToLeft = 0;
                        } else if (d2.top > 0) {
                            layoutParams5.topToTop = 0;
                        } else if (d2.right > 0) {
                            layoutParams5.rightToRight = 0;
                        } else {
                            layoutParams5.bottomToBottom = 0;
                        }
                    } else {
                        throw new IllegalStateException("MockNavigationView don't support LayoutParams of " + marginLayoutParams.getClass());
                    }
                    if (d2.left > 0 || d2.right > 0) {
                        z = true;
                    }
                    if (z) {
                        marginLayoutParams.width = qol.c(windowInsetsCompat, true);
                        marginLayoutParams.height = -1;
                    } else {
                        marginLayoutParams.width = -1;
                        marginLayoutParams.height = qol.c(windowInsetsCompat, true);
                    }
                    marginLayoutParams.setMargins(-viewGroup.getPaddingLeft(), -viewGroup.getPaddingTop(), -viewGroup.getPaddingRight(), -viewGroup.getPaddingBottom());
                    setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public final int getBackgroundColor() {
        return this.f14018a;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        ViewGroup viewGroup;
        super.onAttachedToWindow();
        a(ViewCompat.getRootWindowInsets(this));
        ViewCompat.setOnApplyWindowInsetsListener(this, new tg0(this, 4));
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.setOnHierarchyChangeListener(new c(this));
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ViewGroup viewGroup;
        super.onDetachedFromWindow();
        ViewCompat.setOnApplyWindowInsetsListener(this, null);
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.setOnHierarchyChangeListener(null);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f14018a = i;
        super.setBackgroundColor(i);
    }

    public final void setBackgroundColorSmooth(int i) {
        int i2 = this.f14018a;
        if (i2 == i) {
            UILog.b("MockNavigationView", "setBackgroundColorSmooth. same color, skip. color=" + Color.valueOf(i));
            return;
        }
        ViewPropertyAnimator animate = animate();
        animate.setInterpolator(getColorAnimInterpolator());
        animate.setUpdateListener(new ValueAnimator.AnimatorUpdateListener(i2, i) { // from class: com.oplus.aiunit.vision.o1d
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i3 = MockNavigationBar.d;
                MockNavigationBar mockNavigationBar = MockNavigationBar.this;
                Intrinsics.checkNotNullParameter(mockNavigationBar, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                mockNavigationBar.setBackgroundColor(ColorUtils.blendARGB(this.b, this.c, ((Float) animatedValue).floatValue()));
            }
        });
        animate.start();
    }

    @Override // android.view.View
    @Deprecated(message = "Deprecated", replaceWith = @ReplaceWith(expression = "super.setBackgroundColor(color)", imports = {"android.view.View"}))
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MockNavigationBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MockNavigationBar(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MockNavigationBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt.lazy(b.INSTANCE);
        setBackgroundColor(this.f14018a);
        this.c = LazyKt.lazy(a.INSTANCE);
    }
}
