package com.oplus.gallery.foundation.ui.widget.pullrefresh;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.aiunit.vision.df8;
import com.oplus.aiunit.vision.hja;
import com.oplus.aiunit.vision.kc7;
import com.oplus.aiunit.vision.o8i;
import com.oplus.aiunit.vision.u8i;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PullLayout.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010)\u001a\u00020(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\b\b\u0002\u0010,\u001a\u00020\u0013¢\u0006\u0004\b-\u0010.J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006J\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0006R*\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\"\u0010#\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR\"\u0010'\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001a¨\u0006/"}, d2 = {"Lcom/oplus/gallery/foundation/ui/widget/pullrefresh/PullLayout;", "Landroid/widget/FrameLayout;", "Lcom/oplus/aiunit/vision/kc7;", "forwardingHelper", "", "setEventForwardingHelper", "", "isFooter", "setIsFooter", "Lcom/oplus/aiunit/vision/o8i;", "pullCallBack", "setPullCallBack", "", "dampingCoefficient", "setDampingCoefficient", "disallowBounce", "setDisallowBounce", "able", "setDispatchAble", "", "value", "v", "I", "getHeaderDragDistanceThreshold", "()I", "setHeaderDragDistanceThreshold", "(I)V", "headerDragDistanceThreshold", "y", "getFooterDragDistanceThreshold", "setFooterDragDistanceThreshold", "footerDragDistanceThreshold", MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, "getDragDistanceThreshold", "setDragDistanceThreshold", "dragDistanceThreshold", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getMaxDragDistance", "setMaxDragDistance", "maxDragDistance", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class PullLayout extends FrameLayout {
    public int A;
    public kc7 B;
    public o8i C;

    /* renamed from: a */
    public final Scroller f14048a;
    public float b;
    public float c;
    public float d;
    public float e;
    public int f;
    public float g;
    public boolean h;
    public boolean i;
    public float j;
    public float k;
    public hja l;
    public View m;
    public BaseLoadingView n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public BaseLoadingView t;
    public boolean u;
    public int v;
    public BaseLoadingView w;
    public boolean x;
    public int y;
    public int z;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PullLayout(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void setRefreshCompleted$lambda$2(PullLayout pullLayout) {
        Intrinsics.checkNotNullParameter(pullLayout, "this$0");
        pullLayout.f14048a.startScroll(0, pullLayout.getScrollY(), 0, -pullLayout.getScrollY(), 500);
        pullLayout.invalidate();
    }

    public final void b() {
        BaseLoadingView baseLoadingView = this.n;
        if (baseLoadingView != null) {
            baseLoadingView.e();
        }
        this.q = false;
        this.i = false;
        if (this.r) {
            this.e = 0.0f;
            BaseLoadingView baseLoadingView2 = this.n;
            if (baseLoadingView2 != null) {
                baseLoadingView2.c(0.0f);
                return;
            }
            return;
        }
        BaseLoadingView baseLoadingView3 = this.n;
        if (baseLoadingView3 != null) {
            baseLoadingView3.post(new df8(this, 3));
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (!this.i) {
            Scroller scroller = this.f14048a;
            if (scroller.computeScrollOffset()) {
                this.e = -((float) scroller.getCurrY());
                scrollTo(0, scroller.getCurrY());
                invalidate();
                BaseLoadingView baseLoadingView = this.n;
                if (baseLoadingView != null) {
                    baseLoadingView.c(this.e);
                    if (baseLoadingView.b() && !this.q) {
                        if (this.o) {
                            o8i o8i = this.C;
                            if (o8i != null) {
                                o8i.a();
                            }
                        } else {
                            o8i o8i2 = this.C;
                            if (o8i2 != null) {
                                o8i2.b();
                            }
                        }
                        this.i = true;
                        this.q = true;
                    }
                    if (!this.o) {
                        baseLoadingView.setOutlineProvider(new u8i(this, baseLoadingView));
                        baseLoadingView.setClipToOutline(true);
                    }
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:95:0x013b, code lost:
        if (r0 != false) goto L_0x0140;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x014d  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0143  */
    @Override // android.view.View, android.view.ViewGroup
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r10) {
        /*
        // Method dump skipped, instructions count: 656
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.ui.widget.pullrefresh.PullLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final int getDragDistanceThreshold() {
        return this.z;
    }

    public final int getFooterDragDistanceThreshold() {
        return this.y;
    }

    public final int getHeaderDragDistanceThreshold() {
        return this.v;
    }

    public final int getMaxDragDistance() {
        return this.A;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        Intrinsics.checkNotNullParameter(motionEvent, "ev");
        int action = motionEvent.getAction();
        if (action != 1 && action != 3) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (this.e == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        setClickable(true);
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            if (getChildAt(i5) != null && !getChildAt(i5).isClickable()) {
                getChildAt(i5).setClickable(true);
            }
        }
        this.j = (float) i2;
    }

    public final void setDampingCoefficient(float f) {
        this.k = f;
    }

    public final void setDisallowBounce(boolean z) {
        this.r = z;
    }

    public final void setDispatchAble(boolean z) {
        this.s = z;
    }

    public final void setDragDistanceThreshold(int i) {
        this.z = i;
    }

    public final void setEventForwardingHelper(kc7 kc7) {
        this.B = kc7;
    }

    public final void setFooterDragDistanceThreshold(int i) {
        this.y = i;
        BaseLoadingView baseLoadingView = this.w;
        if (baseLoadingView != null) {
            baseLoadingView.setDragDistanceThreshold(i);
        }
    }

    public final void setHeaderDragDistanceThreshold(int i) {
        this.v = i;
        BaseLoadingView baseLoadingView = this.t;
        if (baseLoadingView != null) {
            baseLoadingView.setDragDistanceThreshold(i);
        }
    }

    public final void setIsFooter(boolean z) {
        this.o = z;
    }

    public final void setMaxDragDistance(int i) {
        this.A = i;
    }

    public final void setPullCallBack(o8i o8i) {
        this.C = o8i;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PullLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PullLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PullLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = 2.5f;
        this.s = true;
        this.f14048a = new Scroller(context, new COUIMoveEaseInterpolator());
        ViewConfiguration.get(context).getScaledPagingTouchSlop();
    }
}
