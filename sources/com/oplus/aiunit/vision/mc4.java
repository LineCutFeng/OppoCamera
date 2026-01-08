package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: CollageNotificationViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.notification.CollageNotificationViewBinder", f = "CollageNotificationViewBinder.kt", i = {0}, l = {EventType.SCENE_MODE_VIDEO}, m = "onLoadingStateChanged", n = {"dialogDismissCallback"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class mc4 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ pc4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mc4(pc4 pc4, Continuation<? super mc4> continuation) {
        super(continuation);
        this.this$0 = pc4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return pc4.a(this.this$0, null, null, null, null, null, null, null, this);
    }
}
