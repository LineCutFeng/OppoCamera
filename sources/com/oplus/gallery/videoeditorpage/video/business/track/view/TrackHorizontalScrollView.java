package com.oplus.gallery.videoeditorpage.video.business.track.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.HorizontalScrollView;
import androidx.annotation.NonNull;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.cz0;
import com.oplus.aiunit.vision.ebe;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pl2;
import com.oplus.aiunit.vision.u61;
import com.oplus.aiunit.vision.ymm;
import com.oplus.aiunit.vision.zmm;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.ScrollMode;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class TrackHorizontalScrollView extends HorizontalScrollView {
    public static final /* synthetic */ int m = 0;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f15817a;
    public ebe b;
    public boolean c;
    public boolean d;
    public int e;
    public COUISpringAnimation f;
    public COUIDynamicAnimation.OnAnimationUpdateListener g;
    public COUIDynamicAnimation.OnAnimationEndListener h;
    public ScrollMode i;
    public Handler j;
    public a k;
    public int l;

    /* loaded from: classes11.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TrackHorizontalScrollView trackHorizontalScrollView = TrackHorizontalScrollView.this;
            if (!trackHorizontalScrollView.isAttachedToWindow() || trackHorizontalScrollView.j == null) {
                kg8.b("TrackHorizontalScrollView", 3, "[mCheckScrollEnd] return, mScrollHandler: " + trackHorizontalScrollView.j);
            } else if (trackHorizontalScrollView.getScrollX() == trackHorizontalScrollView.e) {
                trackHorizontalScrollView.b();
            } else {
                trackHorizontalScrollView.e = trackHorizontalScrollView.getScrollX();
                trackHorizontalScrollView.j.postDelayed(this, 100);
            }
        }
    }

    public TrackHorizontalScrollView(Context context) {
        super(context);
        this.f15817a = ResourceUtils.e(getContext());
        this.c = false;
        this.d = false;
        this.e = -1;
        this.g = new zmm(this);
        this.h = new ymm(this);
        this.i = ScrollMode.MOVE;
        this.j = new Handler(Looper.getMainLooper());
        this.k = new a();
        this.l = 0;
    }

    public static /* synthetic */ void a(TrackHorizontalScrollView trackHorizontalScrollView, boolean z, float f, float f2) {
        trackHorizontalScrollView.getClass();
        kg8.b("TrackHorizontalScrollView", 3, "[smoothScrollToX] end: b = " + z + ", v = " + f + ", v1 = " + f2);
        trackHorizontalScrollView.i = ScrollMode.SMOOTH;
        trackHorizontalScrollView.d();
    }

    public final void b() {
        kg8.b("TrackHorizontalScrollView", 3, "[endScroll] endX: " + c(this.e) + ", mode = " + this.i);
        ebe ebe = this.b;
        if (ebe != null) {
            ebe.h(this.i);
        }
        this.e = -1;
        this.c = false;
        this.d = false;
        this.i = ScrollMode.NONE;
        COUISpringAnimation cOUISpringAnimation = this.f;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.removeUpdateListener(this.g);
            this.f.removeEndListener(this.h);
        }
    }

    public final int c(int i) {
        if (this.f15817a) {
            return this.l - i;
        }
        return i;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void computeScroll() {
        super.computeScroll();
        if (this.d) {
            this.i = ScrollMode.FLING;
            d();
        }
    }

    public final void d() {
        if (this.j != null && this.k != null && isAttachedToWindow() && getWindowToken() != null) {
            this.j.removeCallbacks(this.k);
            this.e = getScrollX();
            this.j.postDelayed(this.k, 100);
        }
    }

    public final void e(int i, ScrollMode scrollMode) {
        this.i = scrollMode;
        if (scrollMode != ScrollMode.NONE) {
            kg8.b("TrackHorizontalScrollView", 3, "[scrollToXByMode] startX = " + c(getScrollX()) + ", x = " + i + ", mode = " + scrollMode);
            ScrollMode scrollMode2 = ScrollMode.SMOOTH;
            if (scrollMode == scrollMode2) {
                f(i);
            } else {
                scrollTo(c(i), 0);
            }
            if (scrollMode != ScrollMode.FLING && scrollMode != scrollMode2 && scrollMode != ScrollMode.MOVE) {
                d();
            }
        }
    }

    public final void f(int i) {
        COUISpringAnimation cOUISpringAnimation = this.f;
        if (cOUISpringAnimation != null && cOUISpringAnimation.isRunning()) {
            this.f.removeUpdateListener(this.g);
            this.f.removeEndListener(this.h);
            this.f.cancel();
            this.j.removeCallbacks(this.k);
        }
        int scrollX = getScrollX();
        int c = c(i);
        if (scrollX != c) {
            kg8.b("TrackHorizontalScrollView", 3, "[smoothScrollToX] startX = " + c(getScrollX()) + ", x = " + i);
            this.i = ScrollMode.SMOOTH;
            HashMap<COUISpringAnimation, COUIDynamicAnimation.OnAnimationEndListener> hashMap = cz0.f3051a;
            COUIDynamicAnimation.ViewProperty viewProperty = COUIDynamicAnimation.SCROLL_X;
            float f = (float) c;
            Intrinsics.checkNotNullParameter(viewProperty, "viewProperty");
            Intrinsics.checkNotNullParameter(this, "view");
            COUISpringAnimation startValue = new COUISpringAnimation(this, viewProperty, f).setStartVelocity(0.0f).setSpring(new COUISpringForce().setBounce(0.0f).setResponse(0.4f).setFinalPosition(f)).setStartValue((float) scrollX);
            Intrinsics.checkNotNull(startValue);
            COUISpringAnimation addEndListener = startValue.addUpdateListener(this.g).addEndListener(this.h);
            this.f = addEndListener;
            addEndListener.start();
        }
    }

    @Override // android.widget.HorizontalScrollView
    public final void fling(int i) {
        super.fling(i);
        this.d = true;
        this.i = ScrollMode.FLING;
        this.j.removeCallbacks(this.k);
        kg8.b("TrackHorizontalScrollView", 3, "[fling] startX = " + c(getScrollX()) + ", velocityX = " + i);
    }

    public final void g() {
        kg8.b("TrackHorizontalScrollView", 3, "[stopScroll] stopX = " + c(getScrollX()) + ", mode = " + this.i);
        super.fling(0);
        d();
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        COUISpringAnimation cOUISpringAnimation = this.f;
        if (cOUISpringAnimation != null) {
            if (cOUISpringAnimation.isRunning()) {
                this.f.cancel();
            }
            this.f.removeUpdateListener(this.g);
            this.f.removeEndListener(this.h);
        }
        Handler handler = this.j;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.j = null;
        }
        this.k = null;
        this.b = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.c = false;
            this.d = false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        boolean z;
        super.onScrollChanged(i, i2, i3, i4);
        int c = c(i);
        int c2 = c(i3);
        ebe ebe = this.b;
        if (ebe != null) {
            ScrollMode scrollMode = this.i;
            if (c - c2 < 0) {
                z = true;
            } else {
                z = false;
            }
            ebe.A(c, scrollMode, z);
        }
        StringBuilder a2 = bl2.a("[onScrollChanged] x: ", i3, " -> ", i, ", flipX: ");
        u61.b(a2, c2, " -> ", c, ", model = ");
        a2.append(this.i);
        kg8.b("TrackHorizontalScrollView", 3, a2.toString());
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            this.c = false;
            this.d = false;
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 1) {
            this.c = false;
            this.d = false;
            this.i = ScrollMode.MOVE;
            d();
        } else if (action == 2) {
            if (!this.c) {
                this.j.removeCallbacks(this.k);
                ScrollMode scrollMode = this.i;
                if (!(scrollMode == ScrollMode.MOVE || scrollMode == ScrollMode.NONE)) {
                    b();
                }
                ebe ebe = this.b;
                if (ebe != null) {
                    ebe.onBegin();
                }
            }
            this.c = true;
            this.d = false;
            this.i = ScrollMode.MOVE;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setMaxScrollSize(int i) {
        this.l = i;
    }

    public void setOnScrollingListener(ebe ebe) {
        this.b = ebe;
    }

    public TrackHorizontalScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15817a = ResourceUtils.e(getContext());
        this.c = false;
        this.d = false;
        this.e = -1;
        this.g = new pl2(this, 1);
        this.h = new ymm(this);
        this.i = ScrollMode.MOVE;
        this.j = new Handler(Looper.getMainLooper());
        this.k = new a();
        this.l = 0;
    }

    public TrackHorizontalScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15817a = ResourceUtils.e(getContext());
        this.c = false;
        this.d = false;
        this.e = -1;
        this.g = new zmm(this);
        this.h = new ymm(this);
        this.i = ScrollMode.MOVE;
        this.j = new Handler(Looper.getMainLooper());
        this.k = new a();
        this.l = 0;
    }
}
