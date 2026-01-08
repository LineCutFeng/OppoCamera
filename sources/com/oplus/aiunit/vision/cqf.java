package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsOverlayTouchEventHandler.kt */
/* loaded from: classes9.dex */
public final class cqf extends Lambda implements Function0<String> {
    final /* synthetic */ MotionEvent $event;
    final /* synthetic */ int $statusBarHeight;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cqf(MotionEvent motionEvent, int i) {
        super(0);
        this.$event = motionEvent;
        this.$statusBarHeight = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<updateCanInterceptDetailsSlideDown> event.y=" + this.$event.getY() + " statusBarHeight=" + this.$statusBarHeight;
    }
}
