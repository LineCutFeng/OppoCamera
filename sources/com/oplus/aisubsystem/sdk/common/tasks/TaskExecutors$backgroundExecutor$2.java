package com.oplus.aisubsystem.sdk.common.tasks;

import com.oplus.aisubsystem.sdk.common.tasks.TaskExecutors;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/oplus/aisubsystem/sdk/common/tasks/TaskExecutors$BackgroundExecutor;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TaskExecutors$backgroundExecutor$2 extends Lambda implements Function0<TaskExecutors.BackgroundExecutor> {
    public static final TaskExecutors$backgroundExecutor$2 INSTANCE = new TaskExecutors$backgroundExecutor$2();

    public TaskExecutors$backgroundExecutor$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final TaskExecutors.BackgroundExecutor invoke() {
        return new TaskExecutors.BackgroundExecutor();
    }
}
