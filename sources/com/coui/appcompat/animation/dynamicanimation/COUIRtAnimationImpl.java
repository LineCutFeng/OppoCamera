package com.coui.appcompat.animation.dynamicanimation;

import com.oplus.view.IRtAnimationTarget;

/* loaded from: classes5.dex */
public class COUIRtAnimationImpl implements IRtAnimationTarget {
    private final COUISpringAnimation mSpringAnimation;

    public COUIRtAnimationImpl(COUISpringAnimation cOUISpringAnimation) {
        this.mSpringAnimation = cOUISpringAnimation;
    }

    public void animateToFinalPosition(float f) {
        this.mSpringAnimation.animateToFinalPosition(f);
    }

    public void cancel() {
        this.mSpringAnimation.cancel();
    }

    public boolean doFrame(long j) {
        return this.mSpringAnimation.doAnimationFrame(j);
    }

    public void end() {
        this.mSpringAnimation.skipToEnd();
    }

    public boolean isRunning() {
        return this.mSpringAnimation.isRunning();
    }

    public void setAnimationHandler() {
        this.mSpringAnimation.setEnableNonMainThread(true);
        this.mSpringAnimation.setAnimationHandler(COUIRtAnimationHandler.getInstance());
    }

    public void skipToEnd() {
        this.mSpringAnimation.skipToEnd();
    }

    public void start() {
        this.mSpringAnimation.start();
    }
}
