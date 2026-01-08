package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.mga;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OperationFIFOTaskManager.kt */
@SourceDebugExtension({"SMAP\nOperationFIFOTaskManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OperationFIFOTaskManager.kt\ncom/oplus/gallery/foundation/database/trigger/operator/task/OperationFIFOTaskManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1#2:52\n*E\n"})
/* loaded from: classes9.dex */
public final class ige<T extends mga> implements oga<T> {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedBlockingQueue f5484a = new LinkedBlockingQueue();

    @Override // com.oplus.aiunit.vision.oga
    public final T c() {
        LinkedBlockingQueue linkedBlockingQueue = this.f5484a;
        if (!linkedBlockingQueue.isEmpty()) {
            return (T) ((mga) linkedBlockingQueue.poll());
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.oga
    public final void d(int i, oc0 oc0) {
        this.f5484a.offer(oc0);
    }

    @Override // com.oplus.aiunit.vision.oga
    public final boolean e() {
        return this.f5484a.isEmpty();
    }

    @Override // com.oplus.aiunit.vision.oga
    public final void f() {
        this.f5484a.clear();
    }
}
