package com.oplus.aiunit.vision;

import com.oplus.interconnect.share.sdk.data.TaskResult;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperSharingAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class xgl extends Lambda implements Function1<TaskResult, TaskResult> {
    final /* synthetic */ wgl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xgl(wgl wgl) {
        super(1);
        this.this$0 = wgl;
    }

    public final TaskResult invoke(TaskResult taskResult) {
        kg8.b("SuperSharingAbility", 3, "[on] register share on result: " + taskResult);
        this.this$0.e.set(null);
        return taskResult;
    }
}
