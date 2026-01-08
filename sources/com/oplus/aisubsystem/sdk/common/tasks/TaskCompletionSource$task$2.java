package com.oplus.aisubsystem.sdk.common.tasks;

import com.oplus.aisubsystem.sdk.common.tasks.impl.TaskImpl;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/oplus/aisubsystem/sdk/common/tasks/impl/TaskImpl;", "TResult", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TaskCompletionSource$task$2 extends Lambda implements Function0<TaskImpl<TResult>> {
    public static final TaskCompletionSource$task$2 INSTANCE = new TaskCompletionSource$task$2();

    public TaskCompletionSource$task$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final TaskImpl<TResult> invoke() {
        return new TaskImpl<>();
    }
}
