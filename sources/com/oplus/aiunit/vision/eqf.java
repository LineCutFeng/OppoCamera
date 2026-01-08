package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsOverlayTouchEventHandler.kt */
/* loaded from: classes9.dex */
public final class eqf extends Lambda implements Function0<String> {
    final /* synthetic */ int $bottomNaviBarHeight;
    final /* synthetic */ MotionEvent $event;
    final /* synthetic */ int $naviBarHeight;
    final /* synthetic */ int $screenHeight;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eqf(MotionEvent motionEvent, int i, int i2, int i3) {
        super(0);
        this.$event = motionEvent;
        this.$screenHeight = i;
        this.$naviBarHeight = i2;
        this.$bottomNaviBarHeight = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<updateCanInterceptPhotoSlotSlideUp> event.y=" + this.$event.getY() + " screenHeight=" + this.$screenHeight + " naviBarHeight=" + this.$naviBarHeight + " bottomNaviBarHeight=" + this.$bottomNaviBarHeight;
    }
}
