package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSTouchEventHandler.kt */
/* loaded from: classes9.dex */
public final class s0g extends Lambda implements Function0<String> {
    final /* synthetic */ MotionEvent $event;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s0g(MotionEvent motionEvent) {
        super(0);
        this.$event = motionEvent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[processTouchEvent] actionMasked=" + MotionEvent.actionToString(this.$event.getAction()) + " downTime=" + this.$event.getDownTime() + "shortLongPressTimeout=" + h0g.o + " systemLongPressTimeout=" + h0g.p;
    }
}
