package com.oplus.gallery.photoeditor.widget;

import android.animation.AnimatorSet;
import android.view.Display;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.coui.appcompat.animation.COUIPhysicalAnimationUtil;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.photoeditor.widget.RuleScrollerView;

/* compiled from: RuleScrollerView.java */
/* loaded from: classes10.dex */
public final class e implements GestureDetector.OnGestureListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RuleScrollerView f15170a;

    public e(RuleScrollerView ruleScrollerView) {
        this.f15170a = ruleScrollerView;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(@NonNull MotionEvent motionEvent) {
        RuleScrollerView.a aVar;
        RuleScrollerView ruleScrollerView = this.f15170a;
        if (ruleScrollerView.getParent() != null) {
            ruleScrollerView.getParent().requestDisallowInterceptTouchEvent(true);
        }
        ruleScrollerView.p();
        if (ruleScrollerView.a() && (aVar = ruleScrollerView.O) != null) {
            aVar.d();
        }
        AnimatorSet animatorSet = ruleScrollerView.i0;
        if (animatorSet != null && animatorSet.isRunning()) {
            ruleScrollerView.i0.cancel();
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(@NonNull MotionEvent motionEvent, @NonNull MotionEvent motionEvent2, float f, float f2) {
        int i = RuleScrollerView.v0;
        RuleScrollerView ruleScrollerView = this.f15170a;
        if (!ruleScrollerView.a()) {
            return true;
        }
        RuleScrollerView.d dVar = ruleScrollerView.d;
        int i2 = -((int) (f + 0.5f));
        int i3 = -((int) (f2 + 0.5f));
        RuleScrollerView ruleScrollerView2 = RuleScrollerView.this;
        int scrollX = ruleScrollerView2.getScrollX();
        int scrollY = ruleScrollerView2.getScrollY();
        if (ruleScrollerView2.k()) {
            i2 = 0;
            scrollX = 0;
        } else {
            i3 = 0;
            scrollY = 0;
        }
        ruleScrollerView2.R.setInterpolator(dVar.c);
        Display display = ruleScrollerView2.getDisplay();
        if (display != null) {
            ruleScrollerView2.R.setRefreshRate(display.getRefreshRate());
        } else {
            kg8.o("RuleScrollerView", "[fling] can't setRefreshRate because view.getDisplay() return null", null);
        }
        ruleScrollerView2.R.fling(scrollX, scrollY, i2, i3);
        boolean isCOUIFinished = ruleScrollerView2.R.isCOUIFinished();
        if (!isCOUIFinished) {
            if (dVar.f15160a) {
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
        float f3;
        float f4;
        int i;
        int i2 = RuleScrollerView.v0;
        RuleScrollerView ruleScrollerView = this.f15170a;
        if (!ruleScrollerView.a()) {
            return true;
        }
        if (f <= 0.0f) {
            f3 = f - 0.5f;
        } else {
            f3 = f + 0.5f;
        }
        int i3 = (int) f3;
        if (f2 <= 0.0f) {
            f4 = f2 - 0.5f;
        } else {
            f4 = f2 + 0.5f;
        }
        int i4 = (int) f4;
        if (ruleScrollerView.i()) {
            int scrollX = ruleScrollerView.getScrollX();
            if (ruleScrollerView.k()) {
                scrollX = ruleScrollerView.getScrollY();
                i = i4;
            } else {
                i = i3;
            }
            if (scrollX > 0) {
                scrollX -= ruleScrollerView.Q;
            }
            if ((scrollX < 0 && i < 0) || (scrollX > 0 && i > 0)) {
                int calcRealOverScrollDist = COUIPhysicalAnimationUtil.calcRealOverScrollDist(i, scrollX, ruleScrollerView.n0);
                if (ruleScrollerView.k()) {
                    i4 = calcRealOverScrollDist;
                } else {
                    i3 = calcRealOverScrollDist;
                }
            }
        }
        if (ruleScrollerView.k()) {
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
