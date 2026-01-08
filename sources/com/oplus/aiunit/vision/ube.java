package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.interconnect.share.sdk.data.TaskResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: OneTouchShareController.kt */
/* loaded from: classes8.dex */
public final class ube extends Lambda implements Function2<TaskResult, Throwable, Unit> {
    final /* synthetic */ OneTouchShareController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ube(OneTouchShareController oneTouchShareController) {
        super(2);
        this.this$0 = oneTouchShareController;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(TaskResult taskResult, Throwable th) {
        invoke(taskResult, th);
        return Unit.INSTANCE;
    }

    public final void invoke(TaskResult taskResult, Throwable th) {
        this.this$0.m(false, true);
        if (th == null) {
            kg8.b("OneTouchShareController", 3, "[replayAgentFound] share result: " + taskResult);
            return;
        }
        kg8.G(3, "OneTouchShareController", "[replayAgentFound] share error: " + th);
    }
}
