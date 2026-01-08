package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbstractItemClickProcessor.kt */
/* loaded from: classes10.dex */
public final class up extends Lambda implements Function0<String> {
    final /* synthetic */ MotionEvent $event;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public up(MotionEvent motionEvent) {
        super(0);
        this.$event = motionEvent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "processInterceptTouchEvent event:" + this.$event;
    }
}
