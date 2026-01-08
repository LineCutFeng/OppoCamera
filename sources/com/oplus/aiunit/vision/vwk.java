package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotGesture.kt */
/* loaded from: classes10.dex */
public final class vwk extends Lambda implements Function1<Integer, Boolean> {
    final /* synthetic */ MotionEvent $event;
    final /* synthetic */ gwk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vwk(gwk gwk, MotionEvent motionEvent) {
        super(1);
        this.this$0 = gwk;
        this.$event = motionEvent;
    }

    public final Boolean invoke(int i) {
        return this.this$0.d.invoke(Integer.valueOf(i), this.$event);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
        return invoke(num.intValue());
    }
}
