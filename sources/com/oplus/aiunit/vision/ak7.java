package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ExportVideoOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.ExportVideoOperation", f = "ExportVideoOperation.kt", i = {0}, l = {EventType.SCENE_SHORT_VIDEO}, m = "exportVideoFile", n = {"this"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class ak7 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ tj7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ak7(tj7 tj7, Continuation<? super ak7> continuation) {
        super(continuation);
        this.this$0 = tj7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return tj7.z(this.this$0, null, null, this);
    }
}
