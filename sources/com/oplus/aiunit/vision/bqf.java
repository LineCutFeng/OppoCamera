package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsOverlayTouchEventHandler.kt */
/* loaded from: classes9.dex */
public final class bqf extends Lambda implements Function0<String> {
    final /* synthetic */ MotionEvent $event;
    final /* synthetic */ int $slot;
    final /* synthetic */ gqf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bqf(int i, MotionEvent motionEvent, gqf gqf) {
        super(0);
        this.$slot = i;
        this.$event = motionEvent;
        this.this$0 = gqf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<processTouchEvent> slot=" + this.$slot + " action=" + MotionEvent.actionToString(this.$event.getAction()) + " isPhotoSlotSlidingUp=" + this.this$0.g;
    }
}
