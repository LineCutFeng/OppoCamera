package com.oplus.aiunit.vision;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoadTaskMonitor.kt */
/* loaded from: classes9.dex */
public final class btb implements xca {

    /* renamed from: a  reason: collision with root package name */
    public long f2513a;
    public final Lazy b = LazyKt.lazy(new atb("DataLoadTaskManager"));

    public btb() {
        Intrinsics.checkNotNullParameter("DataLoadTaskManager", "monitorTitle");
    }

    @Override // com.oplus.aiunit.vision.xca
    public final void a(CopyOnWriteArrayList copyOnWriteArrayList, CopyOnWriteArrayList copyOnWriteArrayList2, CopyOnWriteArrayList copyOnWriteArrayList3, PriorityBlockingQueue priorityBlockingQueue) {
        long j;
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "completedTasks");
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList2, "runningTasks");
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList3, "canceledTasks");
        Intrinsics.checkNotNullParameter(priorityBlockingQueue, "preparedTasks");
        long currentTimeMillis = System.currentTimeMillis() - this.f2513a;
        if (bi8.f2380a) {
            j = ((Number) ci8.G0.getValue()).longValue();
        } else {
            j = 0;
        }
        if (currentTimeMillis >= j) {
            kg8.i(((tda) this.b.getValue()).a(copyOnWriteArrayList, copyOnWriteArrayList2, copyOnWriteArrayList3, priorityBlockingQueue).toString(), null, 6);
            this.f2513a = System.currentTimeMillis();
            return;
        }
        kg8.e("LOADTASK.LoadTaskMonitor", "[showMonitorPanel] no need to show so frequently", null);
    }
}
