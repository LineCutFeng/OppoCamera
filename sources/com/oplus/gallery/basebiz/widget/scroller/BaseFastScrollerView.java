package com.oplus.gallery.basebiz.widget.scroller;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import com.oplus.aiunit.vision.dq5;
import com.oplus.aiunit.vision.iyi;
import com.oplus.aiunit.vision.nln;
import com.oplus.gallery.basebiz.widget.BlurButtonWrapperView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseFastScrollerView.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/scroller/BaseFastScrollerView;", "Landroid/widget/FrameLayout;", "Lcom/oplus/aiunit/vision/dq5;", "", "visibility", "", "setVisibility", "setVisibilityWithoutAnimation", "Landroid/view/View;", "getScrollerImgView", "()Landroid/view/View;", "scrollerImgView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseFastScrollerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseFastScrollerView.kt\ncom/oplus/gallery/basebiz/widget/scroller/BaseFastScrollerView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,173:1\n260#2:174\n260#2:175\n260#2:176\n*S KotlinDebug\n*F\n+ 1 BaseFastScrollerView.kt\ncom/oplus/gallery/basebiz/widget/scroller/BaseFastScrollerView\n*L\n70#1:174\n84#1:175\n138#1:176\n*E\n"})
/* loaded from: classes8.dex */
public abstract class BaseFastScrollerView extends FrameLayout implements dq5 {
    public static final PathInterpolator b = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f13529a;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseFastScrollerView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void a(int i) {
        super.setVisibility(i);
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void dispatchSetPressed(boolean z) {
        super.dispatchSetPressed(z);
        b(!z);
    }

    @Override // android.view.View, android.view.ViewGroup
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Integer num;
        boolean z;
        super.dispatchTouchEvent(motionEvent);
        if (motionEvent != null) {
            num = Integer.valueOf(motionEvent.getAction());
        } else {
            num = null;
        }
        if ((num != null && num.intValue() == 3) || (num != null && num.intValue() == 1)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            setPressed(false);
        } else if (num != null && num.intValue() == 0) {
            setPressed(true);
        }
        return true;
    }

    public abstract View getScrollerImgView();

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2 = true;
        if (getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (getAlpha() != 0.0f) {
                z2 = false;
            }
            if (!z2) {
                Iterator it = this.f13529a.iterator();
                while (it.hasNext()) {
                    ((dq5) it.next()).onTouch(motionEvent);
                }
                onTouch(motionEvent);
                return super.onTouchEvent(motionEvent);
            }
        }
        return false;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        boolean z;
        BlurButtonWrapperView blurButtonWrapperView;
        PathInterpolator pathInterpolator = b;
        boolean z2 = false;
        if (i == 0) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                super.setVisibility(0);
                View scrollerImgView = getScrollerImgView();
                if (scrollerImgView instanceof BlurButtonWrapperView) {
                    blurButtonWrapperView = (BlurButtonWrapperView) scrollerImgView;
                } else {
                    blurButtonWrapperView = null;
                }
                if (blurButtonWrapperView != null) {
                    nln.c(blurButtonWrapperView, true, 0.0f, 0, 6);
                }
                setAlpha(0.0f);
                ViewPropertyAnimator animate = animate();
                animate.alpha(1.0f);
                animate.setDuration(350);
                animate.setInterpolator(pathInterpolator);
                animate.start();
                return;
            }
            return;
        }
        if (getVisibility() == 0) {
            z2 = true;
        }
        if (z2) {
            ViewPropertyAnimator animate2 = animate();
            animate2.alpha(0.0f);
            animate2.setDuration(350);
            animate2.setInterpolator(pathInterpolator);
            animate2.withEndAction(new iyi(i, 1, this));
            animate2.start();
        }
    }

    public void setVisibilityWithoutAnimation(int i) {
        super.setVisibility(i);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseFastScrollerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BaseFastScrollerView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseFastScrollerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13529a = new ArrayList();
    }

    public void b(boolean z) {
    }

    @Override // com.oplus.aiunit.vision.dq5
    public void onTouch(MotionEvent motionEvent) {
    }
}
