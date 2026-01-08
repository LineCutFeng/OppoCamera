package com.oplus.gallery.foundation.ui.widget.pullrefresh;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.aiunit.vision.b9;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.ui.R$id;
import com.oplus.gallery.foundation.ui.R$layout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: DefaultFooter.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00068\u0016@RX\u000e¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/oplus/gallery/foundation/ui/widget/pullrefresh/DefaultFooter;", "Lcom/oplus/gallery/foundation/ui/widget/pullrefresh/BaseLoadingView;", "Landroid/view/ViewGroup;", "parent", "", "setParent", "", "c", "I", "getDistanceBeginAnimation", "()I", "setDistanceBeginAnimation", "(I)V", "distanceBeginAnimation", "<set-?>", "e", "getLoadingViewHeight", "loadingViewHeight", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class DefaultFooter extends BaseLoadingView {
    public static final /* synthetic */ int i = 0;
    public int c;
    public int d;
    public final int e;
    public float f;
    public final boolean g;
    public final EffectiveAnimationView h;

    public /* synthetic */ DefaultFooter(Context context) {
        this(context, null, 0);
    }

    @Override // com.oplus.gallery.foundation.ui.widget.pullrefresh.BaseLoadingView
    public final boolean a() {
        int i2 = this.d;
        if ((i2 != 2 && i2 != 3) || this.f < ((float) getLoadingViewHeight())) {
            return false;
        }
        this.d = 3;
        this.h.clearAnimation();
        return true;
    }

    @Override // com.oplus.gallery.foundation.ui.widget.pullrefresh.BaseLoadingView
    public final boolean b() {
        boolean z;
        if (this.d != 3) {
            return false;
        }
        if (this.f == ((float) getDragDistanceThreshold())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.foundation.ui.widget.pullrefresh.BaseLoadingView
    public final void c(float f) {
        float abs = Math.abs(f);
        this.f = abs;
        if (getCanTranslation()) {
            setTranslationY(f);
        }
        if (this.d != 3) {
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            EffectiveAnimationView effectiveAnimationView = this.h;
            if (i2 >= 0) {
                this.d = 1;
                effectiveAnimationView.setVisibility(0);
                effectiveAnimationView.setRotation(270.0f);
                if (effectiveAnimationView.isAnimating()) {
                    effectiveAnimationView.pauseAnimation();
                }
                effectiveAnimationView.setProgress(0.0f);
            }
            if (this.d == 1) {
                if (abs > ((float) this.c)) {
                    int dragDistanceThreshold = getDragDistanceThreshold();
                    int i3 = this.c;
                    float coerceAtLeast = (RangesKt.coerceAtLeast(RangesKt.coerceAtMost((abs - ((float) i3)) / ((float) (dragDistanceThreshold - i3)), 1.0f), 0.0f) * 90.0f) + 270.0f;
                    if (!effectiveAnimationView.isAnimating()) {
                        effectiveAnimationView.setRotation(coerceAtLeast);
                    }
                }
                if (abs >= ((float) getDragDistanceThreshold())) {
                    this.d = 2;
                    if (this.g) {
                        performHapticFeedback(302);
                    } else {
                        performHapticFeedback(301);
                    }
                    effectiveAnimationView.setVisibility(0);
                }
            }
            if (this.d == 2) {
                effectiveAnimationView.setRotation((abs - ((float) getDragDistanceThreshold())) / ((float) 2));
                if (abs <= ((float) getDragDistanceThreshold())) {
                    this.d = 1;
                    effectiveAnimationView.setVisibility(0);
                }
            }
        }
    }

    @Override // com.oplus.gallery.foundation.ui.widget.pullrefresh.BaseLoadingView
    public final boolean d() {
        if (this.d == 3) {
            return true;
        }
        return false;
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Intrinsics.checkNotNullParameter(sparseArray, "sparseArray");
    }

    @Override // com.oplus.gallery.foundation.ui.widget.pullrefresh.BaseLoadingView
    public final void e() {
        this.d = 4;
        EffectiveAnimationView effectiveAnimationView = this.h;
        effectiveAnimationView.clearAnimation();
        effectiveAnimationView.setVisibility(0);
    }

    @Override // com.oplus.gallery.foundation.ui.widget.pullrefresh.BaseLoadingView
    public final void f() {
        this.h.postDelayed(new b9(this, 2), 100);
    }

    public final int getDistanceBeginAnimation() {
        return this.c;
    }

    @Override // com.oplus.gallery.foundation.ui.widget.pullrefresh.BaseLoadingView
    public int getLoadingViewHeight() {
        return this.e;
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.d == 3) {
            this.h.resumeAnimation();
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EffectiveAnimationView effectiveAnimationView = this.h;
        if (effectiveAnimationView.isAnimating()) {
            effectiveAnimationView.pauseAnimation();
        }
    }

    public final void setDistanceBeginAnimation(int i2) {
        this.c = i2;
    }

    @Override // com.oplus.gallery.foundation.ui.widget.pullrefresh.BaseLoadingView
    public void setParent(ViewGroup viewGroup) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        if (viewGroup != null) {
            viewGroup.addView(this, layoutParams);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultFooter(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        Integer valueOf = resources != null ? Integer.valueOf(resources.getDimensionPixelSize(R$dimen.default_footer_loading_height)) : null;
        Intrinsics.checkNotNull(valueOf);
        this.e = valueOf.intValue();
        this.c = getLoadingViewHeight();
        setDragDistanceThreshold(getLoadingViewHeight() * 2);
        this.d = 1;
        View inflate = LayoutInflater.from(context).inflate(R$layout.pull_refresh_footer_default, (ViewGroup) this, false);
        addView(inflate, new FrameLayout.LayoutParams(-1, getLoadingViewHeight()));
        View findViewById = inflate.findViewById(R$id.pull_up_refresh_loading_view);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) findViewById;
        this.h = effectiveAnimationView;
        this.g = VibrateUtils.isLinearMotorVersion(context);
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        if (COUIDarkModeUtil.isNightMode(context)) {
            effectiveAnimationView.setAnimation("pull_up_loading_night.json");
        } else {
            effectiveAnimationView.setAnimation("pull_up_loading.json");
        }
        effectiveAnimationView.setRotation(270.0f);
    }
}
