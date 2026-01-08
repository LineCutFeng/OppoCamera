package com.oplus.gallery.photo_page.widget.menu;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import com.coui.appcompat.state.COUIMaskRippleDrawable;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MenuAnimateView.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0012\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/oplus/gallery/photo_page/widget/menu/MenuAnimateView;", "Landroid/widget/FrameLayout;", "Lcom/oplus/anim/EffectiveAnimationView;", "getEffectiveAnimation$photo_page_opporealmeDeviceallDomesticApilevelallRelease", "()Lcom/oplus/anim/EffectiveAnimationView;", "getEffectiveAnimation", "", "assetName", "", "setAnimation$photo_page_opporealmeDeviceallDomesticApilevelallRelease", "(Ljava/lang/String;)V", "setAnimation", "", "startFrame", "setMinFrame$photo_page_opporealmeDeviceallDomesticApilevelallRelease", "(I)V", "setMinFrame", "endFrame", "setMaxFrame$photo_page_opporealmeDeviceallDomesticApilevelallRelease", "setMaxFrame", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MenuAnimateView extends FrameLayout {
    public static final /* synthetic */ int b = 0;

    /* renamed from: a  reason: collision with root package name */
    public final EffectiveAnimationView f14663a;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MenuAnimateView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final EffectiveAnimationView getEffectiveAnimation$photo_page_opporealmeDeviceallDomesticApilevelallRelease() {
        return this.f14663a;
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EffectiveAnimationView effectiveAnimationView = this.f14663a;
        effectiveAnimationView.cancelAnimation();
        effectiveAnimationView.removeAllAnimatorListeners();
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        int action = motionEvent.getAction();
        if (action == 0) {
            setPressed(true);
        } else if (action == 1 || action == 3) {
            setPressed(false);
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setAnimation$photo_page_opporealmeDeviceallDomesticApilevelallRelease(String str) {
        Intrinsics.checkNotNullParameter(str, "assetName");
        EffectiveAnimationView effectiveAnimationView = this.f14663a;
        effectiveAnimationView.setRepeatCount(1);
        effectiveAnimationView.setAnimation(str);
    }

    public final void setMaxFrame$photo_page_opporealmeDeviceallDomesticApilevelallRelease(int i) {
        this.f14663a.setMaxFrame(i);
    }

    public final void setMinFrame$photo_page_opporealmeDeviceallDomesticApilevelallRelease(int i) {
        this.f14663a.setMinFrame(i);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MenuAnimateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MenuAnimateView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MenuAnimateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.photo_page_view_menu_animate, (ViewGroup) this, true);
        View findViewById = findViewById(R$id.ev_content);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) findViewById;
        this.f14663a = effectiveAnimationView;
        effectiveAnimationView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        effectiveAnimationView.setClickable(false);
        COUIMaskRippleDrawable cOUIMaskRippleDrawable = new COUIMaskRippleDrawable(context);
        cOUIMaskRippleDrawable.setCircleRippleMask(COUIMaskRippleDrawable.getMaskRippleRadiusByType(context, 0));
        setBackground(cOUIMaskRippleDrawable);
    }
}
