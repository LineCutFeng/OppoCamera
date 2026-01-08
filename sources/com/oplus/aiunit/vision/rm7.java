package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.coa;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FIFOTaskManager.kt */
/* loaded from: classes8.dex */
public final class rm7<Task extends coa> extends qtl<Task> {
    public final ArrayList c = new ArrayList();

    @Override // com.oplus.aiunit.vision.foa
    public final void a(int i, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        synchronized (this.c) {
            this.c.add(task);
        }
        d();
    }

    @Override // com.oplus.aiunit.vision.foa
    public final void b(int i, Task task) {
        if (task != null) {
            synchronized (this.c) {
                this.c.remove(task);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.foa
    public final Task c() {
        synchronized (this.c) {
            if (isEmpty()) {
                this.f9164a.set(false);
                return null;
            }
            return (Task) ((coa) CollectionsKt.removeLast(this.c));
        }
    }

    @Override // com.oplus.aiunit.vision.foa
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // com.oplus.aiunit.vision.foa
    public final int size() {
        return this.c.size();
    }

    @Override // com.oplus.aiunit.vision.qtl
    public final void e() {
    }
}
