package com.oplus.gallery.videoeditorpage.widget;

import android.animation.AnimatorSet;
import android.view.Display;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.coui.appcompat.animation.COUIPhysicalAnimationUtil;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.videoeditorpage.widget.RuleScrollerView;

/* compiled from: RuleScrollerView.java */
/* loaded from: classes11.dex */
public final class b implements GestureDetector.OnGestureListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RuleScrollerView f15908a;

    public b(RuleScrollerView ruleScrollerView) {
        this.f15908a = ruleScrollerView;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(@NonNull MotionEvent motionEvent) {
        RuleScrollerView.a aVar;
        RuleScrollerView ruleScrollerView = this.f15908a;
        if (ruleScrollerView.getParent() != null) {
            ruleScrollerView.getParent().requestDisallowInterceptTouchEvent(true);
        }
        ruleScrollerView.n();
        if (ruleScrollerView.a() && (aVar = ruleScrollerView.H) != null) {
            aVar.d();
        }
        AnimatorSet animatorSet = ruleScrollerView.h0;
        if (animatorSet != null && animatorSet.isRunning()) {
            ruleScrollerView.h0.cancel();
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(@NonNull MotionEvent motionEvent, @NonNull MotionEvent motionEvent2, float f, float f2) {
        int i = RuleScrollerView.u0;
        RuleScrollerView ruleScrollerView = this.f15908a;
        if (!ruleScrollerView.a()) {
            return true;
        }
        RuleScrollerView.d dVar = ruleScrollerView.c;
        int i2 = -((int) (f + 0.5f));
        int i3 = -((int) (f2 + 0.5f));
        RuleScrollerView ruleScrollerView2 = RuleScrollerView.this;
        int scrollX = ruleScrollerView2.getScrollX();
        int scrollY = ruleScrollerView2.getScrollY();
        if (ruleScrollerView2.i()) {
            i2 = 0;
            scrollX = 0;
        } else {
            i3 = 0;
            scrollY = 0;
        }
        ruleScrollerView2.Q.setInterpolator(dVar.c);
        Display display = ruleScrollerView2.getDisplay();
        if (display != null) {
            ruleScrollerView2.Q.setRefreshRate(display.getRefreshRate());
        } else {
            kg8.o("RuleScrollerView", "[fling] can't setRefreshRate because view.getDisplay() return null", null);
        }
        ruleScrollerView2.Q.fling(scrollX, scrollY, i2, i3);
        boolean isCOUIFinished = ruleScrollerView2.Q.isCOUIFinished();
        if (!isCOUIFinished) {
            if (dVar.f15896a) {
                dVar.b = true;
            } else {
                RuleScrollerView ruleScrollerView3 = RuleScrollerView.this;
                ruleScrollerView3.removeCallbacks(dVar);
                ruleScrollerView3.postOnAnimation(dVar);
            }
        }
        return !isCOUIFinished;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(@NonNull MotionEvent motionEvent, @NonNull MotionEvent motionEvent2, float f, float f2) {
        int i;
        int i2 = RuleScrollerView.u0;
        RuleScrollerView ruleScrollerView = this.f15908a;
        if (!ruleScrollerView.a()) {
            return true;
        }
        int i3 = (int) (f + 0.5f);
        int i4 = (int) (f2 + 0.5f);
        if (ruleScrollerView.g()) {
            int scrollX = ruleScrollerView.getScrollX();
            if (ruleScrollerView.i()) {
                scrollX = ruleScrollerView.getScrollY();
                i = i4;
            } else {
                i = i3;
            }
            if (scrollX > 0) {
                scrollX -= ruleScrollerView.P;
            }
            if ((scrollX < 0 && i < 0) || (scrollX > 0 && i > 0)) {
                int calcRealOverScrollDist = COUIPhysicalAnimationUtil.calcRealOverScrollDist(i, scrollX, ruleScrollerView.m0);
                if (ruleScrollerView.i()) {
                    i4 = calcRealOverScrollDist;
                } else {
                    i3 = calcRealOverScrollDist;
                }
            }
        }
        if (ruleScrollerView.i()) {
            i3 = 0;
        } else {
            i4 = 0;
        }
        ruleScrollerView.scrollBy(i3, i4);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(@NonNull MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(@NonNull MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(@NonNull MotionEvent motionEvent) {
    }
}
