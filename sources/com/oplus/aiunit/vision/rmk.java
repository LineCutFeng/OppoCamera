package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SidePaneViewDataBinding.kt */
/* loaded from: classes5.dex */
public final class rmk extends Lambda implements Function0<String> {
    final /* synthetic */ MotionEvent $event;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rmk(MotionEvent motionEvent) {
        super(0);
        this.$event = motionEvent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onTouch " + this.$event.getAction();
    }
}
