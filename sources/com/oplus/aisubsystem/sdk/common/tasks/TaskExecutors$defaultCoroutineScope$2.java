package com.oplus.aisubsystem.sdk.common.tasks;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/CoroutineScope;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TaskExecutors$defaultCoroutineScope$2 extends Lambda implements Function0<CoroutineScope> {
    public static final TaskExecutors$defaultCoroutineScope$2 INSTANCE = new TaskExecutors$defaultCoroutineScope$2();

    public TaskExecutors$defaultCoroutineScope$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final CoroutineScope invoke() {
        return CoroutineScopeKt.CoroutineScope(new CoroutineName("TaskExecutors").plus(Dispatchers.getDefault()).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }
}
