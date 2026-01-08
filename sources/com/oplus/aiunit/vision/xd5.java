package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailGestureDetector.kt */
/* loaded from: classes9.dex */
public final class xd5 extends Lambda implements Function0<String> {
    final /* synthetic */ MotionEvent $event;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xd5(MotionEvent motionEvent) {
        super(0);
        this.$event = motionEvent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onTouchEvent] event = " + this.$event;
    }
}
