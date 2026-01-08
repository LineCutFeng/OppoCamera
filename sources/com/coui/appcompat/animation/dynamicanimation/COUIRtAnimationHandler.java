package com.coui.appcompat.animation.dynamicanimation;

import com.coui.appcompat.animation.dynamicanimation.COUIAnimationHandler;

/* loaded from: classes5.dex */
public class COUIRtAnimationHandler extends COUIAnimationHandler {
    public static final ThreadLocal<COUIRtAnimationHandler> sAnimatorHandler = new ThreadLocal<>();

    public static COUIRtAnimationHandler getInstance() {
        ThreadLocal<COUIRtAnimationHandler> threadLocal = sAnimatorHandler;
        if (threadLocal.get() == null) {
            threadLocal.set(new COUIRtAnimationHandler());
        }
        return threadLocal.get();
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIAnimationHandler
    public /* bridge */ /* synthetic */ void setProvider(COUIAnimationHandler.AnimationFrameCallbackProvider animationFrameCallbackProvider) {
        super.setProvider(animationFrameCallbackProvider);
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIAnimationHandler
    public void removeCallback(COUIAnimationHandler.AnimationFrameCallback animationFrameCallback) {
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIAnimationHandler
    public void addAnimationFrameCallback(COUIAnimationHandler.AnimationFrameCallback animationFrameCallback, long j) {
    }
}
