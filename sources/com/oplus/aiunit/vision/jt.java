package com.oplus.aiunit.vision;

import android.app.Activity;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ActivityInstanceManager.kt */
@DebugMetadata(c = "com.oplus.gallery.foundation.uikit.lifecycle.ActivityInstanceManager", f = "ActivityInstanceManager.kt", i = {}, l = {110}, m = "finishActivityAndWait", n = {}, s = {})
/* loaded from: classes9.dex */
public final class jt extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ mt<Activity> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jt(mt<Activity> mtVar, Continuation<? super jt> continuation) {
        super(continuation);
        this.this$0 = mtVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return mt.a(null, this.this$0, this);
    }
}
