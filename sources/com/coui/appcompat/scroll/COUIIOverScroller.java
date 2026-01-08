package com.coui.appcompat.scroll;

import android.view.animation.Interpolator;

/* loaded from: classes5.dex */
public interface COUIIOverScroller {
    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    void abortAnimation();

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    boolean computeScrollOffset();

    void fling(int i, int i2, int i3, int i4);

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8);

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10);

    int getCOUICurrX();

    int getCOUICurrY();

    int getCOUIFinalX();

    int getCOUIFinalY();

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    float getCurrVelocity();

    float getCurrVelocityX();

    float getCurrVelocityY();

    boolean isCOUIFinished();

    boolean isScrollingInDirection(float f, float f2);

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    void notifyHorizontalEdgeReached(int i, int i2, int i3);

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    void notifyVerticalEdgeReached(int i, int i2, int i3);

    void setCOUIFriction(float f);

    void setCurrVelocityX(float f);

    void setCurrVelocityY(float f);

    void setFinalX(int i);

    void setFinalY(int i);

    void setFlingFriction(float f);

    void setInterpolator(Interpolator interpolator);

    void setIsScrollView(boolean z);

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    boolean springBack(int i, int i2, int i3, int i4, int i5, int i6);

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    void startScroll(int i, int i2, int i3, int i4);

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    void startScroll(int i, int i2, int i3, int i4, int i5);

    default void setDurationRatio(float f) {
    }

    default void setVelocityXRatio(float f) {
    }

    default void setVelocityYRatio(float f) {
    }
}
